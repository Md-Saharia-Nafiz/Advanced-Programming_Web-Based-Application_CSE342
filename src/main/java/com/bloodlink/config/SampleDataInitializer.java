package com.bloodlink.config;

import com.bloodlink.model.*;
import com.bloodlink.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads sample records (42 donors, 19 donations, 26 blood requests) the first time
 * the application starts. Each group is inserted only when its table is empty, so
 * data you enter yourself is never duplicated or overwritten.
 *
 * Donor codes (BLD-00001) and request codes (REQ-00001) are generated the same way
 * the registration and request forms generate them.
 */
@Configuration
public class SampleDataInitializer {

    // {name, phone, email, bloodGroup, gender, dob, area, address, lastDonation, availability, emergencyContact, createdAt}
    private static final String[][] DONORS = {
        {"Rafiul Islam", "01817075364", "rafiul.islam@gmail.com", "A+", "Male", "1994-06-26", "Mohammadpur", "House 78, Sector 6, Mohammadpur, Dhaka", "2026-02-14", "Available", "Salma Khatun (Mother) - 01579730911", "2026-01-12"},
        {"Nusrat Jahan", "01769871689", "nusrat.jahan@yahoo.com", "O+", "Female", "1998-07-17", "Uttara", "House 13, Road 14, Uttara, Dhaka", "2026-01-05", "Available", "Rezaul Karim (Father) - 01629405576", "2026-01-19"},
        {"Tanvir Ahmed", "01631778486", "tanvir.ahmed07@outlook.com", "B+", "Male", "2004-05-18", "Dhanmondi", "House 67, Road 14, Dhanmondi, Dhaka", "2026-09-11", "Unavailable", "Salma Khatun (Mother) - 01920819672", "2026-01-26"},
        {"Farhana Akter", "01487534778", "", "B+", "Female", "1998-07-18", "Mirpur-10", "House 66, Block B, Road 2, Mirpur-10, Dhaka", "2025-11-18", "Available", "Rokeya Begum (Mother) - 01634400297", "2026-02-02"},
        {"Sumaiya Rahman", "01651362701", "", "O+", "Female", "1983-08-19", "Badda", "House 6, Road 12, Badda, Dhaka", "2026-09-19", "Unavailable", "Md. Shahjahan (Father) - 01684726714", "2026-02-09"},
        {"Sabbir Hossain", "01537929841", "sabbir.hossain@gmail.com", "A+", "Male", "1996-11-06", "Rampura", "House 33, Road 5, Rampura, Dhaka", "2026-03-22", "Available", "Salma Khatun (Mother) - 01852059972", "2026-02-17"},
        {"Tasnim Sultana", "01755008754", "", "B+", "Female", "1997-06-04", "Banani", "House 77, Road 12, Banani, Dhaka", "2025-12-27", "Available", "Sirajul Islam (Father) - 01428360161", "2026-02-24"},
        {"Imran Khan", "01920807370", "imran.khan07@gmail.com", "O-", "Male", "1987-11-17", "Khilgaon", "House 21, Sector 6, Khilgaon, Dhaka", null, "Available", "Sirajul Islam (Father) - 01557931860", "2026-03-03"},
        {"Mim Akter", "01676472587", "mim.akter1@gmail.com", "A+", "Female", "1997-02-17", "Gulshan-1", "House 86, Road 7, Gulshan-1, Dhaka", "2026-09-27", "Unavailable", "Sirajul Islam (Father) - 01561642524", "2026-03-10"},
        {"Mahmudul Hasan", "01425898319", "", "O+", "Male", "2005-05-18", "Motijheel", "House 37, Road 5, Motijheel, Dhaka", "2026-04-30", "Available", "Shahana Begum (Mother) - 01717568205", "2026-03-17"},
        {"Jannatul Ferdous", "01305218549", "", "AB+", "Female", "1985-05-11", "Mirpur-2", "House 95, Road 9/A, Mirpur-2, Dhaka", "2026-02-02", "Available", "Salma Khatun (Mother) - 01882141621", "2026-03-25"},
        {"Arif Rahman", "01389557990", "arif.rahman24@gmail.com", "B+", "Male", "1995-06-20", "Shyamoli", "House 3, Block C, Shyamoli, Dhaka", "2026-10-04", "Unavailable", "Nasima Akter (Mother) - 01600130411", "2026-04-01"},
        {"Afrin Chowdhury", "01354146590", "afrin.chowdhury07@outlook.com", "B+", "Female", "2000-06-07", "Bashundhara R/A", "House 88, Road 5, Bashundhara R/A, Dhaka", null, "Available", "Salma Khatun (Mother) - 01346450604", "2026-04-08"},
        {"Nazmul Islam", "01666363228", "nazmul.islam@gmail.com", "O-", "Male", "1983-11-23", "Tejgaon", "House 81, Road 5, Tejgaon, Dhaka", "2026-10-10", "Unavailable", "Abul Hossain (Father) - 01559406925", "2026-04-15"},
        {"Sharmin Sultana", "01852912808", "", "A+", "Female", "1991-06-21", "Malibagh", "House 89, Road 14, Malibagh, Dhaka", "2026-05-17", "Available", "Rezaul Karim (Father) - 01423004876", "2026-04-22"},
        {"Fahim Shahriar", "01445355778", "fahim.shahriar24@gmail.com", "O+", "Male", "1998-11-19", "Uttara", "House 86, Road 3, Uttara, Dhaka", "2025-09-14", "Available", "Shahana Begum (Mother) - 01603826538", "2026-04-30"},
        {"Rumana Haque", "01342108394", "rumana.haque1@outlook.com", "B-", "Female", "2001-01-13", "Farmgate", "House 21, Block B, Road 2, Farmgate, Dhaka", null, "Available", "Nasima Akter (Mother) - 01486021458", "2026-05-07"},
        {"Jahid Hasan", "01545263097", "jahid.hasan1@gmail.com", "A+", "Male", "1996-06-26", "Jatrabari", "House 12, Road 7, Jatrabari, Dhaka", null, "Available", "Nasima Akter (Mother) - 01544093244", "2026-05-14"},
        {"Shirin Akter", "01451543829", "", "O+", "Female", "2002-04-05", "Mirpur-11", "House 70, Road 7, Mirpur-11, Dhaka", "2026-10-18", "Unavailable", "Rehana Parvin (Mother) - 01958220180", "2026-05-21"},
        {"Mehedi Hasan", "01457951117", "mehedi.hasan24@outlook.com", "B+", "Male", "1992-05-25", "Dhanmondi", "House 15, Road 5, Dhanmondi, Dhaka", "2026-03-08", "Available", "Rezaul Karim (Father) - 01315771883", "2026-05-28"},
        {"Priya Das", "01456963279", "", "AB-", "Female", "2004-12-05", "Wari", "House 23, Lane 4, Wari, Dhaka", null, "Available", "Mahbub Alam (Father) - 01876523735", "2026-06-05"},
        {"Sohel Rana", "01849766085", "sohel.rana24@gmail.com", "B+", "Male", "2004-07-11", "Demra", "House 42, Road 12, Demra, Dhaka", "2026-10-27", "Unavailable", "Rokeya Begum (Mother) - 01828435281", "2026-06-12"},
        {"Lamia Islam", "01396775003", "lamia.islam07@gmail.com", "A-", "Female", "2003-02-22", "Azimpur", "House 56, Lane 4, Azimpur, Dhaka", "2026-09-24", "Unavailable", "Rehana Parvin (Mother) - 01620484259", "2026-06-19"},
        {"Asif Mahmud", "01401253739", "", "O+", "Male", "2004-03-23", "Pallabi", "House 36, Lane 4, Pallabi, Dhaka", "2026-06-09", "Available", "Md. Monir Hossain (Father) - 01478495183", "2026-04-30"},
        {"Tahmina Begum", "01897475407", "tahmina.begum07@gmail.com", "A-", "Female", "1987-01-16", "Kalabagan", "House 15, Road 3, Kalabagan, Dhaka", null, "Available", "Sirajul Islam (Father) - 01728837555", "2026-07-03"},
        {"Tawhid Chowdhury", "01384791889", "", "B+", "Male", "1993-08-11", "Khilkhet", "House 34, Block B, Road 2, Khilkhet, Dhaka", "2025-10-21", "Available", "Rezaul Karim (Father) - 01564390618", "2026-07-11"},
        {"Sadia Afrin", "01633688283", "", "A+", "Female", "1991-12-16", "Mirpur-12", "House 48, Road 7, Mirpur-12, Dhaka", null, "Available", "Abul Hossain (Father) - 01448861930", "2026-07-18"},
        {"Kamrul Hasan", "01842248527", "kamrul.hasan24@yahoo.com", "AB+", "Male", "1988-03-23", "Banasree", "House 85, Block C, Banasree, Dhaka", "2026-11-05", "Unavailable", "Md. Monir Hossain (Father) - 01998222900", "2026-07-25"},
        {"Maliha Tabassum", "01828070015", "maliha.tabassum1@gmail.com", "O+", "Female", "2001-12-23", "Rampura", "House 54, Sector 6, Rampura, Dhaka", "2026-02-25", "Available", "Md. Abdul Latif (Father) - 01838581762", "2026-08-01"},
        {"Subrata Saha", "01373528667", "", "AB+", "Male", "1994-12-07", "Shantinagar", "House 34, Lane 4, Shantinagar, Dhaka", null, "Available", "Shahana Begum (Mother) - 01531663233", "2026-08-08"},
        {"Nazia Khanam", "01321236360", "", "B+", "Female", "2000-03-21", "Mohammadpur", "House 82, Block B, Road 2, Mohammadpur, Dhaka", "2026-11-13", "Unavailable", "Salma Khatun (Mother) - 01571331159", "2026-08-16"},
        {"Faisal Karim", "01728357699", "", "B+", "Male", "1984-12-22", "Gulistan", "House 83, Road 12, Gulistan, Dhaka", null, "Available", "Mahbub Alam (Father) - 01607874572", "2026-08-23"},
        {"Mousumi Roy", "01691697978", "mousumi.roy24@gmail.com", "O-", "Female", "1983-03-11", "Paltan", "House 61, Block B, Road 2, Paltan, Dhaka", null, "Available", "Md. Shahjahan (Father) - 01444019018", "2026-08-30"},
        {"Ziaul Haque", "01957363856", "ziaul.haque@outlook.com", "A+", "Male", "1984-08-08", "Uttara", "House 13, Road 7, Uttara, Dhaka", "2026-07-12", "Available", "Rezaul Karim (Father) - 01701981524", "2026-06-06"},
        {"Sabrina Yeasmin", "01424385469", "sabrina.yeasmin07@gmail.com", "O+", "Female", "1983-06-20", "Eskaton", "House 16, Sector 6, Eskaton, Dhaka", "2026-11-21", "Unavailable", "Sirajul Islam (Father) - 01680736087", "2026-09-13"},
        {"Shamim Reza", "01416603304", "", "O+", "Male", "1988-09-09", "Mirpur-10", "House 23, Road 14, Mirpur-10, Dhaka", "2025-08-30", "Available", "Mahbub Alam (Father) - 01439182761", "2026-09-21"},
        {"Ishrat Jahan", "01303704121", "", "A+", "Female", "1991-04-01", "Shahbag", "House 12, Road 12, Shahbag, Dhaka", "2026-11-02", "Unavailable", "Md. Abdul Latif (Father) - 01981780578", "2026-09-28"},
        {"Moinul Islam", "01553867130", "moinul.islam@outlook.com", "B+", "Male", "1983-07-13", "Badda", "House 35, Road 5, Badda, Dhaka", null, "Available", "Monowara Begum (Mother) - 01528898370", "2026-10-05"},
        {"Rokeya Sultana", "01729837252", "rokeya.sultana07@gmail.com", "AB+", "Female", "1998-09-04", "Basabo", "House 23, Road 9/A, Basabo, Dhaka", null, "Available", "Md. Monir Hossain (Father) - 01556427105", "2026-10-12"},
        {"Habibur Rahman", "01763499924", "habibur.rahman07@gmail.com", "A+", "Male", "2000-01-01", "Cantonment", "House 91, Block B, Road 2, Cantonment, Dhaka", null, "Available", "Monowara Begum (Mother) - 01558519043", "2026-10-19"},
        {"Anik Das", "01826407942", "anik.das1@outlook.com", "B-", "Male", "1995-11-21", "Dhaka University", "House 77, Road 5, Dhaka University, Dhaka", "2026-10-22", "Unavailable", "Md. Jalal Uddin (Father) - 01429871120", "2026-09-13"},
        {"Ariful Alam", "01674521980", "ariful.alam@gmail.com", "O+", "Male", "1989-04-23", "Mirpur-1", "House 31, Lane 4, Mirpur-1, Dhaka", null, "Available", "Md. Shahjahan (Father) - 01464774479", "2026-11-03"},
    };

