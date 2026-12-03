package com.bloodlink.config;

import com.bloodlink.model.*;
import com.bloodlink.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Configuration
public class DataInitializer {

    private static final String FIXED_AREA_ZONE = "Inside Dhaka";

    // Government-owned/public hospitals in the built-in Dhaka hospital list.
    private static final Set<String> GOVERNMENT_HOSPITALS = Set.of(
        "Bangladesh Medical University (BMU)",
        "Dhaka Medical College Hospital",
        "Dhaka Shishu Hospital",
        "Kurmitola General Hospital",
        "Mugda Medical College Hospital",
        "National Institute of Cancer Research & Hospital",
        "National Institute of Cardiovascular Diseases",
        "National Institute of Neurosciences & Hospital",
        "National Institute of Traumatology & Orthopaedic Rehabilitation",
        "Shaheed Suhrawardy Medical College Hospital",
        "Sir Salimullah Medical College Mitford Hospital",
        "National Institute of ENT",
        "National Institute of Diseases of the Chest & Hospital",
        "National Institute of Kidney Diseases & Urology",
        "National Institute of Mental Health",
        "National Institute of Ophthalmology",
        "National Institute of Burn and Plastic Surgery",
        "National Gastroliver Institute & Hospital",
        "Central Police Hospital",
        "Dhaka Dental College Hospital",
        "Ibrahim Cardiac Hospital"
    );

    private static final String[] AREAS = {
        "Adabor", "Agargaon", "Aftabnagar", "Azimpur", "Badda", "Banani",
        "Banasree", "Banglamotor", "Bangshal", "Baridhara", "Basabo",
        "Bashundhara R/A", "Bijoy Sarani", "Cantonment", "Chawkbazar",
        "Dhanmondi", "Demra", "Dhaka University", "Eskaton", "Farmgate",
        "Gabtoli", "Gandaria", "Gulistan", "Gulshan-1", "Gulshan-2",
        "Hazaribagh", "Jatrabari", "Kafrul", "Kalabagan", "Kamrangirchar",
        "Karwan Bazar", "Khilgaon", "Khilkhet", "Kotwali", "Lalbagh",
        "Malibagh", "Mirpur-1", "Mirpur-2", "Mirpur-10", "Mirpur-11",
        "Mirpur-12", "Mohammadpur", "Motijheel", "Mugda", "Nakhalpara",
        "New Market", "Niketon", "Paltan", "Pallabi", "Panthapath",
        "Rampura", "Ramna", "Rayerbag", "Sabujbagh", "Shantinagar",
        "Shahbag", "Shyamoli", "Sutrapur", "Tejgaon", "Turag", "Uttara", "Wari"
    };

