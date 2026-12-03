package com.bloodlink.controller;

import com.bloodlink.model.*;
import com.bloodlink.repo.*;
import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.YearMonth;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

@Controller
public class MainController {

    private final DonorRepo donors;
    private final RequestRepo requests;
    private final DonationRepo donations;
    private final HospitalRepo hospitals;
    private final AreaRepo areas;
    private final UserRepo users;
    private final ActivityRepo logs;

    public MainController(DonorRepo d, RequestRepo r, DonationRepo dn, HospitalRepo h, AreaRepo a, UserRepo u, ActivityRepo l) {
        donors = d;
        requests = r;
        donations = dn;
        hospitals = h;
        areas = a;
        users = u;
        logs = l;
    }

    private void common(Model m, HttpSession s) {
        m.addAttribute("user", s.getAttribute("user"));
        m.addAttribute("role", s.getAttribute("role"));
        m.addAttribute("areas", areas.findAll());
        m.addAttribute("hospitals", hospitals.findAll());
        m.addAttribute("groups", List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"));
    }

    private void log(HttpSession s, String action) {
        ActivityLog l = new ActivityLog();
        l.username = String.valueOf(s.getAttribute("user"));
        l.action = action;
        logs.save(l);
    }

    @GetMapping("/")
    public String dashboard(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "dashboard");
        m.addAttribute("donorCount", donors.count());
        m.addAttribute("requestCount", requests.count());
        m.addAttribute("donationCount", donations.count());
        m.addAttribute("pendingCount", requests.findAll().stream().filter(x -> "Pending".equals(x.status)).count());
        m.addAttribute("availableCount", donors.countByAvailability("Available"));
        m.addAttribute("emergencyCount", requests.findAll().stream().filter(x -> "Emergency".equals(x.priority) && "Pending".equals(x.status)).count());
        m.addAttribute("recentRequests", requests.findAll().stream().sorted((a, b) -> b.id.compareTo(a.id)).limit(5).toList());
        
        Map<String, Long> dist = new LinkedHashMap<>();
        for (String g : List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")) {
            dist.put(g, donors.findAll().stream().filter(d -> g.equals(d.bloodGroup)).count());
        }
        m.addAttribute("distribution", dist);
        return "dashboard";
    }