    // {donorNumber (1-based position in DONORS), donationDate, hospital, bags, notes}
    private static final String[][] DONATIONS = {
        {"1", "2026-02-14", "Square Hospitals Ltd.", "1", "Regular voluntary donation."},
        {"6", "2026-03-22", "Dhaka Medical College Hospital", "1", "Donated for a thalassemia patient."},
        {"10", "2026-04-30", "Labaid Specialized Hospital", "1", "Voluntary donation."},
        {"15", "2026-05-17", "Holy Family Red Crescent Medical College Hospital", "1", "Donated at the blood donation camp."},
        {"24", "2026-06-09", "BIRDEM General Hospital", "1", "Voluntary donation."},
        {"34", "2026-07-12", "United Hospital", "1", "Donated for a relative's surgery."},
        {"3", "2026-09-11", "Dhaka Medical College Hospital", "1", "Donated for patient Rahela Begum (Urgent request)."},
        {"5", "2026-09-19", "Square Hospitals Ltd.", "1", "Donated for patient Md. Abdul Karim (Normal request)."},
        {"23", "2026-09-24", "BIRDEM General Hospital", "1", "Voluntary donation at the hospital blood bank."},
        {"9", "2026-09-27", "United Hospital", "1", "Donated for patient Sumi Akter (Emergency request)."},
        {"12", "2026-10-04", "Labaid Specialized Hospital", "1", "Donated for patient Nurul Islam (Normal request)."},
        {"14", "2026-10-10", "Evercare Hospital Dhaka", "1", "Donated for patient Tania Sultana (Emergency request)."},
        {"19", "2026-10-18", "BIRDEM General Hospital", "1", "Donated for patient Shafiqul Alam (Urgent request)."},
        {"41", "2026-10-22", "Dhaka Medical College Hospital", "1", "Voluntary donation during a university blood donation drive."},
        {"22", "2026-10-27", "National Institute of Cardiovascular Diseases", "1", "Donated for patient Hasina Begum (Urgent request)."},
        {"37", "2026-11-02", "Holy Family Red Crescent Medical College Hospital", "1", "Voluntary donation at the Red Crescent blood donation camp."},
        {"28", "2026-11-05", "Popular Medical College Hospital", "1", "Donated for patient Kazi Anwar Hossain (Normal request)."},
        {"31", "2026-11-13", "Holy Family Red Crescent Medical College Hospital", "1", "Donated for patient Shamima Nasrin (Emergency request)."},
        {"35", "2026-11-21", "Mugda Medical College Hospital", "1", "Donated for patient Rubel Hossain (Urgent request)."},
    };