    /*
     * Hospital contacts and addresses are populated from official hospital
     * websites and Bangladesh government facility records where available.
     * Existing non-empty user-entered values are preserved.
     */
    private static final String[][] HOSPITAL_DETAILS = {
        {"Anwer Khan Modern Medical College Hospital", "Dhanmondi",
            "House-17, Road-8, Dhanmondi, Dhaka-1205", "10652 / 09678010652"},
        {"Bangladesh Medical College Hospital", "Dhanmondi",
            "House #33, 34 & 35, Road #14/A, Dhanmondi, Dhaka", "44812101-08 / 01730594041"},
        {"Bangladesh Medical University (BMU)", "Shahbag",
            "Bangladesh Medical University, Shahbag, Dhaka-1000", "+8802-55165760-94"},
        {"BIRDEM General Hospital", "Shahbag",
            "122 Kazi Nazrul Islam Avenue, Shahbagh, Dhaka-1000", "+8802-41060501-24"},
        {"BRB Hospitals Limited", "Panthapath",
            "77 Panthapath, Dhaka-1215", "10647"},
        {"Dhaka Medical College Hospital", "Shahbag",
            "Secretariat Road, Shahbagh, Dhaka-1000", "02-55165001 / 01715016984"},
        {"Dhaka Shishu Hospital", "Sher-e-Bangla Nagar",
            "Sher-e-Bangla Nagar, Dhaka-1207", "02-55059051-60"},
        {"Evercare Hospital Dhaka", "Bashundhara R/A",
            "Plot-81, Block-E, Bashundhara R/A, Dhaka-1229", "10678"},
        {"Farazy Hospital", "Banasree",
            "House #15-19, Block-E, Banasree Main Road, Rampura, Dhaka-1219", "09606-990000"},
        {"Holy Family Red Crescent Medical College Hospital", "Eskaton",
            "1 Eskaton Garden Road, Dhaka-1000", "02-41031875-8 / 01716-346930"},
        {"Ibrahim Cardiac Hospital", "Shahbag",
            "122 Kazi Nazrul Islam Avenue, Dhaka-1000", "02-41060451-8 / 01713003004"},
        {"Kurmitola General Hospital", "Kurmitola",
            "New Airport Road, Kurmitola, Dhaka Cantonment, Dhaka-1206", "02-55062388"},
        {"Labaid Specialized Hospital", "Dhanmondi",
            "House-06, Road-04, Dhanmondi, Dhaka-1205", "10606"},
        {"Mugda Medical College Hospital", "Mugda",
            "Mugda Medical College Hospital, Mugda, Dhaka-1214", "02-7273400 / 01769-954465"},
        {"National Institute of Cancer Research & Hospital", "Mohakhali",
            "TB Gate Road, Mohakhali, Dhaka-1212", "02-7914409"},
        {"National Institute of Cardiovascular Diseases", "Sher-e-Bangla Nagar",
            "National Institute of Cardiovascular Diseases, Sher-e-Bangla Nagar, Dhaka-1207", "02-9122560-74"},
        {"National Institute of Neurosciences & Hospital", "Agargaon",
            "National Institute of Neurosciences and Hospital, Sher-e-Bangla Nagar, Dhaka-1207", "02-41024570 / 01729053327"},
        {"National Institute of Traumatology & Orthopaedic Rehabilitation", "Sher-e-Bangla Nagar",
            "NITOR, Sher-e-Bangla Nagar, Dhaka-1207", "02-55058902 / 01712140040"},
        {"Popular Medical College Hospital", "Dhanmondi",
            "House-08, Road-02, Dhanmondi, Dhaka-1205", "09666-787800"},
        {"Shaheed Suhrawardy Medical College Hospital", "Sher-e-Bangla Nagar",
            "Sher-e-Bangla Nagar, Dhaka-1207", "02-55026702"},
        {"Sir Salimullah Medical College Mitford Hospital", "Mitford",
            "Mitford, Babubazar, Dhaka-1000", "02-57314786 / 02-57315076"},
        {"Square Hospitals Ltd.", "West Panthapath",
            "18/F, West Panthapath, Dhaka-1205", "10616 / 09610010616"},
        {"United Hospital", "Gulshan-2",
            "Plot #15, Road #71, Gulshan-2, Dhaka", "01914001212"},
        {"Green Life Medical College Hospital", "Green Road",
            "32, Green Road, Dhanmondi, Dhaka-1205", "10653"},
        {"Ahsania Mission Cancer & General Hospital", "Uttara",
            "Plot-3, Embankment Drive Way, Sector-10, Uttara, Dhaka-1230", "10617"},
        {"Ibn Sina Medical College Hospital", "Kallyanpur",
            "1/1-B, Kallyanpur, Dhaka-1216", "10615"},
        {"Central Hospital Limited", "Dhanmondi",
            "House-2, Road-5, Green Road, Dhanmondi, Dhaka-1205", "10627"},
        {"Bangladesh Specialized Hospital", "Shyamoli",
            "21, Shyamoli, Mirpur Road, Dhaka-1207", "09666-700100"},
        {"Ibn Sina Specialized Hospital", "Dhanmondi",
            "House-68, Road-15/A, Dhanmondi, Dhaka-1209", "10615"},
        {"Japan Bangladesh Friendship Hospital", "Dhanmondi",
            "55, Satmasjid Road, Dhanmondi, Dhaka-1209", "09611-530530"},
        {"Medinova Medical Services", "Dhanmondi",
            "House-71/A, Road-5/A, Dhanmondi, Dhaka-1209", "10658"},
        {"National Heart Foundation Hospital & Research Institute", "Mirpur",
            "Plot-7/2, Section-2, Mirpur, Dhaka-1216", "09666-750075"},
        {"National Institute of Burn and Plastic Surgery", "Chankharpul",
            "63, A H M Kamruzzaman Road, Dhaka", "02-55165030"},
        {"National Institute of Diseases of the Chest & Hospital", "Mohakhali",
            "Mohakhali, Dhaka-1212", "02-550671"},
        {"National Institute of Kidney Diseases & Urology", "Sher-e-Bangla Nagar",
            "Sher-e-Bangla Nagar, Dhaka-1207", "02-223374411"},
        {"National Institute of Mental Health", "Sher-e-Bangla Nagar",
            "Sher-e-Bangla Nagar, Dhaka-1207", "02-223374409"},
        {"National Institute of Ophthalmology", "Sher-e-Bangla Nagar",
            "Sher-e-Bangla Nagar, Dhaka-1207", "02-550589"},
        {"National Institute of ENT", "Tejgaon",
            "Love Road, Tejgaon, Dhaka-1208", "02-8878155"},
        {"National Gastroliver Institute & Hospital", "Mohakhali",
            "Mohakhali, Dhaka-1212", "02-41080541"},
        {"Central Police Hospital", "Rajarbagh",
            "Rajarbagh, Dhaka-1217", "01320-202255"},
        {"Dhaka Dental College Hospital", "Mirpur-14",
            "Mirpur-14, Dhaka-1206", "02-48037054"}
    };

