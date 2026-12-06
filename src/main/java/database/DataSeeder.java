package database;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import classes.*;
import database.crud.*;

public class DataSeeder {

    static int defaultCountryId;
    private static int ticketSeq = 1;

    public static void main(String[] args) {
        try {
            seed();
            System.out.println("Succes");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static void seed() throws Exception {
        ticketSeq = 1;

        int[] regionIds = new int[5];
        regionIds[0] = region("Europe");
        regionIds[1] = region("Asia");
        regionIds[2] = region("North America");
        regionIds[3] = region("Africa");
        regionIds[4] = region("South America");

        int[] countryIds = new int[12];
        countryIds[0] = country(regionIds[0], "Turkey");
        countryIds[1] = country(regionIds[0], "Greece");
        countryIds[2] = country(regionIds[0], "Italy");
        countryIds[3] = country(regionIds[0], "Spain");
        countryIds[4] = country(regionIds[0], "France");
        countryIds[5] = country(regionIds[0], "Croatia");
        countryIds[6] = country(regionIds[0], "Germany");
        countryIds[7] = country(regionIds[0], "United Kingdom");
        countryIds[8] = country(regionIds[3], "Egypt");
        countryIds[9] = country(regionIds[2], "United States");
        countryIds[10] = country(regionIds[4], "Brazil");
        countryIds[11] = country(regionIds[1], "Japan");
        defaultCountryId = countryIds[0];

        int[] portTypeIds = new int[3];
        portTypeIds[0] = portType("Cruise Terminal");
        portTypeIds[1] = portType("Commercial Port");
        portTypeIds[2] = portType("Marina");

        int[] portIds = new int[13];
        portIds[0] = port(countryIds[0], portTypeIds[0], "Istanbul Galataport", "Istanbul", 12000);
        portIds[1] = port(countryIds[0], portTypeIds[0], "Izmir Port", "Izmir", 8000);
        portIds[2] = port(countryIds[0], portTypeIds[0], "Kusadasi Port", "Kusadasi", 6000);
        portIds[3] = port(countryIds[0], portTypeIds[2], "Bodrum Marina", "Bodrum", 1500);
        portIds[4] = port(countryIds[1], portTypeIds[0], "Piraeus Port", "Piraeus", 15000);
        portIds[5] = port(countryIds[1], portTypeIds[1], "Santorini Athinios Port", "Santorini", 4000);
        portIds[6] = port(countryIds[2], portTypeIds[0], "Civitavecchia Port", "Civitavecchia", 14000);
        portIds[7] = port(countryIds[2], portTypeIds[0], "Venice Maritime Terminal", "Venice", 10000);
        portIds[8] = port(countryIds[3], portTypeIds[0], "Barcelona Cruise Port", "Barcelona", 18000);
        portIds[9] = port(countryIds[4], portTypeIds[1], "Marseille Provence Port", "Marseille", 9000);
        portIds[10] = port(countryIds[5], portTypeIds[0], "Dubrovnik Gruz Port", "Dubrovnik", 5000);
        portIds[11] = port(countryIds[8], portTypeIds[1], "Alexandria Port", "Alexandria", 7000);
        portIds[12] = port(countryIds[9], portTypeIds[0], "PortMiami", "Miami", 25000);

        int[] shipModelIds = new int[3];
        shipModelIds[0] = shipModel("Aurora Class", 2015, 32, 10);
        shipModelIds[1] = shipModel("Poseidon Class", 2019, 42, 12);
        shipModelIds[2] = shipModel("Neptune Class", 2022, 55, 14);

        int[] shipIds = new int[4];
        shipIds[0] = ship(shipModelIds[0], "Aurora Star", "TR-CR-1001", true);
        shipIds[1] = ship(shipModelIds[1], "Blue Horizon", "TR-CR-1002", true);
        shipIds[2] = ship(shipModelIds[2], "Mediterranean Pearl", "TR-CR-1003", true);
        shipIds[3] = ship(shipModelIds[1], "Ocean Voyager", "TR-CR-1004", true);

        shipMaintenance(shipIds[0], "2025-03-10", "Engine overhaul", "12500.00");
        shipMaintenance(shipIds[0], "2025-08-11", "Hull inspection and repainting", "8900.50");
        shipMaintenance(shipIds[1], "2025-03-12", "Navigation system upgrade", "15400.00");
        shipMaintenance(shipIds[1], "2025-08-13", "Air conditioning service", "4300.75");
        shipMaintenance(shipIds[2], "2025-03-14", "Lifeboat inspection", "3200.00");
        shipMaintenance(shipIds[2], "2025-08-15", "Generator replacement", "27800.00");
        shipMaintenance(shipIds[3], "2025-03-16", "Interior renovation", "19500.00");
        shipMaintenance(shipIds[3], "2025-08-17", "Propeller polishing", "6100.25");

        int[] cabinTypeIds = new int[4];
        cabinTypeIds[0] = cabinType("Inside", "450.00");
        cabinTypeIds[1] = cabinType("Ocean View", "700.00");
        cabinTypeIds[2] = cabinType("Balcony", "1000.00");
        cabinTypeIds[3] = cabinType("Suite", "2000.00");

        // Kabin sayisi gemi modeline gore: Aurora (gemi 0) 12, Poseidon (gemi 1 ve 3) 16, Neptune (gemi 2) 20.
        // Model kapasitesi (max_passenger) = gemideki toplam yatak sayisi: 32 / 42 / 55.
        int[][] cabinIds = new int[4][];
        for (int s = 0; s < 4; s++) {
            int p = s + 1;
            cabinIds[s] = new int[(s == 2) ? 20 : (s == 1 || s == 3) ? 16 : 12];
            cabinIds[s][0] = cabin(shipIds[s], cabinTypeIds[0], "3" + p + "01", 3, 2);
            cabinIds[s][1] = cabin(shipIds[s], cabinTypeIds[0], "3" + p + "02", 3, 2);
            cabinIds[s][2] = cabin(shipIds[s], cabinTypeIds[0], "3" + p + "03", 3, 2);
            cabinIds[s][3] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "01", 4, 2);
            cabinIds[s][4] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "02", 4, 2);
            cabinIds[s][5] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "03", 4, 2);
            cabinIds[s][6] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "01", 5, 3);
            cabinIds[s][7] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "02", 5, 3);
            cabinIds[s][8] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "03", 5, 3);
            cabinIds[s][9] = cabin(shipIds[s], cabinTypeIds[2], "6" + p + "01", 6, 3);
            cabinIds[s][10] = cabin(shipIds[s], cabinTypeIds[3], "6" + p + "02", 6, 4);
            cabinIds[s][11] = cabin(shipIds[s], cabinTypeIds[3], "6" + p + "03", 6, 4);
            if (s == 1 || s == 3) {
                cabinIds[s][12] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "04", 4, 2);
                cabinIds[s][13] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "05", 4, 2);
                cabinIds[s][14] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "04", 5, 3);
                cabinIds[s][15] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "05", 5, 3);
            }
            if (s == 2) {
                cabinIds[s][12] = cabin(shipIds[s], cabinTypeIds[0], "3" + p + "04", 3, 2);
                cabinIds[s][13] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "04", 4, 2);
                cabinIds[s][14] = cabin(shipIds[s], cabinTypeIds[1], "4" + p + "05", 4, 2);
                cabinIds[s][15] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "04", 5, 3);
                cabinIds[s][16] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "05", 5, 3);
                cabinIds[s][17] = cabin(shipIds[s], cabinTypeIds[2], "5" + p + "06", 5, 3);
                cabinIds[s][18] = cabin(shipIds[s], cabinTypeIds[3], "6" + p + "04", 6, 4);
                cabinIds[s][19] = cabin(shipIds[s], cabinTypeIds[3], "6" + p + "05", 6, 4);
            }
        }

        int[] roleIds = new int[8];
        roleIds[0] = role("Captain", "Deck");
        roleIds[1] = role("First Officer", "Deck");
        roleIds[2] = role("Chief Engineer", "Engineering");
        roleIds[3] = role("Chef", "Hotel");
        roleIds[4] = role("Waiter", "Hotel");
        roleIds[5] = role("Cabin Steward", "Hotel");
        roleIds[6] = role("Entertainer", "Entertainment");
        roleIds[7] = role("Doctor", "Medical");

        int[] employeeIds = new int[24];
        employeeIds[0] = employee(roleIds[0], "10000000000", "Mehmet", "Yilmaz", "2015-01-01", "9000.00");
        employeeIds[1] = employee(roleIds[0], "10000007919", "Ahmet", "Yildiz", "2016-02-04", "9150.00");
        employeeIds[2] = employee(roleIds[1], "10000015838", "Mustafa", "Kilic", "2017-03-07", "6800.00");
        employeeIds[3] = employee(roleIds[1], "10000023757", "Ayse", "Kurt", "2018-04-10", "6950.00");
        employeeIds[4] = employee(roleIds[2], "10000031676", "Fatma", "Erdogan", "2019-05-13", "7600.00");
        employeeIds[5] = employee(roleIds[2], "10000039595", "Zeynep", "Kaya", "2020-06-16", "7000.00");
        employeeIds[6] = employee(roleIds[3], "10000047514", "Emre", "Aydin", "2021-07-19", "4650.00");
        employeeIds[7] = employee(roleIds[3], "10000055433", "Burak", "Aslan", "2022-08-22", "4800.00");
        employeeIds[8] = employee(roleIds[3], "10000063352", "Elif", "Ozdemir", "2023-09-25", "4950.00");
        employeeIds[9] = employee(roleIds[4], "10000071271", "Deniz", "Gunes", "2015-10-01", "3100.00");
        employeeIds[10] = employee(roleIds[4], "10000079190", "Can", "Demir", "2016-11-04", "2500.00");
        employeeIds[11] = employee(roleIds[4], "10000087109", "Selin", "Ozturk", "2017-12-07", "2650.00");
        employeeIds[12] = employee(roleIds[4], "10000095028", "Murat", "Cetin", "2018-01-10", "2800.00");
        employeeIds[13] = employee(roleIds[5], "10000102947", "Ozge", "Polat", "2019-02-13", "2750.00");
        employeeIds[14] = employee(roleIds[5], "10000110866", "Kemal", "Bulut", "2020-03-16", "2900.00");
        employeeIds[15] = employee(roleIds[5], "10000118785", "Hakan", "Celik", "2021-04-19", "2300.00");
        employeeIds[16] = employee(roleIds[5], "10000126704", "Cem", "Arslan", "2022-05-22", "2450.00");
        employeeIds[17] = employee(roleIds[6], "10000134623", "Derya", "Kara", "2023-06-25", "3800.00");
        employeeIds[18] = employee(roleIds[6], "10000142542", "Baris", "Tas", "2015-07-01", "3950.00");
        employeeIds[19] = employee(roleIds[6], "10000150461", "Gizem", "Yavuz", "2016-08-04", "4100.00");
        employeeIds[20] = employee(roleIds[7], "10000158380", "Tolga", "Sahin", "2017-09-07", "8000.00");
        employeeIds[21] = employee(roleIds[7], "10000166299", "Merve", "Dogan", "2018-10-10", "8150.00");
        employeeIds[22] = employee(roleIds[4], "10000174218", "Onur", "Koc", "2019-11-13", "2800.00");
        employeeIds[23] = employee(roleIds[5], "10000182137", "Seda", "Aksoy", "2020-12-16", "2750.00");

        for (int i = 0; i < employeeIds.length; i++) {
            employeePhone(employeeIds[i], String.format("0532100%04d", i * 13), "Mobile");
            employeeAddress(employeeIds[i], countryIds[0], (10 + i) + " Sahil Caddesi, Istanbul", String.format("34%03d", i));
        }

        int[] passengerTypeIds = new int[4];
        passengerTypeIds[0] = passengerType("Adult", "0.00");
        passengerTypeIds[1] = passengerType("Child", "50.00");
        passengerTypeIds[2] = passengerType("Senior", "15.00");
        passengerTypeIds[3] = passengerType("Student", "10.00");

        int[] passengerIds = new int[40];
        passengerIds[0] = passenger(passengerTypeIds[0], countryIds[3], null, "10000000001", "John", "Smith", "Male", "1974-02-27", "john@gmail.com", "12345");
        passengerIds[1] = passenger(passengerTypeIds[0], countryIds[6], null, "10000000002", "Maria", "Garcia", "Female", "1971-09-07");
        passengerIds[2] = passenger(passengerTypeIds[0], countryIds[0], "20000209458", null, "Mustafa", "Koc", "Male", "1970-04-03");
        passengerIds[3] = passenger(passengerTypeIds[0], countryIds[6], null, "10000000003", "Sofia", "Wilson", "Female", "1992-02-08");
        passengerIds[4] = passenger(passengerTypeIds[1], countryIds[9], null, "10000000004", "Luca", "Weber", "Male", "2018-01-18");
        passengerIds[5] = passenger(passengerTypeIds[2], countryIds[8], null, "10000000005", "Emma", "Sato", "Female", "1951-09-04");
        passengerIds[6] = passenger(passengerTypeIds[3], countryIds[7], null, "10000000006", "Pierre", "Rossi", "Male", "2003-02-19");
        passengerIds[7] = passenger(passengerTypeIds[0], countryIds[7], null, "10000000007", "Anna", "Schmidt", "Female", "1977-12-03");
        passengerIds[8] = passenger(passengerTypeIds[2], countryIds[7], null, "10000000008", "Carlos", "Brown", "Male", "1952-07-25");
        passengerIds[9] = passenger(passengerTypeIds[0], countryIds[3], null, "10000000009", "Yuki", "Lopez", "Female", "1994-04-26");
        passengerIds[10] = passenger(passengerTypeIds[0], countryIds[0], "20001047290", null, "Can", "Bulut", "Male", "1980-09-16");
        passengerIds[11] = passenger(passengerTypeIds[0], countryIds[3], null, "10000000010", "Olga", "Muller", "Female", "1993-02-17");
        passengerIds[12] = passenger(passengerTypeIds[0], countryIds[4], null, "10000000011", "James", "Dubois", "Male", "1975-07-02");
        passengerIds[13] = passenger(passengerTypeIds[0], countryIds[9], null, "10000000012", "Laura", "Tanaka", "Female", "1969-06-23");
        passengerIds[14] = passenger(passengerTypeIds[1], countryIds[3], null, "10000000013", "Marco", "Ferrari", "Male", "2019-05-16");
        passengerIds[15] = passenger(passengerTypeIds[2], countryIds[10], null, "10000000014", "Julia", "Martin", "Female", "1956-11-19");
        passengerIds[16] = passenger(passengerTypeIds[3], countryIds[9], null, "10000000015", "John", "Smith", "Male", "2005-11-12");
        passengerIds[17] = passenger(passengerTypeIds[0], countryIds[0], "20001780393", null, "Derya", "Yavuz", "Female", "1994-02-16");
        passengerIds[18] = passenger(passengerTypeIds[2], countryIds[0], "20001885122", null, "Baris", "Aydin", "Male", "1947-07-13");
        passengerIds[19] = passenger(passengerTypeIds[0], countryIds[8], null, "10000000016", "Sofia", "Wilson", "Female", "1996-07-18");
        passengerIds[20] = passenger(passengerTypeIds[0], countryIds[2], null, "10000000017", "Luca", "Weber", "Male", "1973-05-23");
        passengerIds[21] = passenger(passengerTypeIds[0], countryIds[4], null, "10000000018", "Emma", "Sato", "Female", "1987-02-06");
        passengerIds[22] = passenger(passengerTypeIds[0], countryIds[0], "20002304038", null, "Onur", "Kilic", "Male", "1979-10-06");
        passengerIds[23] = passenger(passengerTypeIds[0], countryIds[2], null, "10000000019", "Anna", "Schmidt", "Female", "1983-09-12");
        passengerIds[24] = passenger(passengerTypeIds[1], countryIds[7], null, "10000000020", "Carlos", "Brown", "Male", "2014-10-21");
        passengerIds[25] = passenger(passengerTypeIds[2], countryIds[9], null, "10000000021", "Yuki", "Lopez", "Female", "1958-07-13");
        passengerIds[26] = passenger(passengerTypeIds[3], countryIds[4], null, "10000000022", "Ahmed", "Costa", "Male", "2005-01-07");
        passengerIds[27] = passenger(passengerTypeIds[0], countryIds[0], "20002827683", null, "Ayse", "Gunes", "Female", "1978-06-20");
        passengerIds[28] = passenger(passengerTypeIds[2], countryIds[0], "20002932412", null, "Fatma", "Sahin", "Female", "1954-09-04");
        passengerIds[29] = passenger(passengerTypeIds[0], countryIds[3], null, "10000000023", "Laura", "Tanaka", "Female", "1966-10-13");
        passengerIds[30] = passenger(passengerTypeIds[0], countryIds[0], "20003141870", null, "Emre", "Tas", "Male", "1981-08-04");
        passengerIds[31] = passenger(passengerTypeIds[0], countryIds[0], "20003246599", null, "Burak", "Kaya", "Male", "1996-05-03");
        passengerIds[32] = passenger(passengerTypeIds[0], countryIds[0], "20003351328", null, "Elif", "Arslan", "Female", "1971-08-27");
        passengerIds[33] = passenger(passengerTypeIds[0], countryIds[10], null, "10000000024", "Maria", "Garcia", "Female", "1975-09-12");
        passengerIds[34] = passenger(passengerTypeIds[1], countryIds[0], "20003560786", null, "Can", "Bulut", "Male", "2012-05-21");
        passengerIds[35] = passenger(passengerTypeIds[2], countryIds[8], null, "10000000025", "Sofia", "Wilson", "Female", "1953-03-12");
        passengerIds[36] = passenger(passengerTypeIds[3], countryIds[11], null, "10000000026", "Luca", "Weber", "Male", "2006-06-21");
        passengerIds[37] = passenger(passengerTypeIds[0], countryIds[1], null, "10000000027", "Emma", "Sato", "Female", "1977-12-26");
        passengerIds[38] = passenger(passengerTypeIds[2], countryIds[1], null, "10000000028", "Pierre", "Rossi", "Male", "1952-12-01");
        passengerIds[39] = passenger(passengerTypeIds[0], countryIds[0], "20004084431", null, "Hakan", "Dogan", "Male", "1982-12-20");

        int[] paxCountryIdx = {
            3, 6, 0, 6, 9, 8, 7, 7, 7, 3,
            0, 3, 4, 9, 3, 10, 9, 0, 0, 8,
            2, 4, 0, 2, 7, 9, 4, 0, 0, 3,
            0, 0, 0, 10, 0, 8, 11, 1, 1, 0
        };
        for (int i = 0; i < passengerIds.length; i++) {
            passengerPhone(passengerIds[i], String.format("0541200%04d", i * 17), "Mobile");
            passengerAddress(passengerIds[i], countryIds[paxCountryIdx[i]], (5 + i) + " Main Street", String.format("%05d", 10000 + i * 11));
        }

        int[] voyageTypeIds = new int[3];
        voyageTypeIds[0] = voyageType("Mediterranean Cruise");
        voyageTypeIds[1] = voyageType("Aegean Cruise");
        voyageTypeIds[2] = voyageType("Adriatic Cruise");

        int[] routeIds = new int[3];
        routeIds[0] = route("Istanbul - Aegean Loop");
        routeIds[1] = route("Western Mediterranean");
        routeIds[2] = route("Adriatic Explorer");

        int[][] routeStopIds = new int[3][];
        routeStopIds[0] = new int[5];
        routeStopIds[0][0] = routeStop(routeIds[0], portIds[0], 1);
        routeStopIds[0][1] = routeStop(routeIds[0], portIds[2], 2);
        routeStopIds[0][2] = routeStop(routeIds[0], portIds[5], 3);
        routeStopIds[0][3] = routeStop(routeIds[0], portIds[4], 4);
        routeStopIds[0][4] = routeStop(routeIds[0], portIds[1], 5);

        routeStopIds[1] = new int[4];
        routeStopIds[1][0] = routeStop(routeIds[1], portIds[8], 1);
        routeStopIds[1][1] = routeStop(routeIds[1], portIds[9], 2);
        routeStopIds[1][2] = routeStop(routeIds[1], portIds[6], 3);
        routeStopIds[1][3] = routeStop(routeIds[1], portIds[4], 4);

        routeStopIds[2] = new int[4];
        routeStopIds[2][0] = routeStop(routeIds[2], portIds[7], 1);
        routeStopIds[2][1] = routeStop(routeIds[2], portIds[10], 2);
        routeStopIds[2][2] = routeStop(routeIds[2], portIds[4], 3);
        routeStopIds[2][3] = routeStop(routeIds[2], portIds[0], 4);

        int[] voyageIds = new int[10];

        voyageIds[0] = voyage(voyageTypeIds[0], routeIds[0], shipIds[0], "2026-08-05 17:00:00", "2026-08-10 08:00:00", "Completed");
        addStops(voyageIds[0], routeStopIds[0], "2026-08-05");
        addCrew(voyageIds[0], employeeIds, new int[]{0, 2, 7, 11, 14, 21});

        voyageIds[1] = voyage(voyageTypeIds[1], routeIds[1], shipIds[1], "2026-09-10 17:00:00", "2026-09-14 08:00:00", "Completed");
        addStops(voyageIds[1], routeStopIds[1], "2026-09-10");
        addCrew(voyageIds[1], employeeIds, new int[]{1, 3, 6, 10, 15, 20});

        voyageIds[2] = voyage(voyageTypeIds[2], routeIds[2], shipIds[2], "2026-10-15 17:00:00", "2026-10-19 08:00:00", "Completed");
        addStops(voyageIds[2], routeStopIds[2], "2026-10-15");
        addCrew(voyageIds[2], employeeIds, new int[]{0, 4, 8, 12, 16, 19});

        voyageIds[3] = voyage(voyageTypeIds[0], routeIds[0], shipIds[3], "2026-11-05 17:00:00", "2026-11-10 08:00:00", "Cancelled");
        addStops(voyageIds[3], routeStopIds[0], "2026-11-05");
        addCrew(voyageIds[3], employeeIds, new int[]{1, 5, 7, 9, 13, 21});

        voyageIds[4] = voyage(voyageTypeIds[2], routeIds[2], shipIds[2], "2026-12-05 17:00:00", "2026-12-09 08:00:00", "Scheduled");
        addStops(voyageIds[4], routeStopIds[2], "2026-12-05");
        addCrew(voyageIds[4], employeeIds, new int[]{0, 2, 11, 15, 19, 22});

        voyageIds[5] = voyage(voyageTypeIds[0], routeIds[0], shipIds[0], "2027-01-10 17:00:00", "2027-01-15 08:00:00", "Scheduled");
        addStops(voyageIds[5], routeStopIds[0], "2027-01-10");
        addCrew(voyageIds[5], employeeIds, new int[]{1, 3, 6, 12, 20, 23});

        voyageIds[6] = voyage(voyageTypeIds[1], routeIds[1], shipIds[3], "2027-02-14 17:00:00", "2027-02-18 08:00:00", "Scheduled");
        addStops(voyageIds[6], routeStopIds[1], "2027-02-14");
        addCrew(voyageIds[6], employeeIds, new int[]{0, 2, 5, 10, 13, 20});

        voyageIds[7] = voyage(voyageTypeIds[2], routeIds[2], shipIds[1], "2027-03-20 17:00:00", "2027-03-24 08:00:00", "Scheduled");
        addStops(voyageIds[7], routeStopIds[2], "2027-03-20");
        addCrew(voyageIds[7], employeeIds, new int[]{1, 5, 12, 14, 22, 23});

        voyageIds[8] = voyage(voyageTypeIds[0], routeIds[0], shipIds[0], "2027-04-12 17:00:00", "2027-04-17 08:00:00", "Scheduled");
        addStops(voyageIds[8], routeStopIds[0], "2027-04-12");
        addCrew(voyageIds[8], employeeIds, new int[]{0, 4, 8, 9, 16, 18});

        voyageIds[9] = voyage(voyageTypeIds[1], routeIds[1], shipIds[2], "2027-05-18 17:00:00", "2027-05-22 08:00:00", "Scheduled");
        addStops(voyageIds[9], routeStopIds[1], "2027-05-18");
        addCrew(voyageIds[9], employeeIds, new int[]{1, 3, 6, 11, 17, 21});

        int[] ticketTypeIds = new int[3];
        ticketTypeIds[0] = ticketType("Economy", "1.00", 20);
        ticketTypeIds[1] = ticketType("Standard", "1.25", 30);
        ticketTypeIds[2] = ticketType("Premium", "1.75", 40);

        // Her seferin gemisi (voyageIds ile ayni sira): kota toplami = o gemideki kabin sayisi.
        int[] voyageShipIdx = {0, 1, 2, 3, 2, 0, 3, 1, 0, 2};
        for (int i = 0; i < voyageIds.length; i++) {
            int cabinCount = cabinIds[voyageShipIdx[i]].length;
            int ecoQuota = (int) Math.round(cabinCount * 0.40);
            int stdQuota = (int) Math.round(cabinCount * 0.35);
            int preQuota = cabinCount - ecoQuota - stdQuota;
            voyageTicketQuota(voyageIds[i], ticketTypeIds[0], ecoQuota);
            voyageTicketQuota(voyageIds[i], ticketTypeIds[1], stdQuota);
            voyageTicketQuota(voyageIds[i], ticketTypeIds[2], preQuota);
        }

        int[] agencyIds = new int[4];
        agencyIds[0] = agency("Blue Wave Travel", "Mehmet Kaya", "5.00");
        agencyIds[1] = agency("Sunrise Tours", "Elena Rossi", "7.50");
        agencyIds[2] = agency("Global Cruise Agency", "Michael Brown", "6.00");
        agencyIds[3] = agency("Anatolia Holidays", "Ayse Demir", "4.50");

        int[] paymentMethodIds = new int[4];
        paymentMethodIds[0] = paymentMethod("Credit Card");
        paymentMethodIds[1] = paymentMethod("Debit Card");
        paymentMethodIds[2] = paymentMethod("Bank Transfer");
        paymentMethodIds[3] = paymentMethod("Cash");

        sellTicket(voyageIds[0], passengerIds[0],  cabinIds[0][0], ticketTypeIds[0], null,        "2026-07-01 10:15:00", "450.00",  "Expired",   paymentMethodIds[0], true,  false);
        sellTicket(voyageIds[0], passengerIds[10], cabinIds[0][2], ticketTypeIds[2], null,        "2026-07-10 10:27:00", "787.50",  "Completed", paymentMethodIds[1], true,  false);
        sellTicket(voyageIds[0], passengerIds[8],  cabinIds[0][8], ticketTypeIds[0], agencyIds[2],"2026-07-12 10:18:00", "850.00",  "Completed", paymentMethodIds[2], true,  true);
        sellTicket(voyageIds[0], passengerIds[1],  cabinIds[0][10],ticketTypeIds[2], agencyIds[3],"2026-07-15 10:03:00", "3500.00", "Completed", paymentMethodIds[3], true,  false);
        sellTicket(voyageIds[0], passengerIds[9],  cabinIds[0][11],ticketTypeIds[2], agencyIds[1],"2026-07-18 10:09:00", "3500.00", "Completed", paymentMethodIds[1], true,  true);
        sellTicket(voyageIds[0], passengerIds[29], cabinIds[0][5], ticketTypeIds[1], agencyIds[0],"2026-07-22 10:30:00", "875.00",  "Completed", paymentMethodIds[0], true,  false);

        sellTicket(voyageIds[1], passengerIds[32], cabinIds[1][6], ticketTypeIds[1], agencyIds[0],"2026-08-14 10:42:00", "1250.00", "Completed", paymentMethodIds[1], true,  false);
        sellTicket(voyageIds[1], passengerIds[15], cabinIds[1][1], ticketTypeIds[2], null,        "2026-08-15 10:09:00", "669.38",  "Completed", paymentMethodIds[0], true,  true);
        sellTicket(voyageIds[1], passengerIds[33], cabinIds[1][11],ticketTypeIds[1], agencyIds[3],"2026-08-20 10:42:00", "2500.00", "Completed", paymentMethodIds[3], true,  false);
        sellTicket(voyageIds[1], passengerIds[16], cabinIds[1][7], ticketTypeIds[2], agencyIds[3],"2026-08-22 10:26:00", "1575.00", "Cancelled", paymentMethodIds[0], false, true);
        sellTicket(voyageIds[1], passengerIds[35], cabinIds[1][5], ticketTypeIds[0], agencyIds[2],"2026-08-25 10:29:00", "595.00",  "Completed", paymentMethodIds[2], true,  false);
        sellTicket(voyageIds[1], passengerIds[12], cabinIds[1][0], ticketTypeIds[2], agencyIds[0],"2026-08-29 10:58:00", "787.50",  "Completed", paymentMethodIds[0], true,  false);

        sellTicket(voyageIds[2], passengerIds[2],  cabinIds[2][0], ticketTypeIds[0], null,        "2026-09-10 11:00:00", "450.00",  "Completed", paymentMethodIds[0], true,  false);
        sellTicket(voyageIds[2], passengerIds[7],  cabinIds[2][3], ticketTypeIds[1], agencyIds[1],"2026-09-14 14:20:00", "875.00",  "Completed", paymentMethodIds[1], true,  false);
        sellTicket(voyageIds[2], passengerIds[18], cabinIds[2][6], ticketTypeIds[2], agencyIds[2],"2026-09-18 09:45:00", "1487.50", "Expired",   paymentMethodIds[2], true,  false);
        sellTicket(voyageIds[2], passengerIds[22], cabinIds[2][10],ticketTypeIds[2], null,        "2026-09-21 16:10:00", "3500.00", "Completed", paymentMethodIds[0], true,  true);
        sellTicket(voyageIds[2], passengerIds[31], cabinIds[2][4], ticketTypeIds[1], agencyIds[3],"2026-09-25 13:30:00", "875.00",  "Completed", paymentMethodIds[3], true,  false);

        sellTicket(voyageIds[3], passengerIds[14], cabinIds[3][0], ticketTypeIds[0], agencyIds[0],"2026-10-02 10:00:00", "225.00",  "Cancelled", paymentMethodIds[0], false, false);
        sellTicket(voyageIds[3], passengerIds[23], cabinIds[3][3], ticketTypeIds[1], null,        "2026-10-05 12:15:00", "875.00",  "Cancelled", paymentMethodIds[1], false, false);
        sellTicket(voyageIds[3], passengerIds[39], cabinIds[3][10],ticketTypeIds[2], agencyIds[1],"2026-10-08 15:40:00", "3500.00", "Cancelled", paymentMethodIds[2], false, true);

        sellTicket(voyageIds[4], passengerIds[5],  cabinIds[2][10],ticketTypeIds[1], agencyIds[0],"2026-10-03 10:35:00", "2125.00", "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[4], passengerIds[17], cabinIds[2][1], ticketTypeIds[0], null,        "2026-10-16 10:07:00", "450.00",  "Active",    paymentMethodIds[1], false, true);
        sellTicket(voyageIds[4], passengerIds[3],  cabinIds[2][4], ticketTypeIds[1], null,        "2026-10-07 10:33:00", "875.00",  "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[4], passengerIds[11], cabinIds[2][11],ticketTypeIds[1], agencyIds[2],"2026-11-01 10:16:00", "2500.00", "Active",    paymentMethodIds[0], false, true);
        sellTicket(voyageIds[4], passengerIds[27], cabinIds[2][3], ticketTypeIds[0], agencyIds[3],"2026-11-02 10:42:00", "700.00",  "Active",    paymentMethodIds[3], false, false);
        sellTicket(voyageIds[4], passengerIds[1],  cabinIds[2][6], ticketTypeIds[1], agencyIds[1],"2026-11-08 10:05:00", "1250.00", "Cancelled", paymentMethodIds[2], false, false);

        sellTicket(voyageIds[5], passengerIds[0],  cabinIds[0][2], ticketTypeIds[1], agencyIds[2],"2026-11-10 10:29:00", "562.50",  "Active",    paymentMethodIds[0], false, false);
        sellTicket(voyageIds[5], passengerIds[18], cabinIds[0][4], ticketTypeIds[0], agencyIds[2],"2026-11-12 10:00:00", "595.00",  "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[5], passengerIds[2],  cabinIds[0][5], ticketTypeIds[0], null,        "2026-11-14 10:05:00", "700.00",  "Active",    paymentMethodIds[0], false, true);
        sellTicket(voyageIds[5], passengerIds[29], cabinIds[0][10],ticketTypeIds[0], agencyIds[2],"2026-11-15 10:40:00", "2000.00", "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[5], passengerIds[11], cabinIds[0][8], ticketTypeIds[2], null,        "2026-11-17 10:48:00", "1750.00", "Active",    paymentMethodIds[2], false, true);
        sellTicket(voyageIds[5], passengerIds[10], cabinIds[0][9], ticketTypeIds[0], null,        "2026-11-18 10:40:00", "1000.00", "Active",    paymentMethodIds[1], false, false);

        sellTicket(voyageIds[6], passengerIds[30], cabinIds[3][7], ticketTypeIds[2], null,        "2026-11-05 10:04:00", "1750.00", "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[6], passengerIds[16], cabinIds[3][6], ticketTypeIds[2], null,        "2026-11-08 10:00:00", "1575.00", "Active",    paymentMethodIds[0], false, true);
        sellTicket(voyageIds[6], passengerIds[4],  cabinIds[3][1], ticketTypeIds[2], agencyIds[3],"2026-11-10 10:45:00", "393.75",  "Active",    paymentMethodIds[0], false, false);
        sellTicket(voyageIds[6], passengerIds[38], cabinIds[3][11],ticketTypeIds[2], agencyIds[1],"2026-11-12 10:05:00", "2975.00", "Cancelled", paymentMethodIds[3], false, false);
        sellTicket(voyageIds[6], passengerIds[15], cabinIds[3][4], ticketTypeIds[1], agencyIds[1],"2026-11-14 10:04:00", "743.75",  "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[6], passengerIds[13], cabinIds[3][10],ticketTypeIds[1], agencyIds[1],"2026-11-16 10:17:00", "2500.00", "Active",    paymentMethodIds[1], false, true);

        sellTicket(voyageIds[7], passengerIds[0],  cabinIds[1][2], ticketTypeIds[1], null,        "2026-11-11 10:19:00", "562.50",  "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[7], passengerIds[20], cabinIds[1][5], ticketTypeIds[0], agencyIds[2],"2026-11-13 10:03:00", "700.00",  "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[7], passengerIds[21], cabinIds[1][1], ticketTypeIds[1], null,        "2026-11-15 10:12:00", "562.50",  "Active",    paymentMethodIds[0], false, true);
        sellTicket(voyageIds[7], passengerIds[25], cabinIds[1][6], ticketTypeIds[2], null,        "2026-11-17 10:46:00", "1487.50", "Active",    paymentMethodIds[3], false, false);
        sellTicket(voyageIds[7], passengerIds[12], cabinIds[1][10],ticketTypeIds[1], agencyIds[3],"2026-11-19 10:18:00", "2500.00", "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[7], passengerIds[16], cabinIds[1][8], ticketTypeIds[1], agencyIds[3],"2026-11-20 10:35:00", "1125.00", "Cancelled", paymentMethodIds[1], false, true);

        sellTicket(voyageIds[8], passengerIds[6],  cabinIds[0][0], ticketTypeIds[0], null,        "2026-11-18 11:10:00", "405.00",  "Active",    paymentMethodIds[0], false, false);
        sellTicket(voyageIds[8], passengerIds[19], cabinIds[0][3], ticketTypeIds[1], agencyIds[0],"2026-11-19 14:00:00", "875.00",  "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[8], passengerIds[24], cabinIds[0][6], ticketTypeIds[1], agencyIds[1],"2026-11-20 16:30:00", "625.00",  "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[8], passengerIds[34], cabinIds[0][10],ticketTypeIds[2], null,        "2026-11-21 09:20:00", "1750.00", "Active",    paymentMethodIds[0], false, true);

        sellTicket(voyageIds[9], passengerIds[26], cabinIds[2][0], ticketTypeIds[0], agencyIds[2],"2026-11-19 10:00:00", "405.00",  "Active",    paymentMethodIds[0], false, false);
        sellTicket(voyageIds[9], passengerIds[28], cabinIds[2][4], ticketTypeIds[1], null,        "2026-11-20 12:45:00", "743.75",  "Active",    paymentMethodIds[1], false, false);
        sellTicket(voyageIds[9], passengerIds[36], cabinIds[2][7], ticketTypeIds[2], agencyIds[3],"2026-11-21 15:15:00", "1575.00", "Active",    paymentMethodIds[2], false, false);
        sellTicket(voyageIds[9], passengerIds[37], cabinIds[2][11],ticketTypeIds[2], null,        "2026-11-22 18:00:00", "3500.00", "Active",    paymentMethodIds[0], false, true);

        Passenger captainAsPassenger = new Passenger();
        captainAsPassenger.setPersonId(employeeIds[0]);
        captainAsPassenger.setPassengerTypeId(passengerTypeIds[0]);
        PassengerCRUD.addPassenger(captainAsPassenger);

        int adminPersonId = person(countryIds[0], "30000000000", null, "admin@cruise.com", "admin123", "Admin", "User", "Male", "1985-05-05");
        Admin admin = new Admin();
        admin.setPersonId(adminPersonId);
        admin.setAdminLevel("Super");
        AdminCRUD.addAdmin(admin);
        personPhone(adminPersonId, "05330000000", "Mobile");

        Cart cart = new Cart();
        cart.setPassengerId(passengerIds[0]);
        cart.setStatus("Active");
        int cartId = CartCRUD.addCart(cart);

        cartItem(cartId, voyageIds[4], cabinIds[2][5], ticketTypeIds[1], passengerTypeIds[0], "875.00");
        cartItem(cartId, voyageIds[4], cabinIds[2][6], ticketTypeIds[2], passengerTypeIds[0], "1750.00");
    }

    private static void addStops(int voyageId, int[] routeStops, String startDate) throws Exception {
        java.time.LocalDate d = java.time.LocalDate.parse(startDate);
        for (int i = 0; i < routeStops.length; i++) {
            String day = d.plusDays(i).toString();
            voyageStop(voyageId, routeStops[i], day + " 08:00:00", day + " 17:00:00");
        }
    }

    private static void addCrew(int voyageId, int[] employeeIds, int[] empIndices) throws Exception {
        String[] tasks = {"Captain duties", "Deck officer duties", "Engineering duties", "Hospitality duties", "Cabin service duties", "Medical & safety duties"};
        for (int i = 0; i < empIndices.length; i++) {
            voyageCrew(voyageId, employeeIds[empIndices[i]], tasks[i % tasks.length]);
        }
    }

    private static void sellTicket(int voyageId, int passengerId, int cabinId, int ticketTypeId,
            Integer agencyId, String saleDate, String price, String status,
            int paymentMethodId, boolean delivered, boolean splitPayment) throws Exception {
        int seq = ticketSeq++;
        String pnr = String.format("PNR%06d", 100000 + seq * 37);
        String invNo = String.format("INV-2026-%05d", seq);

        int tId = ticket(voyageId, passengerId, cabinId, ticketTypeId, agencyId, pnr, saleDate, price, status);
        baggage(tId, "20.50", delivered);
        int invId = invoice(tId, invNo, price, saleDate);

        java.time.LocalDateTime payTime = parseTimestamp(saleDate).toLocalDateTime().plusDays(1);
        String pay1Date = payTime.toString().replace('T', ' ');
        if (splitPayment) {
            BigDecimal total = new BigDecimal(price);
            BigDecimal half1 = total.divide(BigDecimal.valueOf(2), 2, java.math.RoundingMode.HALF_UP);
            BigDecimal half2 = total.subtract(half1);
            java.time.LocalDateTime lastAllowed = java.time.LocalDateTime.of(2026, 11, 23, 23, 59, 0);
            long remaining = java.time.Duration.between(payTime, lastAllowed).getSeconds();
            long gapSeconds = Math.min(10L * 24 * 3600, Math.max(remaining / 2, 3600L));
            String pay2Date = payTime.plusSeconds(gapSeconds).toString().replace('T', ' ');
            payment(invId, paymentMethodId, pay1Date, half1.toPlainString(), String.format("TXN%05dA", seq));
            payment(invId, paymentMethodId, pay2Date, half2.toPlainString(), String.format("TXN%05dB", seq));
        } else {
            payment(invId, paymentMethodId, pay1Date, price, String.format("TXN%05d", seq));
        }
    }

    private static java.sql.Date parseDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        try {
            String cleanDate = dateString.trim();
            if (cleanDate.length() > 10) cleanDate = cleanDate.substring(0, 10);
            return java.sql.Date.valueOf(cleanDate);
        } catch (Exception e) {
            System.err.println("Tarih formati hatasi (Date): " + dateString);
            return null;
        }
    }

    private static java.sql.Timestamp parseTimestamp(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        try {
            String cleanDate = dateString.trim().replace("T", " ");
            if (cleanDate.length() == 10) {
                cleanDate += " 00:00:00";
            } else if (cleanDate.length() == 16) {
                cleanDate += ":00";
            }
            return java.sql.Timestamp.valueOf(cleanDate);
        } catch (Exception e) {
            System.err.println("Tarih formati hatasi (Timestamp): " + dateString);
            return null;
        }
    }

    static int cartItem(int cartId, int voyageId, int cabinId, int ticketTypeId, int passengerTypeId, String unitPrice) throws Exception {
        CartItem o = new CartItem();
        o.setCartId(cartId);
        o.setVoyageId(voyageId);
        o.setCabinId(cabinId);
        o.setTicketTypeId(ticketTypeId);
        o.setPassengerTypeId(passengerTypeId);
        o.setUnitPrice(new BigDecimal(unitPrice));
        CartItemCRUD.addCartItem(o);
        List<CartItem> list = CartItemCRUD.getAllCartItem();
        return list.get(list.size() - 1).getCartItemId();
    }

    static int region(String regionName) throws Exception {
        Region o = new Region();
        o.setRegionName(regionName);
        RegionCRUD.addRegion(o);
        List<Region> list = RegionCRUD.getAllRegion();
        return list.get(list.size() - 1).getRegionId();
    }

    static int country(int regionId, String countryName) throws Exception {
        Country o = new Country();
        o.setRegionId(regionId);
        o.setCountryName(countryName);
        CountryCRUD.addCountry(o);
        List<Country> list = CountryCRUD.getAllCountry();
        return list.get(list.size() - 1).getCountryId();
    }

    static int portType(String typeName) throws Exception {
        PortType o = new PortType();
        o.setTypeName(typeName);
        PortTypeCRUD.addPortType(o);
        List<PortType> list = PortTypeCRUD.getAllPortType();
        return list.get(list.size() - 1).getPortTypeId();
    }

    static int city(int countryId, String cityName) throws Exception {
        City o = new City();
        o.setCountryId(countryId);
        o.setCityName(cityName);
        CityCRUD.addCity(o);
        List<City> list = CityCRUD.getAllCity();
        return list.get(list.size() - 1).getCityId();
    }

    static int port(int countryId, int portTypeId, String portName, String city, int capacity) throws Exception {
        Port o = new Port();
        o.setCountryId(countryId);
        o.setPortTypeId(portTypeId);
        o.setPortName(portName);
        o.setCityId(city(countryId, city));
        o.setCapacity(capacity);
        PortCRUD.addPort(o);
        List<Port> list = PortCRUD.getAllPort();
        return list.get(list.size() - 1).getPortId();
    }

    static int shipModel(String modelName, int productionYear, int maxPassenger, int maxCrew) throws Exception {
        ShipModel o = new ShipModel();
        o.setModelName(modelName);
        o.setProductionYear(productionYear);
        o.setMaxPassenger(maxPassenger);
        o.setMaxCrew(maxCrew);
        ShipModelCRUD.addShipModel(o);
        List<ShipModel> list = ShipModelCRUD.getAllShipModel();
        return list.get(list.size() - 1).getShipModelId();
    }

    static int cabinType(String typeName, String basePrice) throws Exception {
        CabinType o = new CabinType();
        o.setTypeName(typeName);
        o.setBasePrice(new BigDecimal(basePrice));
        CabinTypeCRUD.addCabinType(o);
        List<CabinType> list = CabinTypeCRUD.getAllCabinType();
        return list.get(list.size() - 1).getCabinTypeId();
    }

    static int ship(int shipModelId, String shipName, String registryNumber, boolean isActive) throws Exception {
        Ship o = new Ship();
        o.setShipModelId(shipModelId);
        o.setShipName(shipName);
        o.setRegistryNumber(registryNumber);
        o.setIsActive(isActive);
        ShipCRUD.addShip(o);
        List<Ship> list = ShipCRUD.getAllShip();
        return list.get(list.size() - 1).getShipId();
    }

    static int shipMaintenance(int shipId, String maintenanceDate, String description, String cost) throws Exception {
        ShipMaintenance o = new ShipMaintenance();
        o.setShipId(shipId);
        o.setMaintenanceDate(parseDate(maintenanceDate).toLocalDate());
        o.setDescription(description);
        o.setCost(new BigDecimal(cost));
        ShipMaintenanceCRUD.addShipMaintenance(o);
        List<ShipMaintenance> list = ShipMaintenanceCRUD.getAllShipMaintenance();
        return list.get(list.size() - 1).getShipMaintenanceId();
    }

    static int cabin(int shipId, int cabinTypeId, String doorNumber, int floor, int bedCount) throws Exception {
        Cabin o = new Cabin();
        o.setShipId(shipId);
        o.setCabinTypeId(cabinTypeId);
        o.setDoorNumber(doorNumber);
        o.setFloor(floor);
        o.setBedCount(bedCount);
        CabinCRUD.addCabin(o);
        List<Cabin> list = CabinCRUD.getAllCabin();
        return list.get(list.size() - 1).getCabinId();
    }

    static int role(String roleName, String department) throws Exception {
        Role o = new Role();
        o.setRoleName(roleName);
        o.setDepartment(department);
        RoleCRUD.addRole(o);
        List<Role> list = RoleCRUD.getAllRole();
        return list.get(list.size() - 1).getRoleId();
    }

    static int person(int nationalityId, String nationalId, String passportNumber, String email, String password, String firstName, String lastName, String gender, String birthDate) throws Exception {
        Person p = new Person();
        p.setNationalityId(nationalityId);
        p.setNationalId(nationalId);
        p.setPassportNumber(passportNumber);
        p.setEmail(email);
        p.setPassword(password);
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setGender(gender);
        p.setBirthDate(parseDate(birthDate));
        return PersonCRUD.addPerson(p);
    }

    static final Set<String> FEMALE_NAMES = new HashSet<>(
            Arrays.asList("Ayse", "Fatma", "Zeynep", "Elif", "Selin", "Ozge", "Derya", "Gizem", "Merve", "Seda"));

    static int employee(int roleId, String nationalId, String firstName, String lastName, String hireDate, String salary) throws Exception {
        String gender = FEMALE_NAMES.contains(firstName) ? "Female" : "Male";
        String cleanHireDate = hireDate.trim();
        if (cleanHireDate.length() > 10) cleanHireDate = cleanHireDate.substring(0, 10);
        String birthDate = java.time.LocalDate.parse(cleanHireDate).minusYears(25 + (nationalId.hashCode() & 0x7fffffff) % 15).toString();

        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "_" + nationalId.substring(nationalId.length() - 4) + "@cruise.com";
        String password = "emp" + nationalId.substring(nationalId.length() - 4);

        int personId = person(defaultCountryId, nationalId, null, email, password, firstName, lastName, gender, birthDate);

        Employee o = new Employee();
        o.setPersonId(personId);
        o.setRoleId(roleId);
        o.setHireDate(parseDate(hireDate));
        o.setSalary(new BigDecimal(salary));
        EmployeeCRUD.addEmployee(o);
        return personId;
    }

    static int employeePhone(int personId, String phoneNumber, String lineType) throws Exception { return personPhone(personId, phoneNumber, lineType); }
    static int employeeAddress(int personId, int countryId, String fullAddress, String postalCode) throws Exception { return personAddress(personId, countryId, fullAddress, postalCode); }
    static int passengerPhone(int personId, String phoneNumber, String lineType) throws Exception { return personPhone(personId, phoneNumber, lineType); }
    static int passengerAddress(int personId, int countryId, String fullAddress, String postalCode) throws Exception { return personAddress(personId, countryId, fullAddress, postalCode); }

    static int personPhone(int personId, String phoneNumber, String lineType) throws Exception {
        PersonPhone o = new PersonPhone();
        o.setPersonId(personId);
        o.setPhoneNumber(phoneNumber);
        o.setLineType(lineType);
        PersonPhoneCRUD.addPersonPhone(o);
        List<PersonPhone> list = PersonPhoneCRUD.getAllPersonPhone();
        return list.get(list.size() - 1).getPersonPhoneId();
    }

    static int personAddress(int personId, int countryId, String fullAddress, String postalCode) throws Exception {
        PersonAddress o = new PersonAddress();
        o.setPersonId(personId);
        o.setCountryId(countryId);
        o.setFullAddress(fullAddress);
        o.setPostalCode(postalCode);
        PersonAddressCRUD.addPersonAddress(o);
        List<PersonAddress> list = PersonAddressCRUD.getAllPersonAddress();
        return list.get(list.size() - 1).getPersonAddressId();
    }

    static int passengerType(String typeName, String discountRate) throws Exception {
        PassengerType o = new PassengerType();
        o.setTypeName(typeName);
        o.setDiscountRate(new BigDecimal(discountRate));
        PassengerTypeCRUD.addPassengerType(o);
        List<PassengerType> list = PassengerTypeCRUD.getAllPassengerType();
        return list.get(list.size() - 1).getPassengerTypeId();
    }

    static int passenger(int passengerTypeId, int nationalityId, String nationalId, String passportNumber, String firstName, String lastName, String gender, String birthDate) throws Exception {
        String idPart = (nationalId != null) ? nationalId : passportNumber;
        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "_" + idPart + "@passenger.com";
        return passenger(passengerTypeId, nationalityId, nationalId, passportNumber, firstName, lastName, gender, birthDate, email, "pass12345");
    }

    static int passenger(int passengerTypeId, int nationalityId, String nationalId, String passportNumber, String firstName, String lastName, String gender, String birthDate, String email, String password) throws Exception {
        int personId = person(nationalityId, nationalId, passportNumber, email, password, firstName, lastName, gender, birthDate);

        Passenger o = new Passenger();
        o.setPersonId(personId);
        o.setPassengerTypeId(passengerTypeId);
        PassengerCRUD.addPassenger(o);
        return personId;
    }

    static int voyageType(String typeName) throws Exception {
        VoyageType o = new VoyageType();
        o.setTypeName(typeName);
        VoyageTypeCRUD.addVoyageType(o);
        List<VoyageType> list = VoyageTypeCRUD.getAllVoyageType();
        return list.get(list.size() - 1).getVoyageTypeId();
    }

    static int route(String routeName) throws Exception {
        Route o = new Route();
        o.setRouteName(routeName);
        RouteCRUD.addRoute(o);
        List<Route> list = RouteCRUD.getAllRoute();
        for (Route r : list) {
            if (routeName.equals(r.getRouteName())) {
                return r.getRouteId();
            }
        }
        throw new IllegalStateException("Route bulunamadi: " + routeName);
    }

    static int routeStop(int routeId, int portId, int stopOrder) throws Exception {
        RouteStop o = new RouteStop();
        o.setRouteId(routeId);
        o.setPortId(portId);
        o.setStopOrder(stopOrder);
        RouteStopCRUD.addRouteStop(o);
        List<RouteStop> list = RouteStopCRUD.getAllRouteStop();
        return list.get(list.size() - 1).getRouteStopId();
    }

    static int voyage(int voyageTypeId, int routeId, int shipId, String departureTime, String estimatedArrival, String status) throws Exception {
        Voyage o = new Voyage();
        o.setVoyageTypeId(voyageTypeId);
        o.setRouteId(routeId);
        o.setShipId(shipId);
        o.setDepartureTime(parseTimestamp(departureTime).toLocalDateTime());
        o.setEstimatedArrival(parseTimestamp(estimatedArrival).toLocalDateTime());
        o.setStatus(status);
        VoyageCRUD.addVoyage(o);
        List<Voyage> list = VoyageCRUD.getAllVoyage();
        return list.get(list.size() - 1).getVoyageId();
    }

    static int voyageStop(int voyageId, int routeStopId, String arrivalTime, String departureTime) throws Exception {
        VoyageStop o = new VoyageStop();
        o.setVoyageId(voyageId);
        o.setRouteStopId(routeStopId);
        o.setArrivalTime(parseTimestamp(arrivalTime).toLocalDateTime());
        o.setDepartureTime(parseTimestamp(departureTime).toLocalDateTime());
        VoyageStopCRUD.addVoyageStop(o);
        List<VoyageStop> list = VoyageStopCRUD.getAllVoyageStop();
        return list.get(list.size() - 1).getVoyageStopId();
    }

    static int voyageCrew(int voyageId, int employeeId, String taskDetails) throws Exception {
        VoyageCrew o = new VoyageCrew();
        o.setVoyageId(voyageId);
        o.setEmployeeId(employeeId);
        o.setTaskDetails(taskDetails);
        VoyageCrewCRUD.addVoyageCrew(o);
        List<VoyageCrew> list = VoyageCrewCRUD.getAllVoyageCrew();
        return list.get(list.size() - 1).getVoyageCrewId();
    }

    static int ticketType(String typeName, String priceMultiplier, int baggageAllowanceKg) throws Exception {
        TicketType o = new TicketType();
        o.setTypeName(typeName);
        o.setPriceMultiplier(new BigDecimal(priceMultiplier));
        o.setBaggageAllowanceKg(baggageAllowanceKg);
        TicketTypeCRUD.addTicketType(o);
        List<TicketType> list = TicketTypeCRUD.getAllTicketType();
        return list.get(list.size() - 1).getTicketTypeId();
    }

    static int voyageTicketQuota(int voyageId, int ticketTypeId, int maxQuantity) throws Exception {
        VoyageTicketQuota o = new VoyageTicketQuota();
        o.setVoyageId(voyageId);
        o.setTicketTypeId(ticketTypeId);
        o.setMaxQuantity(maxQuantity);
        VoyageTicketQuotaCRUD.addVoyageTicketQuota(o);
        List<VoyageTicketQuota> list = VoyageTicketQuotaCRUD.getAllVoyageTicketQuota();
        return list.get(list.size() - 1).getVoyageTicketQuotaId();
    }

    static int agency(String agencyName, String contactPerson, String commissionRate) throws Exception {
        Agency o = new Agency();
        o.setAgencyName(agencyName);
        o.setContactPerson(contactPerson);
        o.setCommissionRate(new BigDecimal(commissionRate));
        AgencyCRUD.addAgency(o);
        List<Agency> list = AgencyCRUD.getAllAgency();
        return list.get(list.size() - 1).getAgencyId();
    }

    static int ticket(int voyageId, int passengerId, int cabinId, int ticketTypeId, Integer agencyId, String pnrCode, String saleDate, String ticketPrice, String status) throws Exception {
        Ticket o = new Ticket();
        o.setVoyageId(voyageId);
        o.setPassengerId(passengerId);
        o.setCabinId(cabinId);
        o.setTicketTypeId(ticketTypeId);
        o.setAgencyId(agencyId);
        o.setPnrCode(pnrCode);
        if (saleDate != null && !saleDate.trim().isEmpty()) {
            o.setSaleDate(parseTimestamp(saleDate).toLocalDateTime());
        }
        o.setTicketPrice(new BigDecimal(ticketPrice));
        o.setStatus(status);
        return TicketCRUD.addTicket(o);
    }

    static int baggage(int ticketId, String weightKg, boolean isDelivered) throws Exception {
        Baggage o = new Baggage();
        o.setTicketId(ticketId);
        o.setWeightKg(new BigDecimal(weightKg));
        o.setIsDelivered(isDelivered);
        BaggageCRUD.addBaggage(o);
        List<Baggage> list = BaggageCRUD.getAllBaggage();
        return list.get(list.size() - 1).getBaggageId();
    }

    static int paymentMethod(String methodName) throws Exception {
        PaymentMethod o = new PaymentMethod();
        o.setMethodName(methodName);
        PaymentMethodCRUD.addPaymentMethod(o);
        List<PaymentMethod> list = PaymentMethodCRUD.getAllPaymentMethod();
        return list.get(list.size() - 1).getPaymentMethodId();
    }

    static int invoice(int ticketId, String invoiceNumber, String totalAmount, String issueDate) throws Exception {
        Invoice o = new Invoice();
        o.setTicketId(ticketId);
        o.setInvoiceNumber(invoiceNumber);
        o.setTotalAmount(new BigDecimal(totalAmount));
        o.setIssueDate(parseTimestamp(issueDate).toLocalDateTime());
        return InvoiceCRUD.addInvoice(o);
    }

    static int payment(int invoiceId, int paymentMethodId, String paymentDate, String amount, String transactionReference) throws Exception {
        Payment o = new Payment();
        o.setInvoiceId(invoiceId);
        o.setPaymentMethodId(paymentMethodId);
        o.setPaymentDate(parseTimestamp(paymentDate).toLocalDateTime());
        o.setAmount(new BigDecimal(amount));
        o.setTransactionReference(transactionReference);
        PaymentCRUD.addPayment(o);
        List<Payment> list = PaymentCRUD.getAllPayment();
        return list.get(list.size() - 1).getPaymentId();
    }
}