    // {patientName, bloodGroup, area, hospital, bags, neededDate, contact, priority, status, notes, createdAt}
    private static final String[][] REQUESTS = {
        {"Rahela Begum", "B+", "Shahbag", "Dhaka Medical College Hospital", "1", "2026-09-11", "01863521362", "Urgent", "Fulfilled", "Surgery scheduled the next morning. Attendant: son.", "2026-09-08"},
        {"Md. Abdul Karim", "O+", "Panthapath", "Square Hospitals Ltd.", "1", "2026-09-19", "01886398488", "Normal", "Fulfilled", "Planned operation. Blood needed before admission.", "2026-09-17"},
        {"Sumi Akter", "A+", "Gulshan-2", "United Hospital", "1", "2026-09-27", "01345732840", "Emergency", "Fulfilled", "Emergency caesarean delivery. Attendant: husband.", "2026-09-24"},
        {"Nurul Islam", "B+", "Dhanmondi", "Labaid Specialized Hospital", "1", "2026-10-04", "01534269276", "Normal", "Fulfilled", "Orthopedic surgery. Family contacted through BloodLink.", "2026-10-01"},
        {"Tania Sultana", "O-", "Bashundhara R/A", "Evercare Hospital Dhaka", "1", "2026-10-10", "01609409858", "Emergency", "Fulfilled", "Rare group needed. Donor reached the hospital within two hours.", "2026-10-08"},
        {"Shafiqul Alam", "O+", "Shahbag", "BIRDEM General Hospital", "2", "2026-10-18", "01463884985", "Urgent", "Fulfilled", "Two bags needed. One bag donated via BloodLink, the other arranged by the family.", "2026-10-16"},
        {"Hasina Begum", "B+", "Agargaon", "National Institute of Cardiovascular Diseases", "1", "2026-10-27", "01468306866", "Urgent", "Fulfilled", "Heart surgery admission. Attendant: daughter.", "2026-10-24"},
        {"Kazi Anwar Hossain", "AB+", "Dhanmondi", "Popular Medical College Hospital", "1", "2026-11-05", "01838965013", "Normal", "Fulfilled", "Scheduled transfusion. Donor confirmed by phone.", "2026-11-04"},
        {"Shamima Nasrin", "B+", "Eskaton", "Holy Family Red Crescent Medical College Hospital", "2", "2026-11-13", "01979672683", "Emergency", "Fulfilled", "Two bags needed. One bag donated via BloodLink, the other from the hospital blood bank.", "2026-11-11"},
        {"Rubel Hossain", "O+", "Mugda", "Mugda Medical College Hospital", "1", "2026-11-21", "01781113617", "Urgent", "Fulfilled", "Accident patient. Attendant: brother.", "2026-11-18"},
        {"Rokeya Khatun", "B+", "Sutrapur", "Sir Salimullah Medical College Mitford Hospital", "1", "2026-09-16", "01881635401", "Normal", "Cancelled", "Patient shifted to another hospital. Request cancelled by attendant.", "2026-09-14"},
        {"Abul Kashem", "O+", "Cantonment", "Kurmitola General Hospital", "2", "2026-10-02", "01452761138", "Urgent", "Cancelled", "Required bags arranged by the family.", "2026-09-27"},
        {"Parveen Akter", "A+", "Dhanmondi", "Anwer Khan Modern Medical College Hospital", "1", "2026-10-24", "01892115327", "Normal", "Cancelled", "Surgery postponed by the doctor.", "2026-10-19"},
        {"Delwar Hossain", "AB-", "Shahbag", "Dhaka Medical College Hospital", "1", "2026-11-09", "01418621076", "Emergency", "Cancelled", "Patient recovered. Transfusion no longer needed.", "2026-11-07"},
        {"Salma Khatun", "O+", "Agargaon", "Shaheed Suhrawardy Medical College Hospital", "1", "2026-11-17", "01670775106", "Normal", "Cancelled", "Duplicate request entered by mistake.", "2026-11-14"},
        {"Jahanara Begum", "B+", "Shahbag", "Dhaka Medical College Hospital", "2", "2026-12-02", "01614883615", "Emergency", "Pending", "Needed urgently for surgery. Attendant: son.", "2026-12-01"},
        {"Mizanur Rahman", "O+", "Panthapath", "Square Hospitals Ltd.", "1", "2026-12-04", "01902994461", "Urgent", "Pending", "Planned bypass surgery. Donor needed in two days.", "2026-11-30"},
        {"Anwara Khatun", "A+", "Shyamoli", "Ibn Sina Medical College Hospital", "1", "2026-12-10", "01335161994", "Normal", "Pending", "Regular transfusion patient.", "2026-11-29"},
        {"Faruk Ahmed", "AB+", "Gulshan-2", "United Hospital", "1", "2026-12-05", "01869943982", "Urgent", "Pending", "Cancer treatment. Attendant: wife.", "2026-11-30"},
        {"Mahfuza Akter", "O-", "Bashundhara R/A", "Evercare Hospital Dhaka", "2", "2026-12-02", "01564089487", "Emergency", "Pending", "Rare group. Please call as soon as a donor is found.", "2026-12-01"},
        {"Golam Mostafa", "A-", "Cantonment", "Kurmitola General Hospital", "1", "2026-12-06", "01864397258", "Urgent", "Pending", "Kidney patient. Donor needed before dialysis.", "2026-11-29"},
        {"Rina Das", "B+", "Uttara", "Ahsania Mission Cancer & General Hospital", "1", "2026-12-12", "01844193039", "Normal", "Pending", "Scheduled transfusion next week.", "2026-11-28"},
        {"Shahidul Islam", "O+", "Mugda", "Mugda Medical College Hospital", "3", "2026-12-03", "01555156697", "Emergency", "Pending", "Road accident patient. Three bags needed.", "2026-12-01"},
        {"Layla Parvin", "A+", "Eskaton", "Holy Family Red Crescent Medical College Hospital", "1", "2026-12-15", "01561567959", "Normal", "Pending", "Planned delivery. Donor needed in advance.", "2026-11-27"},
        {"Alamgir Hossain", "B-", "Agargaon", "National Institute of Cardiovascular Diseases", "1", "2026-12-03", "01650565470", "Emergency", "Pending", "Rare group needed for heart surgery.", "2026-11-30"},
        {"Munni Akter", "AB+", "Dhanmondi", "Popular Medical College Hospital", "1", "2026-12-08", "01867090488", "Urgent", "Pending", "Anemia patient. Attendant: mother.", "2026-11-28"},
    };