    /* Website values written by earlier versions of this app (safe to replace). */
    private static final Set<String> OLD_SEEDED_WEBSITES = Set.of(
        "https://akmmch.com/",
        "https://amcghbd.org/",
        "https://bmc-bd.org/",
        "https://brbhospital.com/",
        "https://bsh.com.bd/",
        "https://centralhospitalltd.com/",
        "https://dmch.gov.bd/",
        "https://dsh.org.bd/",
        "https://farazyhospital.com/",
        "https://greenlifehospital.com.bd/",
        "https://hrm.dghs.gov.bd/public/facility-registry/",
        "https://jbfh.org/",
        "https://labaidgroup.com/specialized/",
        "https://medinova.com.bd/",
        "https://popularmedicalcollege.com/",
        "https://www.birdembd.org/",
        "https://www.bmu.ac.bd/",
        "https://www.evercarebd.com/",
        "https://www.holyfamily.com.bd/",
        "https://www.ibnsinatrust.com/",
        "https://www.nhf.org.bd/",
        "https://www.squarehospital.com/",
        "https://www.uhlbd.com/"
    );

    private static String hospitalWebsite(String name) {
        return switch (name) {
            // Verified against the hospitals' own official sites
            case "Dhaka Medical College Hospital" -> "https://dmch.gov.bd/";
            case "Dhaka Shishu Hospital" -> "https://bshi.gov.bd/";
            case "Bangladesh Medical University (BMU)" -> "https://www.bmu.ac.bd/";
            case "Holy Family Red Crescent Medical College Hospital" -> "https://hfrcmc.edu.bd/";
            case "Green Life Medical College Hospital" -> "https://greenlifehospital.com.bd/";
            case "Anwer Khan Modern Medical College Hospital" -> "https://akmmc.edu.bd/";
            case "Bangladesh Medical College Hospital" -> "https://bmc-bd.org/";
            case "National Institute of Cardiovascular Diseases" -> "https://www.nicvd.gov.bd/";
            case "Popular Medical College Hospital" -> "https://popular-hospital.com/";
            // Well-known official domains
            case "BIRDEM General Hospital" -> "https://www.birdembd.org/";
            case "Evercare Hospital Dhaka" -> "https://www.evercarebd.com/";
            case "Labaid Specialized Hospital" -> "https://www.labaidgroup.com/";
            case "Square Hospitals Ltd." -> "https://www.squarehospital.com/";
            case "United Hospital" -> "https://www.uhlbd.com/";
            case "Ibn Sina Medical College Hospital", "Ibn Sina Specialized Hospital" -> "https://www.ibnsinatrust.com/";
            case "Ahsania Mission Cancer & General Hospital" -> "https://amcghbd.org/";
            case "National Heart Foundation Hospital & Research Institute" -> "https://www.nhf.org.bd/";
            case "BRB Hospitals Limited" -> "https://brbhospital.com/";
            case "Farazy Hospital" -> "https://farazyhospital.com/";
            case "Bangladesh Specialized Hospital" -> "https://bsh.com.bd/";
            case "Central Hospital Limited" -> "https://centralhospitalltd.com/";
            case "Japan Bangladesh Friendship Hospital" -> "https://jbfh.org/";
            case "Medinova Medical Services" -> "https://medinova.com.bd/";
            // No confirmed official site: always-working web search link
            default -> "https://www.google.com/search?q=" +
                URLEncoder.encode(name + " Dhaka official website", StandardCharsets.UTF_8);
        };
    }