    @GetMapping("/donors/new")
    public String donorForm(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "donor-form");
        m.addAttribute("donor", new Donor());
        return "donor-form";
    }

    @PostMapping("/donors/save")
    public String saveDonor(@ModelAttribute Donor d, HttpSession s) {
        Donor saved = donors.save(d);
        if (saved.donorCode == null || saved.donorCode.isBlank()) {
            saved.donorCode = String.format("BLD-%05d", saved.id);
            donors.save(saved);
        }
        log(s, "Registered donor: " + d.name);
        return "redirect:/donors";
    }

    @GetMapping("/donors")
    public String donorList(@RequestParam(defaultValue = "") String q, Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "donors");
        m.addAttribute("q", q);
        m.addAttribute("rows", q.isBlank() ? donors.findAll() : donors.findByNameContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrDonorCodeContainingIgnoreCase(q, q, q));
        return "donors";
    }

    @PostMapping("/donors/{id}/availability")
    public String availability(@PathVariable Long id, @RequestParam String value, HttpSession s) {
        donors.findById(id).ifPresent(d -> {
            d.availability = value;
            donors.save(d);
        });
        log(s, "Updated donor availability");
        return "redirect:/donors";
    }

    @PostMapping("/donors/{id}/delete")
    public String deleteDonor(@PathVariable Long id, HttpSession s) {
        donors.deleteById(id);
        log(s, "Deleted donor");
        return "redirect:/donors";
    }

    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "All") String group, @RequestParam(defaultValue = "") String area, @RequestParam(defaultValue = "Available") String availability, Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "search");
        m.addAttribute("group", group);
        m.addAttribute("area", area);
        m.addAttribute("availability", availability);
        m.addAttribute("rows", donors.findAll().stream()
                .filter(d -> group.equals("All") || group.equals(d.bloodGroup))
                .filter(d -> area.isBlank() || d.area.toLowerCase().contains(area.toLowerCase()))
                .filter(d -> availability.equals("All") || availability.equals(d.availability))
                .toList());
        return "search";
    }

    @GetMapping("/requests")
    public String requestList(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "requests");
        m.addAttribute("rows", requests.findAll());
        return "requests";
    }

    @GetMapping("/requests/new")
    public String requestForm(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "requests");
        m.addAttribute("request", new BloodRequest());
        return "request-form";
    }

    @PostMapping("/requests/save")
    public String saveRequest(@ModelAttribute BloodRequest r, HttpSession s) {
        BloodRequest x = requests.save(r);
        if (x.requestCode == null || x.requestCode.isBlank()) {
            x.requestCode = String.format("REQ-%05d", x.id);
            requests.save(x);
        }
        log(s, "Created blood request");
        return "redirect:/requests";
    }

    @PostMapping("/requests/{id}/status")
    public String requestStatus(@PathVariable Long id, @RequestParam String status, HttpSession s) {
        requests.findById(id).ifPresent(r -> {
            r.status = status;
            requests.save(r);
        });
        log(s, "Changed request status to " + status);
        return "redirect:/requests";
    }

    @PostMapping("/requests/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        requests.deleteById(id);
        return "redirect:/requests";
    }

    @GetMapping("/donations")
    public String donationList(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "donations");
        m.addAttribute("rows", donations.findAll());
        m.addAttribute("donors", donors.findAll());
        m.addAttribute("donation", new Donation());
        m.addAttribute("today", LocalDate.now().toString());
        return "donations";
    }

    @PostMapping("/donations/save")
    public String saveDonation(@RequestParam Long donorId, @RequestParam String donationDate, @RequestParam(defaultValue = "") String hospital, @RequestParam(defaultValue = "1") int bags, @RequestParam(defaultValue = "") String notes, HttpSession s) {
        Donor d = donors.findById(donorId).orElseThrow();
        Donation x = new Donation();
        x.donor = d;
        x.donationDate = LocalDate.parse(donationDate);
        x.hospital = hospital;
        x.bags = bags;
        x.notes = notes;
        donations.save(x);
        d.lastDonation = x.donationDate;
        d.availability = "Unavailable";
        donors.save(d);
        log(s, "Recorded donation");
        return "redirect:/donations";
    }

    @PostMapping("/donations/{id}/delete")
    public String deleteDonation(@PathVariable Long id) {
        donations.deleteById(id);
        return "redirect:/donations";
    }

    @GetMapping("/hospitals")
    public String hospitalList(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "hospitals");
        m.addAttribute("rows", hospitals.findAll());
        m.addAttribute("hospital", new Hospital());
        return "hospitals";
    }

    @PostMapping("/hospitals/save")
    public String saveHospital(@ModelAttribute Hospital h) {
        if (h.website != null && !h.website.isBlank()
                && !(h.website.startsWith("https://") || h.website.startsWith("http://"))) {
            h.website = "";
        }
        hospitals.save(h);
        return "redirect:/hospitals";
    }

    @PostMapping("/hospitals/{id}/delete")
    public String deleteHospital(@PathVariable Long id) {
        hospitals.deleteById(id);
        return "redirect:/hospitals";
    }

    @GetMapping("/areas")
    public String areaList(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "areas");
        m.addAttribute("rows", areas.findAll());
        m.addAttribute("area", new Area());
        return "areas";
    }

    @PostMapping("/areas/save")
    public String saveArea(@ModelAttribute Area a) {
        a.zone = "Inside Dhaka";
        areas.save(a);
        return "redirect:/areas";
    }

    @PostMapping("/areas/{id}/delete")
    public String deleteArea(@PathVariable Long id) {
        areas.deleteById(id);
        return "redirect:/areas";
    }

    @GetMapping("/reports")
    public String reports(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "reports");
        m.addAttribute("donorCount", donors.count());
        m.addAttribute("requestCount", requests.count());
        m.addAttribute("donationCount", donations.count());
        m.addAttribute("pendingCount", requests.findAll().stream().filter(r -> "Pending".equals(r.status)).count());
        m.addAttribute("rows", donors.findAll());
        
        Map<String, Long> groupCounts = new LinkedHashMap<>();
        for (String g : List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")) {
            groupCounts.put(g, donors.findAll().stream().filter(d -> g.equals(d.bloodGroup)).count());
        }
        m.addAttribute("groupCounts", groupCounts);

        // ---- Extra analytics for the colored summary cards ----
        List<Donor> allDonors = donors.findAll();
        List<BloodRequest> allRequests = requests.findAll();
        long totalDonors = allDonors.size();
        long totalRequests = allRequests.size();
        long availableDonors = allDonors.stream().filter(d -> "Available".equals(d.availability)).count();
        long pending = allRequests.stream().filter(r -> "Pending".equals(r.status)).count();
        long donationTotal = donations.count();

        // progress bar percentages (0-100)
        m.addAttribute("donorPct", totalDonors == 0 ? 0 : availableDonors * 100 / totalDonors);
        m.addAttribute("requestPct", totalRequests == 0 ? 0 : (totalRequests - pending) * 100 / totalRequests);
        m.addAttribute("donationPct", totalRequests == 0 ? 0 : Math.min(100, donationTotal * 100 / totalRequests));
        m.addAttribute("pendingPct", totalRequests == 0 ? 0 : pending * 100 / totalRequests);

        // Top donor areas (top 5)
        Map<String, Long> areaCounts = new LinkedHashMap<>();
        allDonors.stream()
                .filter(d -> d.area != null && !d.area.isBlank())
                .collect(java.util.stream.Collectors.groupingBy(d -> d.area, java.util.stream.Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(e -> areaCounts.put(e.getKey(), e.getValue()));
        m.addAttribute("topAreas", areaCounts);

        // Hospital request counts (top 5)
        Map<String, Long> hospitalCounts = new LinkedHashMap<>();
        allRequests.stream()
                .filter(r -> r.hospital != null && !r.hospital.isBlank())
                .collect(java.util.stream.Collectors.groupingBy(r -> r.hospital, java.util.stream.Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(e -> hospitalCounts.put(e.getKey(), e.getValue()));
        m.addAttribute("hospitalCounts", hospitalCounts);

        // Donors by blood group (only groups that have donors)
        Map<String, Long> groupsWithDonors = new LinkedHashMap<>();
        groupCounts.forEach((k, v) -> { if (v > 0) groupsWithDonors.put(k, v); });
        m.addAttribute("groupsWithDonors", groupsWithDonors);
        return "reports";
    }

    @GetMapping(value = "/reports/export", produces = "text/csv")
    @ResponseBody
    public ResponseEntity<String> export() {
        StringBuilder b = new StringBuilder("Report,Value\n");
        b.append("Total Donors,").append(donors.count()).append("\n")
         .append("Blood Requests,").append(requests.count()).append("\n")
         .append("Donations,").append(donations.count()).append("\n")
         .append("Pending Requests,").append(requests.findAll().stream().filter(r -> "Pending".equals(r.status)).count()).append("\n\n")
         .append("Blood Group,Donor Count\n");
        
        for (String g : List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")) {
            b.append(g).append(',').append(donors.findAll().stream().filter(d -> g.equals(d.bloodGroup)).count()).append('\n');
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=bloodlink_report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(b.toString());
    }


    private static final List<String> MONTH_NAMES = List.of(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December");
    private static final ObjectMapper JSON = new ObjectMapper();

    @GetMapping("/monthly-analysis")
    public String monthlyAnalysis(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "monthly-analysis");
        m.addAttribute("months", MONTH_NAMES);
        m.addAttribute("analysisYear", 2026);
        return "monthly-analysis";
    }

    @GetMapping("/monthly-analysis/{month}")
    public String monthlyAnalysisDetail(@PathVariable int month, Model m, HttpSession s) throws Exception {
        if (month < 1 || month > 11) return "redirect:/monthly-analysis";
        common(m, s);
        m.addAttribute("page", "monthly-analysis");
        m.addAttribute("monthName", MONTH_NAMES.get(month - 1));
        m.addAttribute("monthNumber", month);
        m.addAttribute("analysisYear", 2026);

        YearMonth period = YearMonth.of(2026, month);
        List<Donor> monthDonors = donors.findAll().stream()
                .filter(d -> d.createdAt != null && YearMonth.from(d.createdAt).equals(period)).toList();
        List<BloodRequest> monthRequests = requests.findAll().stream()
                .filter(r -> r.createdAt != null && YearMonth.from(r.createdAt).equals(period)).toList();
        List<Donation> monthDonations = donations.findAll().stream()
                .filter(d -> d.donationDate != null && YearMonth.from(d.donationDate).equals(period)).toList();

        long pending = monthRequests.stream().filter(r -> "Pending".equalsIgnoreCase(r.status)).count();
        Map<String, Long> bloodGroups = new LinkedHashMap<>();
        for (String group : List.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")) {
            long count = monthDonors.stream().filter(d -> group.equals(d.bloodGroup)).count();
            bloodGroups.put(group, count);
        }
        Map<String, Long> topAreas = new LinkedHashMap<>();
        monthDonors.stream().filter(d -> d.area != null && !d.area.isBlank())
                .collect(java.util.stream.Collectors.groupingBy(d -> d.area, java.util.stream.Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5).forEach(e -> topAreas.put(e.getKey(), e.getValue()));
        Map<String, Long> hospitalCounts = new LinkedHashMap<>();
        monthRequests.stream().filter(r -> r.hospital != null && !r.hospital.isBlank())
                .collect(java.util.stream.Collectors.groupingBy(r -> r.hospital, java.util.stream.Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(6).forEach(e -> hospitalCounts.put(e.getKey(), e.getValue()));

        m.addAttribute("totalDonors", monthDonors.size());
        m.addAttribute("totalRequests", monthRequests.size());
        m.addAttribute("successfulDonations", monthDonations.size());
        m.addAttribute("pendingRequests", pending);
        m.addAttribute("topAreas", topAreas);
        m.addAttribute("bloodGroups", bloodGroups);
        m.addAttribute("hospitalCounts", hospitalCounts);
        m.addAttribute("chartJson", JSON.writeValueAsString(Map.of(
                "overview", Map.of("labels", List.of("Total Donors", "Total Requests", "Successful Donations", "Pending Requests"),
                        "values", List.of(monthDonors.size(), monthRequests.size(), monthDonations.size(), pending)),
                "bloodGroups", Map.of("labels", new ArrayList<>(bloodGroups.keySet()), "values", new ArrayList<>(bloodGroups.values())),
                "areas", Map.of("labels", new ArrayList<>(topAreas.keySet()), "values", new ArrayList<>(topAreas.values())),
                "hospitals", Map.of("labels", new ArrayList<>(hospitalCounts.keySet()), "values", new ArrayList<>(hospitalCounts.values()))
        )));
        return "monthly-analysis-detail";
    }

    @GetMapping("/users")
    public String userList(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "users");
        m.addAttribute("rows", users.findAll());
        return "users";
    }

    @PostMapping("/users/save")
    public String saveUser(@RequestParam String fullName, @RequestParam String username,
                           @RequestParam String password, @RequestParam String role) {
        AppUser u = new AppUser();
        u.fullName = fullName;
        u.username = username;
        u.password = password;
        u.role = role;
        users.save(u);
        return "redirect:/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        users.findById(id).ifPresent(u -> {
            if (!u.username.equalsIgnoreCase("Admin")) {
                users.delete(u);
            }
        });
        return "redirect:/users";
    }

    @GetMapping("/settings")
    public String settings(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "settings");
        return "settings";
    }

    @PostMapping("/settings/password")
    public String changePassword(@RequestParam String oldPassword, @RequestParam String newPassword, @RequestParam String confirmPassword, HttpSession s, Model m) {
        AppUser u = users.findAll().stream()
                .filter(x -> x.username.equals(s.getAttribute("user")))
                .findFirst()
                .orElseThrow();
                
        if (!u.password.equals(oldPassword) || newPassword.length() < 6 || !newPassword.equals(confirmPassword)) {
            common(m, s);
            m.addAttribute("page", "settings");
            m.addAttribute("error", "Current password is incorrect, or new passwords do not match / are shorter than 6 characters.");
            return "settings";
        }
        u.password = newPassword;
        users.save(u);
        m.addAttribute("success", "Password updated successfully.");
        common(m, s);
        m.addAttribute("page", "settings");
        return "settings";
    }

    @GetMapping("/backup")
    public String backup(Model m, HttpSession s) {
        common(m, s);
        m.addAttribute("page", "backup");
        return "backup";
    }

    @GetMapping("/backup/download")
    public ResponseEntity<byte[]> backupDownload() throws IOException {
        Path p = Path.of("data/bloodlink.mv.db");
        if (!Files.exists(p)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=BloodLink_Backup.mv.db")
                .body(Files.readAllBytes(p));
    }

    @PostMapping("/backup/restore")
    public String restore(@RequestParam("file") MultipartFile file, Model m, HttpSession s) throws IOException {
        if (!file.isEmpty()) {
            Files.createDirectories(Path.of("data"));
            Files.write(Path.of("data/bloodlink-restore-upload.mv.db"), file.getBytes());
            common(m, s);
            m.addAttribute("page", "backup");
            m.addAttribute("error", "Backup uploaded. Stop the application, replace data/bloodlink.mv.db with the uploaded file (rename it), then restart. Do not restore while the database is running.");
            return "backup";
        }
        return "redirect:/backup";
    }
}