    private static LocalDate date(String value) {
        return value == null ? null : LocalDate.parse(value);
    }

    private static void log(ActivityRepo logs, String action, LocalDate on) {
        ActivityLog entry = new ActivityLog();
        entry.username = "Admin";
        entry.action = action;
        entry.createdAt = on.atTime(10, 30);
        logs.save(entry);
    }

    @Bean
    CommandLineRunner seedSampleData(DonorRepo donors, DonationRepo donations,
                                     RequestRepo requests, ActivityRepo logs) {
        return args -> {
            // ---- Donors (Donor Registration / Manage Donors / Search Blood Donor) ----
            if (donors.count() == 0) {
                Map<Integer, Donor> saved = new HashMap<>();
                int number = 0;
                for (String[] row : DONORS) {
                    number++;
                    Donor d = new Donor();
                    d.name = row[0];
                    d.phone = row[1];
                    d.email = row[2];
                    d.bloodGroup = row[3];
                    d.gender = row[4];
                    d.dob = date(row[5]);
                    d.area = row[6];
                    d.address = row[7];
                    d.lastDonation = date(row[8]);
                    d.availability = row[9];
                    d.emergencyContact = row[10];
                    d.createdAt = date(row[11]);
                    d = donors.save(d);
                    d.donorCode = String.format("BLD-%05d", d.id);
                    d = donors.save(d);
                    saved.put(number, d);
                    log(logs, "Registered donor: " + d.name, d.createdAt);
                }

                // ---- Donations (Donation Management) ----
                if (donations.count() == 0) {
                    for (String[] row : DONATIONS) {
                        Donor d = saved.get(Integer.parseInt(row[0]));
                        Donation x = new Donation();
                        x.donor = d;
                        x.donationDate = LocalDate.parse(row[1]);
                        x.hospital = row[2];
                        x.bags = Integer.parseInt(row[3]);
                        x.notes = row[4];
                        donations.save(x);
                        log(logs, "Recorded donation", x.donationDate);
                    }
                }
            }

            // ---- Blood requests (Blood Requests) ----
            if (requests.count() == 0) {
                for (String[] row : REQUESTS) {
                    BloodRequest r = new BloodRequest();
                    r.patientName = row[0];
                    r.bloodGroup = row[1];
                    r.area = row[2];
                    r.hospital = row[3];
                    r.bags = Integer.parseInt(row[4]);
                    r.neededDate = date(row[5]);
                    r.contact = row[6];
                    r.priority = row[7];
                    r.status = row[8];
                    r.notes = row[9];
                    r.createdAt = date(row[10]);
                    r = requests.save(r);
                    r.requestCode = String.format("REQ-%05d", r.id);
                    requests.save(r);
                    log(logs, "Created blood request", r.createdAt);
                    if (!"Pending".equals(r.status)) {
                        log(logs, "Changed request status to " + r.status, r.neededDate);
                    }
                }
            }
        };
    }
}