    @Bean
    CommandLineRunner seed(UserRepo users, AreaRepo areas, HospitalRepo hospitals) {
        return args -> {
            if (users.findAll().isEmpty()) {
                AppUser user = new AppUser();
                user.username = "Admin";
                user.password = "1234";
                user.role = "Admin";
                users.save(user);
            }

            // Seed the four requested staff accounts once; existing accounts are preserved.
            String[][] staffAccounts = {
                {"Md. Shaharia Nafiz", "shaharia", "7786"},
                {"Nahid Hasan", "nahid", "3301"},
                {"Dhiren", "dhiren", "3286"},
                {"Sadhan Sarkar", "sadhan", "3282"}
            };
            for (String[] account : staffAccounts) {
                AppUser staff = users.findByUsername(account[1]).orElse(null);
                if (staff == null) {
                    staff = new AppUser();
                    staff.fullName = account[0];
                    staff.username = account[1];
                    staff.password = account[2];
                    staff.role = "Staff";
                    users.save(staff);
                } else if (staff.fullName == null || staff.fullName.isBlank()) {
                    staff.fullName = account[0];
                    users.save(staff);
                }
            }

            List<Area> existingAreas = areas.findAll();
            Map<String, Area> areaByName = new HashMap<>();
            for (Area existing : existingAreas) {
                areaByName.putIfAbsent(existing.name, existing);
            }

            for (String name : AREAS) {
                Area area = areaByName.get(name);
                if (area == null) {
                    area = new Area();
                    area.name = name;
                    areaByName.put(name, area);
                }
                area.zone = FIXED_AREA_ZONE;
                areas.save(area);
            }

            // Normalize zone on all areas (including user-added ones)
            for (Area area : areaByName.values()) {
                if (!FIXED_AREA_ZONE.equals(area.zone)) {
                    area.zone = FIXED_AREA_ZONE;
                    areas.save(area);
                }
            }

            List<Hospital> existingHospitals = hospitals.findAll();
            Map<String, Hospital> hospitalByName = new HashMap<>();
            for (Hospital existing : existingHospitals) {
                hospitalByName.putIfAbsent(existing.name, existing);
            }

            for (String[] details : HOSPITAL_DETAILS) {
                String name = details[0];
                Hospital hospital = hospitalByName.get(name);
                if (hospital == null) {
                    hospital = new Hospital();
                    hospital.name = name;
                    hospitalByName.put(name, hospital);
                }

                if (hospital.area == null || hospital.area.isBlank()) {
                    hospital.area = details[1];
                }
                if (hospital.address == null || hospital.address.isBlank()) {
                    hospital.address = details[2];
                }
                if (hospital.phone == null || hospital.phone.isBlank()) {
                    hospital.phone = details[3];
                }

                hospital.type = GOVERNMENT_HOSPITALS.contains(name) ? "Government" : "Private";

                if (hospital.website == null
                        || hospital.website.isBlank()
                        || OLD_SEEDED_WEBSITES.contains(hospital.website)) {
                    hospital.website = hospitalWebsite(name);
                }

                hospitals.save(hospital);
            }
        };
    }
}