package database;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;

// Modeller (Entity Sınıfları)
import classes.*;

// İş Mantığı (Functions Sınıfları) - CRUD YERİNE ARTIK BUNLAR KULLANILIYOR
import functions.*;

public class DataSeeder {

    // Calisanlarin uyruğu icin kullanilir (seed() icinde Turkey id'sine esitlenir)
    static int defaultCountryId;

    // Functions Sınıflarının Örneklenmesi (Sisteme akıl katan sınıfların)
    static RegionFunctions regionF = new RegionFunctions();
    static CountryFunctions countryF = new CountryFunctions();
    static PortTypeFunctions portTypeF = new PortTypeFunctions();
    static PortFunctions portF = new PortFunctions();
    static ShipModelFunctions shipModelF = new ShipModelFunctions();
    static CabinTypeFunctions cabinTypeF = new CabinTypeFunctions();
    static ShipFunctions shipF = new ShipFunctions();
    static ShipMaintenanceFunctions shipMaintenanceF = new ShipMaintenanceFunctions();
    static CabinFunctions cabinF = new CabinFunctions();
    static RoleFunctions roleF = new RoleFunctions();
    static PersonFunctions personF = new PersonFunctions();
    static EmployeeFunctions employeeF = new EmployeeFunctions();
    static PersonPhoneFunctions personPhoneF = new PersonPhoneFunctions();
    static PersonAddressFunctions personAddressF = new PersonAddressFunctions();
    static PassengerTypeFunctions passengerTypeF = new PassengerTypeFunctions();
    static PassengerFunctions passengerF = new PassengerFunctions();
    static VoyageTypeFunctions voyageTypeF = new VoyageTypeFunctions();
    static RouteFunctions routeF = new RouteFunctions();
    static RouteStopFunctions routeStopF = new RouteStopFunctions();
    static VoyageFunctions voyageF = new VoyageFunctions();
    static VoyageStopFunctions voyageStopF = new VoyageStopFunctions();
    static VoyageCrewFunctions voyageCrewF = new VoyageCrewFunctions();
    static TicketTypeFunctions ticketTypeF = new TicketTypeFunctions();
    static AgencyFunctions agencyF = new AgencyFunctions();
    static TicketFunctions ticketF = new TicketFunctions();
    static BaggageFunctions baggageF = new BaggageFunctions();
    static PaymentMethodFunctions paymentMethodF = new PaymentMethodFunctions();
    static InvoiceFunctions invoiceF = new InvoiceFunctions();
    static PaymentFunctions paymentF = new PaymentFunctions();
    static AdminFunctions adminF = new AdminFunctions();
    static CartFunctions cartF = new CartFunctions();
    static CartItemFunctions cartItemF = new CartItemFunctions();
    
    // VoyageTicketQuota fonksiyon sinifi
    static VoyageTicketQuotaFunctions voyageTicketQuotaF = new VoyageTicketQuotaFunctions();

    public static void main(String[] args) {
        try {
            seed();
            System.out.println("ORNEK VERILER FUNCTIONS KATMANI UZERINDEN BASARIYLA EKLENDI.");
        } catch (Exception e) {
            System.err.println("HATA: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static void seed() throws Exception {
        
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
        defaultCountryId = countryIds[0]; // Turkey
        
        int[] portTypeIds = new int[3];
        portTypeIds[0] = portType("Cruise Terminal");
        portTypeIds[1] = portType("Commercial Port");
        portTypeIds[2] = portType("Marina");
        
        int[] portIds = new int[13];
        portIds[0] = port(countryIds[0], portTypeIds[0], "Istanbul Galataport", 12000);
        portIds[1] = port(countryIds[0], portTypeIds[0], "Izmir Port", 8000);
        portIds[2] = port(countryIds[0], portTypeIds[0], "Kusadasi Port", 6000);
        portIds[3] = port(countryIds[0], portTypeIds[2], "Bodrum Marina", 1500);
        portIds[4] = port(countryIds[1], portTypeIds[0], "Piraeus Port", 15000);
        portIds[5] = port(countryIds[1], portTypeIds[1], "Santorini Athinios Port", 4000);
        portIds[6] = port(countryIds[2], portTypeIds[0], "Civitavecchia Port", 14000);
        portIds[7] = port(countryIds[2], portTypeIds[0], "Venice Maritime Terminal", 10000);
        portIds[8] = port(countryIds[3], portTypeIds[0], "Barcelona Cruise Port", 18000);
        portIds[9] = port(countryIds[4], portTypeIds[1], "Marseille Provence Port", 9000);
        portIds[10] = port(countryIds[5], portTypeIds[0], "Dubrovnik Gruz Port", 5000);
        portIds[11] = port(countryIds[8], portTypeIds[1], "Alexandria Port", 7000);
        portIds[12] = port(countryIds[9], portTypeIds[0], "PortMiami", 25000);
        
        int[] shipModelIds = new int[3];
        shipModelIds[0] = shipModel("Aurora Class", 2015, 3000, 1200);
        shipModelIds[1] = shipModel("Poseidon Class", 2019, 4200, 1600);
        shipModelIds[2] = shipModel("Neptune Class", 2022, 5400, 2000);
        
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
        
        int[][] cabinIds = new int[4][12];
        cabinIds[0][0] = cabin(shipIds[0], cabinTypeIds[0], "3101", 3, 2);
        cabinIds[0][1] = cabin(shipIds[0], cabinTypeIds[0], "3102", 3, 2);
        // ... (Kabinlerin geri kalanı ayni sekilde devam ediyor, kisaltilmadi tam kod)
        cabinIds[0][2] = cabin(shipIds[0], cabinTypeIds[0], "3103", 3, 2);
        cabinIds[0][3] = cabin(shipIds[0], cabinTypeIds[1], "4101", 4, 2);
        cabinIds[0][4] = cabin(shipIds[0], cabinTypeIds[1], "4102", 4, 2);
        cabinIds[0][5] = cabin(shipIds[0], cabinTypeIds[1], "4103", 4, 2);
        cabinIds[0][6] = cabin(shipIds[0], cabinTypeIds[2], "5101", 5, 3);
        cabinIds[0][7] = cabin(shipIds[0], cabinTypeIds[2], "5102", 5, 3);
        cabinIds[0][8] = cabin(shipIds[0], cabinTypeIds[2], "5103", 5, 3);
        cabinIds[0][9] = cabin(shipIds[0], cabinTypeIds[2], "6101", 6, 3);
        cabinIds[0][10] = cabin(shipIds[0], cabinTypeIds[3], "6102", 6, 4);
        cabinIds[0][11] = cabin(shipIds[0], cabinTypeIds[3], "6103", 6, 4);
        
        cabinIds[1][0] = cabin(shipIds[1], cabinTypeIds[0], "3201", 3, 2);
        cabinIds[1][1] = cabin(shipIds[1], cabinTypeIds[0], "3202", 3, 2);
        cabinIds[1][2] = cabin(shipIds[1], cabinTypeIds[0], "3203", 3, 2);
        cabinIds[1][3] = cabin(shipIds[1], cabinTypeIds[1], "4201", 4, 2);
        cabinIds[1][4] = cabin(shipIds[1], cabinTypeIds[1], "4202", 4, 2);
        cabinIds[1][5] = cabin(shipIds[1], cabinTypeIds[1], "4203", 4, 2);
        cabinIds[1][6] = cabin(shipIds[1], cabinTypeIds[2], "5201", 5, 3);
        cabinIds[1][7] = cabin(shipIds[1], cabinTypeIds[2], "5202", 5, 3);
        cabinIds[1][8] = cabin(shipIds[1], cabinTypeIds[2], "5203", 5, 3);
        cabinIds[1][9] = cabin(shipIds[1], cabinTypeIds[2], "6201", 6, 3);
        cabinIds[1][10] = cabin(shipIds[1], cabinTypeIds[3], "6202", 6, 4);
        cabinIds[1][11] = cabin(shipIds[1], cabinTypeIds[3], "6203", 6, 4);
        
        cabinIds[2][0] = cabin(shipIds[2], cabinTypeIds[0], "3301", 3, 2);
        cabinIds[2][1] = cabin(shipIds[2], cabinTypeIds[0], "3302", 3, 2);
        cabinIds[2][2] = cabin(shipIds[2], cabinTypeIds[0], "3303", 3, 2);
        cabinIds[2][3] = cabin(shipIds[2], cabinTypeIds[1], "4301", 4, 2);
        cabinIds[2][4] = cabin(shipIds[2], cabinTypeIds[1], "4302", 4, 2);
        cabinIds[2][5] = cabin(shipIds[2], cabinTypeIds[1], "4303", 4, 2);
        cabinIds[2][6] = cabin(shipIds[2], cabinTypeIds[2], "5301", 5, 3);
        cabinIds[2][7] = cabin(shipIds[2], cabinTypeIds[2], "5302", 5, 3);
        cabinIds[2][8] = cabin(shipIds[2], cabinTypeIds[2], "5303", 5, 3);
        cabinIds[2][9] = cabin(shipIds[2], cabinTypeIds[2], "6301", 6, 3);
        cabinIds[2][10] = cabin(shipIds[2], cabinTypeIds[3], "6302", 6, 4);
        cabinIds[2][11] = cabin(shipIds[2], cabinTypeIds[3], "6303", 6, 4);
        
        cabinIds[3][0] = cabin(shipIds[3], cabinTypeIds[0], "3401", 3, 2);
        cabinIds[3][1] = cabin(shipIds[3], cabinTypeIds[0], "3402", 3, 2);
        cabinIds[3][2] = cabin(shipIds[3], cabinTypeIds[0], "3403", 3, 2);
        cabinIds[3][3] = cabin(shipIds[3], cabinTypeIds[1], "4401", 4, 2);
        cabinIds[3][4] = cabin(shipIds[3], cabinTypeIds[1], "4402", 4, 2);
        cabinIds[3][5] = cabin(shipIds[3], cabinTypeIds[1], "4403", 4, 2);
        cabinIds[3][6] = cabin(shipIds[3], cabinTypeIds[2], "5401", 5, 3);
        cabinIds[3][7] = cabin(shipIds[3], cabinTypeIds[2], "5402", 5, 3);
        cabinIds[3][8] = cabin(shipIds[3], cabinTypeIds[2], "5403", 5, 3);
        cabinIds[3][9] = cabin(shipIds[3], cabinTypeIds[2], "6401", 6, 3);
        cabinIds[3][10] = cabin(shipIds[3], cabinTypeIds[3], "6402", 6, 4);
        cabinIds[3][11] = cabin(shipIds[3], cabinTypeIds[3], "6403", 6, 4);
        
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
        
        employeePhone(employeeIds[0], "+905321000000", "Mobile");
        employeeAddress(employeeIds[0], countryIds[0], "10 Sahil Caddesi, Istanbul", "34000");
        employeePhone(employeeIds[1], "+905321000013", "Mobile");
        employeeAddress(employeeIds[1], countryIds[0], "11 Sahil Caddesi, Istanbul", "34001");
        employeePhone(employeeIds[2], "+905321000026", "Mobile");
        employeeAddress(employeeIds[2], countryIds[0], "12 Sahil Caddesi, Istanbul", "34002");
        employeePhone(employeeIds[3], "+905321000039", "Mobile");
        employeeAddress(employeeIds[3], countryIds[0], "13 Sahil Caddesi, Istanbul", "34003");
        employeePhone(employeeIds[4], "+905321000052", "Mobile");
        employeeAddress(employeeIds[4], countryIds[0], "14 Sahil Caddesi, Istanbul", "34004");
        employeePhone(employeeIds[5], "+905321000065", "Mobile");
        employeeAddress(employeeIds[5], countryIds[0], "15 Sahil Caddesi, Istanbul", "34005");
        employeePhone(employeeIds[6], "+905321000078", "Mobile");
        employeeAddress(employeeIds[6], countryIds[0], "16 Sahil Caddesi, Istanbul", "34006");
        employeePhone(employeeIds[7], "+905321000091", "Mobile");
        employeeAddress(employeeIds[7], countryIds[0], "17 Sahil Caddesi, Istanbul", "34007");
        employeePhone(employeeIds[8], "+905321000104", "Mobile");
        employeeAddress(employeeIds[8], countryIds[0], "18 Sahil Caddesi, Istanbul", "34008");
        employeePhone(employeeIds[9], "+905321000117", "Mobile");
        employeeAddress(employeeIds[9], countryIds[0], "19 Sahil Caddesi, Istanbul", "34009");
        employeePhone(employeeIds[10], "+905321000130", "Mobile");
        employeeAddress(employeeIds[10], countryIds[0], "20 Sahil Caddesi, Istanbul", "34010");
        employeePhone(employeeIds[11], "+905321000143", "Mobile");
        employeeAddress(employeeIds[11], countryIds[0], "21 Sahil Caddesi, Istanbul", "34011");
        employeePhone(employeeIds[12], "+905321000156", "Mobile");
        employeeAddress(employeeIds[12], countryIds[0], "22 Sahil Caddesi, Istanbul", "34012");
        employeePhone(employeeIds[13], "+905321000169", "Mobile");
        employeeAddress(employeeIds[13], countryIds[0], "23 Sahil Caddesi, Istanbul", "34013");
        employeePhone(employeeIds[14], "+905321000182", "Mobile");
        employeeAddress(employeeIds[14], countryIds[0], "24 Sahil Caddesi, Istanbul", "34014");
        employeePhone(employeeIds[15], "+905321000195", "Mobile");
        employeeAddress(employeeIds[15], countryIds[0], "25 Sahil Caddesi, Istanbul", "34015");
        employeePhone(employeeIds[16], "+905321000208", "Mobile");
        employeeAddress(employeeIds[16], countryIds[0], "26 Sahil Caddesi, Istanbul", "34016");
        employeePhone(employeeIds[17], "+905321000221", "Mobile");
        employeeAddress(employeeIds[17], countryIds[0], "27 Sahil Caddesi, Istanbul", "34017");
        employeePhone(employeeIds[18], "+905321000234", "Mobile");
        employeeAddress(employeeIds[18], countryIds[0], "28 Sahil Caddesi, Istanbul", "34018");
        employeePhone(employeeIds[19], "+905321000247", "Mobile");
        employeeAddress(employeeIds[19], countryIds[0], "29 Sahil Caddesi, Istanbul", "34019");
        employeePhone(employeeIds[20], "+905321000260", "Mobile");
        employeeAddress(employeeIds[20], countryIds[0], "30 Sahil Caddesi, Istanbul", "34020");
        employeePhone(employeeIds[21], "+905321000273", "Mobile");
        employeeAddress(employeeIds[21], countryIds[0], "31 Sahil Caddesi, Istanbul", "34021");
        employeePhone(employeeIds[22], "+905321000286", "Mobile");
        employeeAddress(employeeIds[22], countryIds[0], "32 Sahil Caddesi, Istanbul", "34022");
        employeePhone(employeeIds[23], "+905321000299", "Mobile");
        employeeAddress(employeeIds[23], countryIds[0], "33 Sahil Caddesi, Istanbul", "34023");
        
        int[] passengerTypeIds = new int[4];
        passengerTypeIds[0] = passengerType("Adult", "0.00");
        passengerTypeIds[1] = passengerType("Child", "50.00");
        passengerTypeIds[2] = passengerType("Senior", "15.00");
        passengerTypeIds[3] = passengerType("Student", "10.00");
        
        int[] passengerIds = new int[40];
        passengerIds[0] = passenger(passengerTypeIds[0], countryIds[3], null, "P1000000", "John", "Smith", "M", "1974-02-27");
        passengerIds[1] = passenger(passengerTypeIds[0], countryIds[6], null, "P1000037", "Maria", "Garcia", "F", "1971-09-07");
        passengerIds[2] = passenger(passengerTypeIds[0], countryIds[0], "20000209458", "P1000074", "Mustafa", "Koc", "M", "1970-04-03");
        passengerIds[3] = passenger(passengerTypeIds[0], countryIds[6], null, "P1000111", "Sofia", "Wilson", "F", "1992-02-08");
        passengerIds[4] = passenger(passengerTypeIds[1], countryIds[9], null, "P1000148", "Luca", "Weber", "M", "2018-01-18");
        passengerIds[5] = passenger(passengerTypeIds[2], countryIds[8], null, "P1000185", "Emma", "Sato", "F", "1951-09-04");
        passengerIds[6] = passenger(passengerTypeIds[3], countryIds[7], null, "P1000222", "Pierre", "Rossi", "M", "2003-02-19");
        passengerIds[7] = passenger(passengerTypeIds[0], countryIds[7], null, "P1000259", "Anna", "Schmidt", "F", "1977-12-03");
        passengerIds[8] = passenger(passengerTypeIds[2], countryIds[7], null, "P1000296", "Carlos", "Brown", "M", "1952-07-25");
        passengerIds[9] = passenger(passengerTypeIds[0], countryIds[3], null, "P1000333", "Yuki", "Lopez", "F", "1994-04-26");
        passengerIds[10] = passenger(passengerTypeIds[0], countryIds[0], "20001047290", "P1000370", "Can", "Bulut", "M", "1980-09-16");
        passengerIds[11] = passenger(passengerTypeIds[0], countryIds[3], null, "P1000407", "Olga", "Muller", "F", "1993-02-17");
        passengerIds[12] = passenger(passengerTypeIds[0], countryIds[4], null, "P1000444", "James", "Dubois", "M", "1975-07-02");
        passengerIds[13] = passenger(passengerTypeIds[0], countryIds[9], null, "P1000481", "Laura", "Tanaka", "F", "1969-06-23");
        passengerIds[14] = passenger(passengerTypeIds[1], countryIds[3], null, "P1000518", "Marco", "Ferrari", "M", "2019-05-16");
        passengerIds[15] = passenger(passengerTypeIds[2], countryIds[10], null, "P1000555", "Julia", "Martin", "F", "1956-11-19");
        passengerIds[16] = passenger(passengerTypeIds[3], countryIds[9], null, "P1000592", "John", "Smith", "M", "2005-11-12");
        passengerIds[17] = passenger(passengerTypeIds[0], countryIds[0], "20001780393", "P1000629", "Derya", "Yavuz", "F", "1994-02-16");
        passengerIds[18] = passenger(passengerTypeIds[2], countryIds[0], "20001885122", "P1000666", "Baris", "Aydin", "M", "1947-07-13");
        passengerIds[19] = passenger(passengerTypeIds[0], countryIds[8], null, "P1000703", "Sofia", "Wilson", "F", "1996-07-18");
        passengerIds[20] = passenger(passengerTypeIds[0], countryIds[2], null, "P1000740", "Luca", "Weber", "M", "1973-05-23");
        passengerIds[21] = passenger(passengerTypeIds[0], countryIds[4], null, "P1000777", "Emma", "Sato", "F", "1987-02-06");
        passengerIds[22] = passenger(passengerTypeIds[0], countryIds[0], "20002304038", "P1000814", "Onur", "Kilic", "M", "1979-10-06");
        passengerIds[23] = passenger(passengerTypeIds[0], countryIds[2], null, "P1000851", "Anna", "Schmidt", "F", "1983-09-12");
        passengerIds[24] = passenger(passengerTypeIds[1], countryIds[7], null, "P1000888", "Carlos", "Brown", "M", "2014-10-21");
        passengerIds[25] = passenger(passengerTypeIds[2], countryIds[9], null, "P1000925", "Yuki", "Lopez", "F", "1958-07-13");
        passengerIds[26] = passenger(passengerTypeIds[3], countryIds[4], null, "P1000962", "Ahmed", "Costa", "M", "2005-01-07");
        passengerIds[27] = passenger(passengerTypeIds[0], countryIds[0], "20002827683", "P1000999", "Ayse", "Gunes", "F", "1978-06-20");
        passengerIds[28] = passenger(passengerTypeIds[2], countryIds[0], "20002932412", "P1001036", "Fatma", "Sahin", "F", "1954-09-04");
        passengerIds[29] = passenger(passengerTypeIds[0], countryIds[3], null, "P1001073", "Laura", "Tanaka", "F", "1966-10-13");
        passengerIds[30] = passenger(passengerTypeIds[0], countryIds[0], "20003141870", "P1001110", "Emre", "Tas", "M", "1981-08-04");
        passengerIds[31] = passenger(passengerTypeIds[0], countryIds[0], "20003246599", "P1001147", "Burak", "Kaya", "M", "1996-05-03");
        passengerIds[32] = passenger(passengerTypeIds[0], countryIds[0], "20003351328", "P1001184", "Elif", "Arslan", "F", "1971-08-27");
        passengerIds[33] = passenger(passengerTypeIds[0], countryIds[10], null, "P1001221", "Maria", "Garcia", "F", "1975-09-12");
        passengerIds[34] = passenger(passengerTypeIds[1], countryIds[0], "20003560786", "P1001258", "Can", "Bulut", "M", "2012-05-21");
        passengerIds[35] = passenger(passengerTypeIds[2], countryIds[8], null, "P1001295", "Sofia", "Wilson", "F", "1953-03-12");
        passengerIds[36] = passenger(passengerTypeIds[3], countryIds[11], null, "P1001332", "Luca", "Weber", "M", "2006-06-21");
        passengerIds[37] = passenger(passengerTypeIds[0], countryIds[1], null, "P1001369", "Emma", "Sato", "F", "1977-12-26");
        passengerIds[38] = passenger(passengerTypeIds[2], countryIds[1], null, "P1001406", "Pierre", "Rossi", "M", "1952-12-01");
        passengerIds[39] = passenger(passengerTypeIds[0], countryIds[0], "20004084431", "P1001443", "Hakan", "Dogan", "M", "1982-12-20");
        
        passengerPhone(passengerIds[0], "+905412000000", "Mobile");
        passengerAddress(passengerIds[0], countryIds[3], "5 Main Street, Spain", "10000");
        passengerPhone(passengerIds[1], "+905412000017", "Mobile");
        passengerAddress(passengerIds[1], countryIds[6], "6 Main Street, Germany", "10011");
        passengerPhone(passengerIds[2], "+905412000034", "Mobile");
        passengerAddress(passengerIds[2], countryIds[0], "7 Main Street, Turkey", "10022");
        passengerPhone(passengerIds[3], "+905412000051", "Mobile");
        passengerAddress(passengerIds[3], countryIds[6], "8 Main Street, Germany", "10033");
        passengerPhone(passengerIds[4], "+905412000068", "Mobile");
        passengerAddress(passengerIds[4], countryIds[9], "9 Main Street, United States", "10044");
        passengerPhone(passengerIds[5], "+905412000085", "Mobile");
        passengerAddress(passengerIds[5], countryIds[8], "10 Main Street, Egypt", "10055");
        passengerPhone(passengerIds[6], "+905412000102", "Mobile");
        passengerAddress(passengerIds[6], countryIds[7], "11 Main Street, United Kingdom", "10066");
        passengerPhone(passengerIds[7], "+905412000119", "Mobile");
        passengerAddress(passengerIds[7], countryIds[7], "12 Main Street, United Kingdom", "10077");
        passengerPhone(passengerIds[8], "+905412000136", "Mobile");
        passengerAddress(passengerIds[8], countryIds[7], "13 Main Street, United Kingdom", "10088");
        passengerPhone(passengerIds[9], "+905412000153", "Mobile");
        passengerAddress(passengerIds[9], countryIds[3], "14 Main Street, Spain", "10099");
        passengerPhone(passengerIds[10], "+905412000170", "Mobile");
        passengerAddress(passengerIds[10], countryIds[0], "15 Main Street, Turkey", "10110");
        passengerPhone(passengerIds[11], "+905412000187", "Mobile");
        passengerAddress(passengerIds[11], countryIds[3], "16 Main Street, Spain", "10121");
        passengerPhone(passengerIds[12], "+905412000204", "Mobile");
        passengerAddress(passengerIds[12], countryIds[4], "17 Main Street, France", "10132");
        passengerPhone(passengerIds[13], "+905412000221", "Mobile");
        passengerAddress(passengerIds[13], countryIds[9], "18 Main Street, United States", "10143");
        passengerPhone(passengerIds[14], "+905412000238", "Mobile");
        passengerAddress(passengerIds[14], countryIds[3], "19 Main Street, Spain", "10154");
        passengerPhone(passengerIds[15], "+905412000255", "Mobile");
        passengerAddress(passengerIds[15], countryIds[10], "20 Main Street, Brazil", "10165");
        passengerPhone(passengerIds[16], "+905412000272", "Mobile");
        passengerAddress(passengerIds[16], countryIds[9], "21 Main Street, United States", "10176");
        passengerPhone(passengerIds[17], "+905412000289", "Mobile");
        passengerAddress(passengerIds[17], countryIds[0], "22 Main Street, Turkey", "10187");
        passengerPhone(passengerIds[18], "+905412000306", "Mobile");
        passengerAddress(passengerIds[18], countryIds[0], "23 Main Street, Turkey", "10198");
        passengerPhone(passengerIds[19], "+905412000323", "Mobile");
        passengerAddress(passengerIds[19], countryIds[8], "24 Main Street, Egypt", "10209");
        passengerPhone(passengerIds[20], "+905412000340", "Mobile");
        passengerAddress(passengerIds[20], countryIds[2], "25 Main Street, Italy", "10220");
        passengerPhone(passengerIds[21], "+905412000357", "Mobile");
        passengerAddress(passengerIds[21], countryIds[4], "26 Main Street, France", "10231");
        passengerPhone(passengerIds[22], "+905412000374", "Mobile");
        passengerAddress(passengerIds[22], countryIds[0], "27 Main Street, Turkey", "10242");
        passengerPhone(passengerIds[23], "+905412000391", "Mobile");
        passengerAddress(passengerIds[23], countryIds[2], "28 Main Street, Italy", "10253");
        passengerPhone(passengerIds[24], "+905412000408", "Mobile");
        passengerAddress(passengerIds[24], countryIds[7], "29 Main Street, United Kingdom", "10264");
        passengerPhone(passengerIds[25], "+905412000425", "Mobile");
        passengerAddress(passengerIds[25], countryIds[9], "30 Main Street, United States", "10275");
        passengerPhone(passengerIds[26], "+905412000442", "Mobile");
        passengerAddress(passengerIds[26], countryIds[4], "31 Main Street, France", "10286");
        passengerPhone(passengerIds[27], "+905412000459", "Mobile");
        passengerAddress(passengerIds[27], countryIds[0], "32 Main Street, Turkey", "10297");
        passengerPhone(passengerIds[28], "+905412000476", "Mobile");
        passengerAddress(passengerIds[28], countryIds[0], "33 Main Street, Turkey", "10308");
        passengerPhone(passengerIds[29], "+905412000493", "Mobile");
        passengerAddress(passengerIds[29], countryIds[3], "34 Main Street, Spain", "10319");
        passengerPhone(passengerIds[30], "+905412000510", "Mobile");
        passengerAddress(passengerIds[30], countryIds[0], "35 Main Street, Turkey", "10330");
        passengerPhone(passengerIds[31], "+905412000527", "Mobile");
        passengerAddress(passengerIds[31], countryIds[0], "36 Main Street, Turkey", "10341");
        passengerPhone(passengerIds[32], "+905412000544", "Mobile");
        passengerAddress(passengerIds[32], countryIds[0], "37 Main Street, Turkey", "10352");
        passengerPhone(passengerIds[33], "+905412000561", "Mobile");
        passengerAddress(passengerIds[33], countryIds[10], "38 Main Street, Brazil", "10363");
        passengerPhone(passengerIds[34], "+905412000578", "Mobile");
        passengerAddress(passengerIds[34], countryIds[0], "39 Main Street, Turkey", "10374");
        passengerPhone(passengerIds[35], "+905412000595", "Mobile");
        passengerAddress(passengerIds[35], countryIds[8], "40 Main Street, Egypt", "10385");
        passengerPhone(passengerIds[36], "+905412000612", "Mobile");
        passengerAddress(passengerIds[36], countryIds[11], "41 Main Street, Japan", "10396");
        passengerPhone(passengerIds[37], "+905412000629", "Mobile");
        passengerAddress(passengerIds[37], countryIds[1], "42 Main Street, Greece", "10407");
        passengerPhone(passengerIds[38], "+905412000646", "Mobile");
        passengerAddress(passengerIds[38], countryIds[1], "43 Main Street, Greece", "10418");
        passengerPhone(passengerIds[39], "+905412000663", "Mobile");
        passengerAddress(passengerIds[39], countryIds[0], "44 Main Street, Turkey", "10429");
        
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
        
        int[] voyageIds = new int[6];
        voyageIds[0] = voyage(voyageTypeIds[0], routeIds[0], shipIds[0], "2026-09-05 17:00:00", "2026-09-10 08:00:00", "Completed");
        voyageStop(voyageIds[0], routeStopIds[0][0], "2026-09-05 08:00:00", "2026-09-05 17:00:00");
        voyageStop(voyageIds[0], routeStopIds[0][1], "2026-09-06 08:00:00", "2026-09-06 17:00:00");
        voyageStop(voyageIds[0], routeStopIds[0][2], "2026-09-07 08:00:00", "2026-09-07 17:00:00");
        voyageStop(voyageIds[0], routeStopIds[0][3], "2026-09-08 08:00:00", "2026-09-08 17:00:00");
        voyageStop(voyageIds[0], routeStopIds[0][4], "2026-09-09 08:00:00", "2026-09-09 17:00:00");
        voyageCrew(voyageIds[0], employeeIds[11], "Waiter duties");
        voyageCrew(voyageIds[0], employeeIds[14], "Cabin Steward duties");
        voyageCrew(voyageIds[0], employeeIds[23], "Cabin Steward duties");
        voyageCrew(voyageIds[0], employeeIds[21], "Doctor duties");
        voyageCrew(voyageIds[0], employeeIds[2], "First Officer duties");
        voyageCrew(voyageIds[0], employeeIds[7], "Chef duties");
        
        voyageIds[1] = voyage(voyageTypeIds[1], routeIds[1], shipIds[1], "2026-10-10 17:00:00", "2026-10-14 08:00:00", "Completed");
        voyageStop(voyageIds[1], routeStopIds[1][0], "2026-10-10 08:00:00", "2026-10-10 17:00:00");
        voyageStop(voyageIds[1], routeStopIds[1][1], "2026-10-11 08:00:00", "2026-10-11 17:00:00");
        voyageStop(voyageIds[1], routeStopIds[1][2], "2026-10-12 08:00:00", "2026-10-12 17:00:00");
        voyageStop(voyageIds[1], routeStopIds[1][3], "2026-10-13 08:00:00", "2026-10-13 17:00:00");
        voyageCrew(voyageIds[1], employeeIds[3], "First Officer duties");
        voyageCrew(voyageIds[1], employeeIds[7], "Chef duties");
        voyageCrew(voyageIds[1], employeeIds[15], "Cabin Steward duties");
        voyageCrew(voyageIds[1], employeeIds[6], "Chef duties");
        voyageCrew(voyageIds[1], employeeIds[10], "Waiter duties");
        voyageCrew(voyageIds[1], employeeIds[20], "Doctor duties");
        
        voyageIds[2] = voyage(voyageTypeIds[2], routeIds[2], shipIds[2], "2026-12-05 17:00:00", "2026-12-09 08:00:00", "Scheduled");
        voyageStop(voyageIds[2], routeStopIds[2][0], "2026-12-05 08:00:00", "2026-12-05 17:00:00");
        voyageStop(voyageIds[2], routeStopIds[2][1], "2026-12-06 08:00:00", "2026-12-06 17:00:00");
        voyageStop(voyageIds[2], routeStopIds[2][2], "2026-12-07 08:00:00", "2026-12-07 17:00:00");
        voyageStop(voyageIds[2], routeStopIds[2][3], "2026-12-08 08:00:00", "2026-12-08 17:00:00");
        voyageCrew(voyageIds[2], employeeIds[15], "Cabin Steward duties");
        voyageCrew(voyageIds[2], employeeIds[19], "Entertainer duties");
        voyageCrew(voyageIds[2], employeeIds[22], "Waiter duties");
        voyageCrew(voyageIds[2], employeeIds[0], "Captain duties");
        voyageCrew(voyageIds[2], employeeIds[23], "Cabin Steward duties");
        voyageCrew(voyageIds[2], employeeIds[11], "Waiter duties");
        
        voyageIds[3] = voyage(voyageTypeIds[0], routeIds[0], shipIds[0], "2027-01-10 17:00:00", "2027-01-15 08:00:00", "Scheduled");
        voyageStop(voyageIds[3], routeStopIds[0][0], "2027-01-10 08:00:00", "2027-01-10 17:00:00");
        voyageStop(voyageIds[3], routeStopIds[0][1], "2027-01-11 08:00:00", "2027-01-11 17:00:00");
        voyageStop(voyageIds[3], routeStopIds[0][2], "2027-01-12 08:00:00", "2027-01-12 17:00:00");
        voyageStop(voyageIds[3], routeStopIds[0][3], "2027-01-13 08:00:00", "2027-01-13 17:00:00");
        voyageStop(voyageIds[3], routeStopIds[0][4], "2027-01-14 08:00:00", "2027-01-14 17:00:00");
        voyageCrew(voyageIds[3], employeeIds[20], "Doctor duties");
        voyageCrew(voyageIds[3], employeeIds[2], "First Officer duties");
        voyageCrew(voyageIds[3], employeeIds[21], "Doctor duties");
        voyageCrew(voyageIds[3], employeeIds[3], "First Officer duties");
        voyageCrew(voyageIds[3], employeeIds[12], "Waiter duties");
        voyageCrew(voyageIds[3], employeeIds[6], "Chef duties");
        
        voyageIds[4] = voyage(voyageTypeIds[1], routeIds[1], shipIds[3], "2027-02-14 17:00:00", "2027-02-18 08:00:00", "Scheduled");
        voyageStop(voyageIds[4], routeStopIds[1][0], "2027-02-14 08:00:00", "2027-02-14 17:00:00");
        voyageStop(voyageIds[4], routeStopIds[1][1], "2027-02-15 08:00:00", "2027-02-15 17:00:00");
        voyageStop(voyageIds[4], routeStopIds[1][2], "2027-02-16 08:00:00", "2027-02-16 17:00:00");
        voyageStop(voyageIds[4], routeStopIds[1][3], "2027-02-17 08:00:00", "2027-02-17 17:00:00");
        voyageCrew(voyageIds[4], employeeIds[15], "Cabin Steward duties");
        voyageCrew(voyageIds[4], employeeIds[5], "Chief Engineer duties");
        voyageCrew(voyageIds[4], employeeIds[13], "Cabin Steward duties");
        voyageCrew(voyageIds[4], employeeIds[20], "Doctor duties");
        voyageCrew(voyageIds[4], employeeIds[10], "Waiter duties");
        voyageCrew(voyageIds[4], employeeIds[2], "First Officer duties");
        
        voyageIds[5] = voyage(voyageTypeIds[2], routeIds[2], shipIds[1], "2027-03-20 17:00:00", "2027-03-24 08:00:00", "Scheduled");
        voyageStop(voyageIds[5], routeStopIds[2][0], "2027-03-20 08:00:00", "2027-03-20 17:00:00");
        voyageStop(voyageIds[5], routeStopIds[2][1], "2027-03-21 08:00:00", "2027-03-21 17:00:00");
        voyageStop(voyageIds[5], routeStopIds[2][2], "2027-03-22 08:00:00", "2027-03-22 17:00:00");
        voyageStop(voyageIds[5], routeStopIds[2][3], "2027-03-23 08:00:00", "2027-03-23 17:00:00");
        voyageCrew(voyageIds[5], employeeIds[23], "Cabin Steward duties");
        voyageCrew(voyageIds[5], employeeIds[12], "Waiter duties");
        voyageCrew(voyageIds[5], employeeIds[14], "Cabin Steward duties");
        voyageCrew(voyageIds[5], employeeIds[22], "Waiter duties");
        voyageCrew(voyageIds[5], employeeIds[2], "First Officer duties");
        voyageCrew(voyageIds[5], employeeIds[5], "Chief Engineer duties");
        
        // ==========================================
        // YENI EKLENEN: Bilet Tipleri Bagaj Haklariyla
        // ==========================================
        int[] ticketTypeIds = new int[3];
        ticketTypeIds[0] = ticketType("Economy", "1.00", 20); // 20 Kg bagaj hakkı
        ticketTypeIds[1] = ticketType("Standard", "1.25", 30); // 30 Kg bagaj hakkı
        ticketTypeIds[2] = ticketType("Premium", "1.75", 40); // 40 Kg bagaj hakkı
        
        // ==========================================
        // YENI EKLENEN: Gemi kapasitelerine göre özel kotalar
        // ==========================================
        
        // Voyage 0 -> Gemi: Aurora Star (Kapasite: 3000)
        voyageTicketQuota(voyageIds[0], ticketTypeIds[0], 1800); // Economy
        voyageTicketQuota(voyageIds[0], ticketTypeIds[1], 800);  // Standard
        voyageTicketQuota(voyageIds[0], ticketTypeIds[2], 400);  // Premium

        // Voyage 1 -> Gemi: Blue Horizon (Kapasite: 4200)
        voyageTicketQuota(voyageIds[1], ticketTypeIds[0], 2500); 
        voyageTicketQuota(voyageIds[1], ticketTypeIds[1], 1200);  
        voyageTicketQuota(voyageIds[1], ticketTypeIds[2], 500);  

        // Voyage 2 -> Gemi: Mediterranean Pearl (Kapasite: 5400)
        voyageTicketQuota(voyageIds[2], ticketTypeIds[0], 3200); 
        voyageTicketQuota(voyageIds[2], ticketTypeIds[1], 1500);  
        voyageTicketQuota(voyageIds[2], ticketTypeIds[2], 700);  

        // Voyage 3 -> Gemi: Aurora Star (Kapasite: 3000, farklı talep dağılımı)
        voyageTicketQuota(voyageIds[3], ticketTypeIds[0], 1750); 
        voyageTicketQuota(voyageIds[3], ticketTypeIds[1], 850);  
        voyageTicketQuota(voyageIds[3], ticketTypeIds[2], 400);  

        // Voyage 4 -> Gemi: Ocean Voyager (Kapasite: 4200)
        voyageTicketQuota(voyageIds[4], ticketTypeIds[0], 2400); 
        voyageTicketQuota(voyageIds[4], ticketTypeIds[1], 1300);  
        voyageTicketQuota(voyageIds[4], ticketTypeIds[2], 500);  

        // Voyage 5 -> Gemi: Blue Horizon (Kapasite: 4200, farklı talep dağılımı)
        voyageTicketQuota(voyageIds[5], ticketTypeIds[0], 2600); 
        voyageTicketQuota(voyageIds[5], ticketTypeIds[1], 1100);  
        voyageTicketQuota(voyageIds[5], ticketTypeIds[2], 500);
        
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
        
        int ticket1 = ticket(voyageIds[0], passengerIds[10], cabinIds[0][2], ticketTypeIds[2], null, "PNR100037", "2026-07-30 10:27:00", "4725.00", "Completed");
        baggage(ticket1, "27.83", true);
        int invoice1 = invoice(ticket1, "INV-2026-00001", "4725.00", "2026-07-30 10:27:00");
        payment(invoice1, paymentMethodIds[1], "2026-07-31 10:27:00", "4725.00", "TXN00001");
        
        int ticket2 = ticket(voyageIds[0], passengerIds[8], cabinIds[0][8], ticketTypeIds[0], agencyIds[2], "PNR100074", "2026-07-20 10:18:00", "5100.00", "Completed");
        baggage(ticket2, "26.33", true);
        int invoice2 = invoice(ticket2, "INV-2026-00002", "5100.00", "2026-07-20 10:18:00");
        payment(invoice2, paymentMethodIds[2], "2026-07-21 10:18:00", "2550.00", "TXN00002A");
        payment(invoice2, paymentMethodIds[2], "2026-07-31 10:18:00", "2550.00", "TXN00002B");
        
        int ticket3 = ticket(voyageIds[0], passengerIds[1], cabinIds[0][10], ticketTypeIds[2], agencyIds[3], "PNR100111", "2026-07-31 10:03:00", "21000.00", "Completed");
        baggage(ticket3, "29.54", true);
        baggage(ticket3, "23.90", true);
        int invoice3 = invoice(ticket3, "INV-2026-00003", "21000.00", "2026-07-31 10:03:00");
        payment(invoice3, paymentMethodIds[3], "2026-08-01 10:03:00", "21000.00", "TXN00003");
        
        int ticket4 = ticket(voyageIds[0], passengerIds[9], cabinIds[0][11], ticketTypeIds[2], agencyIds[1], "PNR100148", "2026-06-09 10:09:00", "21000.00", "Completed");
        baggage(ticket4, "28.95", true);
        int invoice4 = invoice(ticket4, "INV-2026-00004", "21000.00", "2026-06-09 10:09:00");
        payment(invoice4, paymentMethodIds[1], "2026-06-10 10:09:00", "10500.00", "TXN00004A");
        payment(invoice4, paymentMethodIds[0], "2026-06-20 10:09:00", "10500.00", "TXN00004B");
        
        int ticket5 = ticket(voyageIds[0], passengerIds[29], cabinIds[0][0], ticketTypeIds[0], agencyIds[1], "PNR100185", "2026-07-29 10:30:00", "2700.00", "Completed");
        baggage(ticket5, "21.36", true);
        int invoice5 = invoice(ticket5, "INV-2026-00005", "2700.00", "2026-07-29 10:30:00");
        payment(invoice5, paymentMethodIds[2], "2026-07-30 10:30:00", "2700.00", "TXN00005");
        
        int ticket6 = ticket(voyageIds[0], passengerIds[36], cabinIds[0][7], ticketTypeIds[2], null, "PNR100222", "2026-06-10 10:35:00", "9450.00", "Completed");
        baggage(ticket6, "26.82", true);
        baggage(ticket6, "10.55", true);
        int invoice6 = invoice(ticket6, "INV-2026-00006", "9450.00", "2026-06-10 10:35:00");
        payment(invoice6, paymentMethodIds[0], "2026-06-11 10:35:00", "4725.00", "TXN00006A");
        payment(invoice6, paymentMethodIds[1], "2026-06-21 10:35:00", "4725.00", "TXN00006B");
        
        int ticket7 = ticket(voyageIds[0], passengerIds[30], cabinIds[0][5], ticketTypeIds[0], agencyIds[2], "PNR100259", "2026-08-11 10:49:00", "4200.00", "Completed");
        baggage(ticket7, "20.19", true);
        int invoice7 = invoice(ticket7, "INV-2026-00007", "4200.00", "2026-08-11 10:49:00");
        payment(invoice7, paymentMethodIds[0], "2026-08-12 10:49:00", "4200.00", "TXN00007");
        
        int ticket8 = ticket(voyageIds[0], passengerIds[22], cabinIds[0][6], ticketTypeIds[0], agencyIds[3], "PNR100296", "2026-07-06 10:39:00", "6000.00", "Completed");
        baggage(ticket8, "24.63", true);
        int invoice8 = invoice(ticket8, "INV-2026-00008", "6000.00", "2026-07-06 10:39:00");
        payment(invoice8, paymentMethodIds[3], "2026-07-07 10:39:00", "3000.00", "TXN00008A");
        payment(invoice8, paymentMethodIds[3], "2026-07-17 10:39:00", "3000.00", "TXN00008B");
        
        int ticket9 = ticket(voyageIds[1], passengerIds[32], cabinIds[1][6], ticketTypeIds[1], agencyIds[0], "PNR100333", "2026-08-24 10:42:00", "6250.00", "Completed");
        baggage(ticket9, "26.81", true);
        baggage(ticket9, "29.53", true);
        int invoice9 = invoice(ticket9, "INV-2026-00009", "6250.00", "2026-08-24 10:42:00");
        payment(invoice9, paymentMethodIds[1], "2026-08-25 10:42:00", "6250.00", "TXN00009");
        
        int ticket10 = ticket(voyageIds[1], passengerIds[15], cabinIds[1][1], ticketTypeIds[2], null, "PNR100370", "2026-08-05 10:09:00", "3346.88", "Completed");
        baggage(ticket10, "29.19", true);
        baggage(ticket10, "31.22", true);
        int invoice10 = invoice(ticket10, "INV-2026-00010", "3346.88", "2026-08-05 10:09:00");
        payment(invoice10, paymentMethodIds[1], "2026-08-06 10:09:00", "1673.44", "TXN00010A");
        payment(invoice10, paymentMethodIds[0], "2026-08-16 10:09:00", "1673.44", "TXN00010B");
        
        int ticket11 = ticket(voyageIds[1], passengerIds[33], cabinIds[1][11], ticketTypeIds[1], agencyIds[3], "PNR100407", "2026-08-31 10:42:00", "12500.00", "Completed");
        baggage(ticket11, "11.88", true);
        int invoice11 = invoice(ticket11, "INV-2026-00011", "12500.00", "2026-08-31 10:42:00");
        payment(invoice11, paymentMethodIds[3], "2026-09-01 10:42:00", "12500.00", "TXN00011");
        
        int ticket12 = ticket(voyageIds[1], passengerIds[16], cabinIds[1][7], ticketTypeIds[2], agencyIds[3], "PNR100444", "2026-08-08 10:26:00", "7875.00", "Cancelled");
        baggage(ticket12, "16.56", false);
        int invoice12 = invoice(ticket12, "INV-2026-00012", "7875.00", "2026-08-08 10:26:00");
        payment(invoice12, paymentMethodIds[0], "2026-08-09 10:26:00", "3937.50", "TXN00012A");
        payment(invoice12, paymentMethodIds[2], "2026-08-19 10:26:00", "3937.50", "TXN00012B");
        
        int ticket13 = ticket(voyageIds[1], passengerIds[35], cabinIds[1][5], ticketTypeIds[0], agencyIds[2], "PNR100481", "2026-07-12 10:29:00", "2975.00", "Completed");
        baggage(ticket13, "24.88", true);
        baggage(ticket13, "17.22", true);
        int invoice13 = invoice(ticket13, "INV-2026-00013", "2975.00", "2026-07-12 10:29:00");
        payment(invoice13, paymentMethodIds[2], "2026-07-13 10:29:00", "2975.00", "TXN00013");
        
        int ticket14 = ticket(voyageIds[1], passengerIds[12], cabinIds[1][0], ticketTypeIds[2], agencyIds[0], "PNR100518", "2026-09-06 10:58:00", "3937.50", "Completed");
        baggage(ticket14, "31.32", true);
        int invoice14 = invoice(ticket14, "INV-2026-00014", "3937.50", "2026-09-06 10:58:00");
        payment(invoice14, paymentMethodIds[0], "2026-09-07 10:58:00", "1968.75", "TXN00014A");
        payment(invoice14, paymentMethodIds[0], "2026-09-17 10:58:00", "1968.75", "TXN00014B");
        
        int ticket15 = ticket(voyageIds[1], passengerIds[28], cabinIds[1][8], ticketTypeIds[1], agencyIds[2], "PNR100555", "2026-09-15 10:57:00", "5312.50", "Completed");
        baggage(ticket15, "14.49", true);
        int invoice15 = invoice(ticket15, "INV-2026-00015", "5312.50", "2026-09-15 10:57:00");
        payment(invoice15, paymentMethodIds[1], "2026-09-16 10:57:00", "5312.50", "TXN00015");
        
        int ticket16 = ticket(voyageIds[1], passengerIds[8], cabinIds[1][10], ticketTypeIds[1], null, "PNR100592", "2026-08-18 10:25:00", "10625.00", "Completed");
        baggage(ticket16, "20.88", true);
        int invoice16 = invoice(ticket16, "INV-2026-00016", "10625.00", "2026-08-18 10:25:00");
        payment(invoice16, paymentMethodIds[3], "2026-08-19 10:25:00", "5312.50", "TXN00016A");
        payment(invoice16, paymentMethodIds[2], "2026-08-29 10:25:00", "5312.50", "TXN00016B");
        
        int ticket17 = ticket(voyageIds[2], passengerIds[5], cabinIds[2][10], ticketTypeIds[1], agencyIds[0], "PNR100629", "2026-10-03 10:35:00", "10625.00", "Active");
        baggage(ticket17, "30.24", false);
        baggage(ticket17, "14.43", false);
        int invoice17 = invoice(ticket17, "INV-2026-00017", "10625.00", "2026-10-03 10:35:00");
        payment(invoice17, paymentMethodIds[1], "2026-10-04 10:35:00", "10625.00", "TXN00017");
        
        int ticket18 = ticket(voyageIds[2], passengerIds[17], cabinIds[2][1], ticketTypeIds[0], null, "PNR100666", "2026-10-16 10:07:00", "2250.00", "Active");
        baggage(ticket18, "14.29", false);
        int invoice18 = invoice(ticket18, "INV-2026-00018", "2250.00", "2026-10-16 10:07:00");
        payment(invoice18, paymentMethodIds[1], "2026-10-17 10:07:00", "1125.00", "TXN00018A");
        payment(invoice18, paymentMethodIds[1], "2026-10-27 10:07:00", "1125.00", "TXN00018B");
        
        int ticket19 = ticket(voyageIds[2], passengerIds[3], cabinIds[2][4], ticketTypeIds[1], null, "PNR100703", "2026-10-07 10:33:00", "4375.00", "Active");
        baggage(ticket19, "14.96", false);
        int invoice19 = invoice(ticket19, "INV-2026-00019", "4375.00", "2026-10-07 10:33:00");
        payment(invoice19, paymentMethodIds[1], "2026-10-08 10:33:00", "4375.00", "TXN00019");
        
        int ticket20 = ticket(voyageIds[2], passengerIds[11], cabinIds[2][11], ticketTypeIds[1], agencyIds[2], "PNR100740", "2026-11-13 10:16:00", "12500.00", "Active");
        baggage(ticket20, "8.37", false);
        int invoice20 = invoice(ticket20, "INV-2026-00020", "12500.00", "2026-11-13 10:16:00");
        payment(invoice20, paymentMethodIds[1], "2026-11-14 10:16:00", "6250.00", "TXN00020A");
        payment(invoice20, paymentMethodIds[3], "2026-11-24 10:16:00", "6250.00", "TXN00020B");
        
        int ticket21 = ticket(voyageIds[2], passengerIds[27], cabinIds[2][3], ticketTypeIds[0], agencyIds[3], "PNR100777", "2026-11-02 10:42:00", "3500.00", "Active");
        baggage(ticket21, "23.76", false);
        baggage(ticket21, "21.10", false);
        int invoice21 = invoice(ticket21, "INV-2026-00021", "3500.00", "2026-11-02 10:42:00");
        payment(invoice21, paymentMethodIds[3], "2026-11-03 10:42:00", "3500.00", "TXN00021");
        
        int ticket22 = ticket(voyageIds[2], passengerIds[4], cabinIds[2][0], ticketTypeIds[2], agencyIds[2], "PNR100814", "2026-10-19 10:14:00", "1968.75", "Active");
        baggage(ticket22, "12.77", false);
        baggage(ticket22, "29.17", false);
        int invoice22 = invoice(ticket22, "INV-2026-00022", "1968.75", "2026-10-19 10:14:00");
        payment(invoice22, paymentMethodIds[1], "2026-10-20 10:14:00", "984.38", "TXN00022A");
        payment(invoice22, paymentMethodIds[3], "2026-10-30 10:14:00", "984.37", "TXN00022B");
        
        int ticket23 = ticket(voyageIds[2], passengerIds[38], cabinIds[2][2], ticketTypeIds[1], agencyIds[0], "PNR100851", "2026-10-30 10:00:00", "2390.62", "Active");
        baggage(ticket23, "23.01", false);
        int invoice23 = invoice(ticket23, "INV-2026-00023", "2390.62", "2026-10-30 10:00:00");
        payment(invoice23, paymentMethodIds[2], "2026-10-31 10:00:00", "2390.62", "TXN00023");
        
        int ticket24 = ticket(voyageIds[2], passengerIds[1], cabinIds[2][6], ticketTypeIds[1], agencyIds[1], "PNR100888", "2026-11-08 10:05:00", "6250.00", "Cancelled");
        baggage(ticket24, "28.89", false);
        baggage(ticket24, "24.09", false);
        int invoice24 = invoice(ticket24, "INV-2026-00024", "6250.00", "2026-11-08 10:05:00");
        payment(invoice24, paymentMethodIds[2], "2026-11-09 10:05:00", "3125.00", "TXN00024A");
        payment(invoice24, paymentMethodIds[1], "2026-11-19 10:05:00", "3125.00", "TXN00024B");
        
        int ticket25 = ticket(voyageIds[3], passengerIds[18], cabinIds[0][4], ticketTypeIds[0], agencyIds[2], "PNR100925", "2026-11-28 10:00:00", "3570.00", "Active");
        baggage(ticket25, "17.16", false);
        baggage(ticket25, "19.39", false);
        int invoice25 = invoice(ticket25, "INV-2026-00025", "3570.00", "2026-11-28 10:00:00");
        payment(invoice25, paymentMethodIds[1], "2026-11-29 10:00:00", "3570.00", "TXN00025");
        
        int ticket26 = ticket(voyageIds[3], passengerIds[2], cabinIds[0][5], ticketTypeIds[0], null, "PNR100962", "2026-12-21 10:05:00", "4200.00", "Active");
        baggage(ticket26, "27.61", false);
        baggage(ticket26, "11.45", false);
        int invoice26 = invoice(ticket26, "INV-2026-00026", "4200.00", "2026-12-21 10:05:00");
        payment(invoice26, paymentMethodIds[0], "2026-12-22 10:05:00", "2100.00", "TXN00026A");
        payment(invoice26, paymentMethodIds[3], "2027-01-01 10:05:00", "2100.00", "TXN00026B");
        
        int ticket27 = ticket(voyageIds[3], passengerIds[29], cabinIds[0][10], ticketTypeIds[0], agencyIds[2], "PNR100999", "2026-11-13 10:40:00", "12000.00", "Active");
        baggage(ticket27, "10.03", false);
        int invoice27 = invoice(ticket27, "INV-2026-00027", "12000.00", "2026-11-13 10:40:00");
        payment(invoice27, paymentMethodIds[1], "2026-11-14 10:40:00", "12000.00", "TXN00027");
        
        int ticket28 = ticket(voyageIds[3], passengerIds[11], cabinIds[0][8], ticketTypeIds[2], null, "PNR101036", "2026-11-02 10:48:00", "10500.00", "Active");
        baggage(ticket28, "25.30", false);
        baggage(ticket28, "19.86", false);
        int invoice28 = invoice(ticket28, "INV-2026-00028", "10500.00", "2026-11-02 10:48:00");
        payment(invoice28, paymentMethodIds[2], "2026-11-03 10:48:00", "5250.00", "TXN00028A");
        payment(invoice28, paymentMethodIds[1], "2026-11-13 10:48:00", "5250.00", "TXN00028B");
        
        int ticket29 = ticket(voyageIds[3], passengerIds[10], cabinIds[0][9], ticketTypeIds[0], null, "PNR101073", "2026-10-17 10:40:00", "6000.00", "Active");
        baggage(ticket29, "25.61", false);
        baggage(ticket29, "27.49", false);
        int invoice29 = invoice(ticket29, "INV-2026-00029", "6000.00", "2026-10-17 10:40:00");
        payment(invoice29, paymentMethodIds[1], "2026-10-18 10:40:00", "6000.00", "TXN00029");
        
        int ticket30 = ticket(voyageIds[3], passengerIds[17], cabinIds[0][1], ticketTypeIds[2], null, "PNR101110", "2026-12-19 10:52:00", "4725.00", "Active");
        baggage(ticket30, "10.04", false);
        int invoice30 = invoice(ticket30, "INV-2026-00030", "4725.00", "2026-12-19 10:52:00");
        payment(invoice30, paymentMethodIds[0], "2026-12-20 10:52:00", "2362.50", "TXN00030A");
        payment(invoice30, paymentMethodIds[1], "2026-12-30 10:52:00", "2362.50", "TXN00030B");
        
        int ticket31 = ticket(voyageIds[3], passengerIds[28], cabinIds[0][0], ticketTypeIds[2], agencyIds[2], "PNR101147", "2026-12-08 10:24:00", "4016.25", "Active");
        baggage(ticket31, "21.40", false);
        baggage(ticket31, "23.07", false);
        int invoice31 = invoice(ticket31, "INV-2026-00031", "4016.25", "2026-12-08 10:24:00");
        payment(invoice31, paymentMethodIds[1], "2026-12-09 10:24:00", "4016.25", "TXN00031");
        
        int ticket32 = ticket(voyageIds[3], passengerIds[0], cabinIds[0][2], ticketTypeIds[1], agencyIds[2], "PNR101184", "2026-12-21 10:29:00", "3375.00", "Active");
        baggage(ticket32, "25.96", false);
        int invoice32 = invoice(ticket32, "INV-2026-00032", "3375.00", "2026-12-21 10:29:00");
        payment(invoice32, paymentMethodIds[0], "2026-12-22 10:29:00", "1687.50", "TXN00032A");
        payment(invoice32, paymentMethodIds[0], "2027-01-01 10:29:00", "1687.50", "TXN00032B");
        
        int ticket33 = ticket(voyageIds[4], passengerIds[30], cabinIds[3][7], ticketTypeIds[2], null, "PNR101221", "2026-12-31 10:04:00", "8750.00", "Active");
        baggage(ticket33, "15.96", false);
        int invoice33 = invoice(ticket33, "INV-2026-00033", "8750.00", "2026-12-31 10:04:00");
        payment(invoice33, paymentMethodIds[2], "2027-01-01 10:04:00", "8750.00", "TXN00033");
        
        int ticket34 = ticket(voyageIds[4], passengerIds[16], cabinIds[3][6], ticketTypeIds[2], null, "PNR101258", "2027-01-08 10:00:00", "7875.00", "Active");
        baggage(ticket34, "9.46", false);
        baggage(ticket34, "14.45", false);
        int invoice34 = invoice(ticket34, "INV-2026-00034", "7875.00", "2027-01-08 10:00:00");
        payment(invoice34, paymentMethodIds[0], "2027-01-09 10:00:00", "3937.50", "TXN00034A");
        payment(invoice34, paymentMethodIds[1], "2027-01-19 10:00:00", "3937.50", "TXN00034B");
        
        int ticket35 = ticket(voyageIds[4], passengerIds[4], cabinIds[3][1], ticketTypeIds[2], agencyIds[3], "PNR101295", "2026-12-19 10:45:00", "1968.75", "Active");
        baggage(ticket35, "19.15", false);
        baggage(ticket35, "19.19", false);
        int invoice35 = invoice(ticket35, "INV-2026-00035", "1968.75", "2026-12-19 10:45:00");
        payment(invoice35, paymentMethodIds[0], "2026-12-20 10:45:00", "1968.75", "TXN00035");
        
        int ticket36 = ticket(voyageIds[4], passengerIds[38], cabinIds[3][11], ticketTypeIds[2], agencyIds[1], "PNR101332", "2026-12-17 10:05:00", "14875.00", "Cancelled");
        baggage(ticket36, "8.42", false);
        baggage(ticket36, "19.02", false);
        int invoice36 = invoice(ticket36, "INV-2026-00036", "14875.00", "2026-12-17 10:05:00");
        payment(invoice36, paymentMethodIds[3], "2026-12-18 10:05:00", "7437.50", "TXN00036A");
        payment(invoice36, paymentMethodIds[2], "2026-12-28 10:05:00", "7437.50", "TXN00036B");
        
        int ticket37 = ticket(voyageIds[4], passengerIds[15], cabinIds[3][4], ticketTypeIds[1], agencyIds[1], "PNR101369", "2026-12-30 10:04:00", "3718.75", "Active");
        baggage(ticket37, "11.40", false);
        int invoice37 = invoice(ticket37, "INV-2026-00037", "3718.75", "2026-12-30 10:04:00");
        payment(invoice37, paymentMethodIds[2], "2026-12-31 10:04:00", "3718.75", "TXN00037");
        
        int ticket38 = ticket(voyageIds[4], passengerIds[13], cabinIds[3][10], ticketTypeIds[1], agencyIds[1], "PNR101406", "2026-11-21 10:17:00", "12500.00", "Active");
        baggage(ticket38, "24.88", false);
        int invoice38 = invoice(ticket38, "INV-2026-00038", "12500.00", "2026-11-21 10:17:00");
        payment(invoice38, paymentMethodIds[1], "2026-11-22 10:17:00", "6250.00", "TXN00038A");
        payment(invoice38, paymentMethodIds[3], "2026-12-02 10:17:00", "6250.00", "TXN00038B");
        
        int ticket39 = ticket(voyageIds[4], passengerIds[14], cabinIds[3][0], ticketTypeIds[1], agencyIds[3], "PNR101443", "2027-01-22 10:10:00", "1406.25", "Active");
        baggage(ticket39, "30.80", false);
        int invoice39 = invoice(ticket39, "INV-2026-00039", "1406.25", "2027-01-22 10:10:00");
        payment(invoice39, paymentMethodIds[3], "2027-01-23 10:10:00", "1406.25", "TXN00039");
        
        int ticket40 = ticket(voyageIds[4], passengerIds[29], cabinIds[3][8], ticketTypeIds[1], agencyIds[2], "PNR101480", "2027-01-07 10:26:00", "6250.00", "Active");
        baggage(ticket40, "17.03", false);
        baggage(ticket40, "10.90", false);
        int invoice40 = invoice(ticket40, "INV-2026-00040", "6250.00", "2027-01-07 10:26:00");
        payment(invoice40, paymentMethodIds[2], "2027-01-08 10:26:00", "3125.00", "TXN00040A");
        payment(invoice40, paymentMethodIds[0], "2027-01-18 10:26:00", "3125.00", "TXN00040B");
        
        int ticket41 = ticket(voyageIds[5], passengerIds[20], cabinIds[1][5], ticketTypeIds[0], agencyIds[2], "PNR101517", "2027-02-15 10:03:00", "3500.00", "Active");
        baggage(ticket41, "23.24", false);
        baggage(ticket41, "11.57", false);
        int invoice41 = invoice(ticket41, "INV-2026-00041", "3500.00", "2027-02-15 10:03:00");
        payment(invoice41, paymentMethodIds[2], "2027-02-16 10:03:00", "3500.00", "TXN00041");
        
        int ticket42 = ticket(voyageIds[5], passengerIds[21], cabinIds[1][1], ticketTypeIds[1], null, "PNR101554", "2027-01-19 10:12:00", "2812.50", "Active");
        baggage(ticket42, "26.84", false);
        baggage(ticket42, "18.27", false);
        int invoice42 = invoice(ticket42, "INV-2026-00042", "2812.50", "2027-01-19 10:12:00");
        payment(invoice42, paymentMethodIds[0], "2027-01-20 10:12:00", "1406.25", "TXN00042A");
        payment(invoice42, paymentMethodIds[3], "2027-01-30 10:12:00", "1406.25", "TXN00042B");
        
        int ticket43 = ticket(voyageIds[5], passengerIds[25], cabinIds[1][6], ticketTypeIds[2], null, "PNR101591", "2027-02-02 10:46:00", "7437.50", "Active");
        baggage(ticket43, "9.19", false);
        int invoice43 = invoice(ticket43, "INV-2026-00043", "7437.50", "2027-02-02 10:46:00");
        payment(invoice43, paymentMethodIds[3], "2027-02-03 10:46:00", "7437.50", "TXN00043");
        
        int ticket44 = ticket(voyageIds[5], passengerIds[7], cabinIds[1][9], ticketTypeIds[1], null, "PNR101628", "2027-02-11 10:41:00", "6250.00", "Active");
        baggage(ticket44, "19.65", false);
        baggage(ticket44, "29.89", false);
        int invoice44 = invoice(ticket44, "INV-2026-00044", "6250.00", "2027-02-11 10:41:00");
        payment(invoice44, paymentMethodIds[1], "2027-02-12 10:41:00", "3125.00", "TXN00044A");
        payment(invoice44, paymentMethodIds[1], "2027-02-22 10:41:00", "3125.00", "TXN00044B");
        
        int ticket45 = ticket(voyageIds[5], passengerIds[12], cabinIds[1][10], ticketTypeIds[1], agencyIds[3], "PNR101665", "2027-01-16 10:18:00", "12500.00", "Active");
        baggage(ticket45, "14.14", false);
        baggage(ticket45, "25.73", false);
        int invoice45 = invoice(ticket45, "INV-2026-00045", "12500.00", "2027-01-16 10:18:00");
        payment(invoice45, paymentMethodIds[2], "2027-01-17 10:18:00", "12500.00", "TXN00045");
        
        int ticket46 = ticket(voyageIds[5], passengerIds[0], cabinIds[1][2], ticketTypeIds[1], null, "PNR101702", "2027-01-29 10:19:00", "2812.50", "Active");
        baggage(ticket46, "21.38", false);
        baggage(ticket46, "17.46", false);
        int invoice46 = invoice(ticket46, "INV-2026-00046", "2812.50", "2027-01-29 10:19:00");
        payment(invoice46, paymentMethodIds[1], "2027-01-30 10:19:00", "1406.25", "TXN00046A");
        payment(invoice46, paymentMethodIds[1], "2027-02-09 10:19:00", "1406.25", "TXN00046B");
        
        int ticket47 = ticket(voyageIds[5], passengerIds[18], cabinIds[1][3], ticketTypeIds[0], agencyIds[1], "PNR101739", "2026-12-26 10:57:00", "2975.00", "Active");
        baggage(ticket47, "21.21", false);
        baggage(ticket47, "18.87", false);
        int invoice47 = invoice(ticket47, "INV-2026-00047", "2975.00", "2026-12-26 10:57:00");
        payment(invoice47, paymentMethodIds[2], "2026-12-27 10:57:00", "2975.00", "TXN00047");
        
        int ticket48 = ticket(voyageIds[5], passengerIds[16], cabinIds[1][8], ticketTypeIds[1], agencyIds[3], "PNR101776", "2027-02-11 10:35:00", "5625.00", "Cancelled");
        baggage(ticket48, "13.86", false);
        int invoice48 = invoice(ticket48, "INV-2026-00048", "5625.00", "2027-02-11 10:35:00");
        payment(invoice48, paymentMethodIds[1], "2027-02-12 10:35:00", "2812.50", "TXN00048A");
        payment(invoice48, paymentMethodIds[2], "2027-02-22 10:35:00", "2812.50", "TXN00048B");

        // YENI MIMARI ORNEKLERI (Person genellestirmesi, Admin, Sepet)
        Passenger captainAsPassenger = new Passenger();
        captainAsPassenger.setPersonId(employeeIds[0]);
        captainAsPassenger.setPassengerTypeId(passengerTypeIds[0]);
        passengerF.addPassenger(captainAsPassenger);

        int adminPersonId = person(countryIds[0], "30000000000", null, "Admin", "User", "M", "1985-05-05");
        Admin admin = new Admin();
        admin.setPersonId(adminPersonId);
        admin.setAdminLevel("Super");
        adminF.addAdmin(admin);
        personPhone(adminPersonId, "+905330000000", "Mobile");

        Cart cart = new Cart();
        cart.setPassengerId(passengerIds[0]);
        cart.setStatus("Active");
        cartF.addCart(cart);
        List<Cart> cartList = cartF.getAllCart();
        int cartId = cartList.get(cartList.size() - 1).getCartId();
        
        cartItem(cartId, voyageIds[2], cabinIds[2][3], ticketTypeIds[1], "875.00");
        cartItem(cartId, voyageIds[2], cabinIds[2][6], ticketTypeIds[2], "1750.00");
    }

    // =========================================================================================
    // CRUD SINIFLARI YERİNE ARTIK "FUNCTIONS" KATMANI ÜZERİNDEN VERİTABANINA YAZAN YARDIMCILAR
    // =========================================================================================
    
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
            }
            return java.sql.Timestamp.valueOf(cleanDate);
        } catch (Exception e) {
            System.err.println("Tarih formati hatasi (Timestamp): " + dateString);
            return null;
        }
    }

    static int cartItem(int cartId, int voyageId, int cabinId, int ticketTypeId, String unitPrice) throws Exception {
        CartItem o = new CartItem();
        o.setCartId(cartId);
        o.setVoyageId(voyageId);
        o.setCabinId(cabinId);
        o.setTicketTypeId(ticketTypeId);
        o.setUnitPrice(new BigDecimal(unitPrice));
        cartItemF.addCartItem(o);
        List<CartItem> list = cartItemF.getAllCartItem();
        return list.get(list.size() - 1).getCartItemId();
    }
 
    static int region(String regionName) throws Exception {
        Region o = new Region();
        o.setRegionName(regionName);
        regionF.addRegion(o); 
        List<Region> list = regionF.getAllRegion();
        return list.get(list.size() - 1).getRegionId();
    }

    static int country(int regionId, String countryName) throws Exception {
        Country o = new Country();
        o.setRegionId(regionId);
        o.setCountryName(countryName);
        countryF.addCountry(o);
        List<Country> list = countryF.getAllCountry();
        return list.get(list.size() - 1).getCountryId();
    }

    static int portType(String typeName) throws Exception {
        PortType o = new PortType();
        o.setTypeName(typeName);
        portTypeF.addPortType(o);
        List<PortType> list = portTypeF.getAllPortType();
        return list.get(list.size() - 1).getPortTypeId();
    }

    static int port(int countryId, int portTypeId, String portName, int capacity) throws Exception {
        Port o = new Port();
        o.setCountryId(countryId);
        o.setPortTypeId(portTypeId);
        o.setPortName(portName);
        o.setCapacity(capacity);
        portF.addPort(o);
        List<Port> list = portF.getAllPort();
        return list.get(list.size() - 1).getPortId();
    }

    static int shipModel(String modelName, int productionYear, int maxPassenger, int maxCrew) throws Exception {
        ShipModel o = new ShipModel();
        o.setModelName(modelName);
        o.setProductionYear(productionYear);
        o.setMaxPassenger(maxPassenger);
        o.setMaxCrew(maxCrew);
        shipModelF.addShipModel(o);
        List<ShipModel> list = shipModelF.getAllShipModel();
        return list.get(list.size() - 1).getShipModelId();
    }

    static int cabinType(String typeName, String basePrice) throws Exception {
        CabinType o = new CabinType();
        o.setTypeName(typeName);
        o.setBasePrice(new BigDecimal(basePrice));
        cabinTypeF.addCabinType(o);
        List<CabinType> list = cabinTypeF.getAllCabinType();
        return list.get(list.size() - 1).getCabinTypeId();
    }

    static int ship(int shipModelId, String shipName, String registryNumber, boolean isActive) throws Exception {
        Ship o = new Ship();
        o.setShipModelId(shipModelId);
        o.setShipName(shipName);
        o.setRegistryNumber(registryNumber);
        o.setIsActive(isActive);
        shipF.addShip(o);
        List<Ship> list = shipF.getAllShip();
        return list.get(list.size() - 1).getShipId();
    }

    static int shipMaintenance(int shipId, String maintenanceDate, String description, String cost) throws Exception {
        ShipMaintenance o = new ShipMaintenance();
        o.setShipId(shipId);
        o.setMaintenanceDate(parseDate(maintenanceDate).toLocalDate());
        o.setDescription(description);
        o.setCost(new BigDecimal(cost));
        shipMaintenanceF.addShipMaintenance(o);
        List<ShipMaintenance> list = shipMaintenanceF.getAllShipMaintenance();
        return list.get(list.size() - 1).getShipMaintenanceId();
    }

    static int cabin(int shipId, int cabinTypeId, String doorNumber, int floor, int bedCount) throws Exception {
        Cabin o = new Cabin();
        o.setShipId(shipId);
        o.setCabinTypeId(cabinTypeId);
        o.setDoorNumber(doorNumber);
        o.setFloor(floor);
        o.setBedCount(bedCount);
        cabinF.addCabin(o);
        List<Cabin> list = cabinF.getAllCabin();
        return list.get(list.size() - 1).getCabinId();
    }

    static int role(String roleName, String department) throws Exception {
        Role o = new Role();
        o.setRoleName(roleName);
        o.setDepartment(department);
        roleF.addRole(o);
        List<Role> list = roleF.getAllRole();
        return list.get(list.size() - 1).getRoleId();
    }

    static int person(int nationalityId, String nationalId, String passportNumber, String firstName, String lastName, String gender, String birthDate) throws Exception {
        Person p = new Person();
        p.setNationalityId(nationalityId);
        p.setNationalId(nationalId);
        p.setPassportNumber(passportNumber);
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setGender(gender);
        p.setBirthDate(parseDate(birthDate)); 
        personF.addPerson(p);
        List<Person> list = personF.getAllPerson();
        return list.get(list.size() - 1).getPersonId();
    }

    static final java.util.Set<String> FEMALE_NAMES = new java.util.HashSet<>(
            java.util.Arrays.asList("Ayse", "Fatma", "Zeynep", "Elif", "Selin", "Ozge", "Derya", "Gizem", "Merve", "Seda"));

    static int employee(int roleId, String nationalId, String firstName, String lastName, String hireDate, String salary) throws Exception {
        String gender = FEMALE_NAMES.contains(firstName) ? "F" : "M";
        String cleanHireDate = hireDate.trim();
        if(cleanHireDate.length() > 10) cleanHireDate = cleanHireDate.substring(0, 10);
        String birthDate = java.time.LocalDate.parse(cleanHireDate).minusYears(25 + (nationalId.hashCode() & 0x7fffffff) % 15).toString();
        int personId = person(defaultCountryId, nationalId, null, firstName, lastName, gender, birthDate);
        
        Employee o = new Employee();
        o.setPersonId(personId);
        o.setRoleId(roleId);
        o.setHireDate(parseDate(hireDate)); 
        o.setSalary(new BigDecimal(salary));
        employeeF.addEmployee(o);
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
        personPhoneF.addPersonPhone(o);
        List<PersonPhone> list = personPhoneF.getAllPersonPhone();
        return list.get(list.size() - 1).getPersonPhoneId();
    }

    static int personAddress(int personId, int countryId, String fullAddress, String postalCode) throws Exception {
        PersonAddress o = new PersonAddress();
        o.setPersonId(personId);
        o.setCountryId(countryId);
        o.setFullAddress(fullAddress);
        o.setPostalCode(postalCode);
        personAddressF.addPersonAddress(o);
        List<PersonAddress> list = personAddressF.getAllPersonAddress();
        return list.get(list.size() - 1).getPersonAddressId();
    }

    static int passengerType(String typeName, String discountRate) throws Exception {
        PassengerType o = new PassengerType();
        o.setTypeName(typeName);
        o.setDiscountRate(new BigDecimal(discountRate));
        passengerTypeF.addPassengerType(o);
        List<PassengerType> list = passengerTypeF.getAllPassengerType();
        return list.get(list.size() - 1).getPassengerTypeId();
    }

    static int passenger(int passengerTypeId, int nationalityId, String nationalId, String passportNumber, String firstName, String lastName, String gender, String birthDate) throws Exception {
        int personId = person(nationalityId, nationalId, passportNumber, firstName, lastName, gender, birthDate);
        Passenger o = new Passenger();
        o.setPersonId(personId);
        o.setPassengerTypeId(passengerTypeId);
        passengerF.addPassenger(o);
        return personId;
    }

    static int voyageType(String typeName) throws Exception {
        VoyageType o = new VoyageType();
        o.setTypeName(typeName);
        voyageTypeF.addVoyageType(o);
        List<VoyageType> list = voyageTypeF.getAllVoyageType();
        return list.get(list.size() - 1).getVoyageTypeId();
    }

    static int route(String routeName) throws Exception {
        Route o = new Route();
        o.setRouteName(routeName);
        routeF.addRoute(o);
        List<Route> list = routeF.getAllRoute();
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
        routeStopF.addRouteStop(o);
        List<RouteStop> list = routeStopF.getAllRouteStop();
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
        voyageF.addVoyage(o);
        List<Voyage> list = voyageF.getAllVoyage();
        return list.get(list.size() - 1).getVoyageId();
    }

    static int voyageStop(int voyageId, int routeStopId, String arrivalTime, String departureTime) throws Exception {
        VoyageStop o = new VoyageStop();
        o.setVoyageId(voyageId);
        o.setRouteStopId(routeStopId);
        o.setArrivalTime(parseTimestamp(arrivalTime).toLocalDateTime());
        o.setDepartureTime(parseTimestamp(departureTime).toLocalDateTime());
        voyageStopF.addVoyageStop(o);
        List<VoyageStop> list = voyageStopF.getAllVoyageStop();
        return list.get(list.size() - 1).getVoyageStopId();
    }

    static int voyageCrew(int voyageId, int employeeId, String taskDetails) throws Exception {
        VoyageCrew o = new VoyageCrew();
        o.setVoyageId(voyageId);
        o.setEmployeeId(employeeId);
        o.setTaskDetails(taskDetails);
        voyageCrewF.addVoyageCrew(o);
        List<VoyageCrew> list = voyageCrewF.getAllVoyageCrew();
        return list.get(list.size() - 1).getVoyageCrewId();
    }

    // YENI EKLENEN: baggageAllowanceKg parametresi
    static int ticketType(String typeName, String priceMultiplier, int baggageAllowanceKg) throws Exception {
        TicketType o = new TicketType();
        o.setTypeName(typeName);
        o.setPriceMultiplier(new BigDecimal(priceMultiplier));
        o.setBaggageAllowanceKg(baggageAllowanceKg); // Objeye set edildi
        ticketTypeF.addTicketType(o);
        List<TicketType> list = ticketTypeF.getAllTicketType();
        return list.get(list.size() - 1).getTicketTypeId();
    }

    static int voyageTicketQuota(int voyageId, int ticketTypeId, int maxQuantity) throws Exception {
        VoyageTicketQuota o = new VoyageTicketQuota();
        o.setVoyageId(voyageId);
        o.setTicketTypeId(ticketTypeId);
        o.setMaxQuantity(maxQuantity);
        voyageTicketQuotaF.addVoyageTicketQuota(o);
        List<VoyageTicketQuota> list = voyageTicketQuotaF.getAllVoyageTicketQuota();
        return list.get(list.size() - 1).getVoyageTicketQuotaId();
    }

    static int agency(String agencyName, String contactPerson, String commissionRate) throws Exception {
        Agency o = new Agency();
        o.setAgencyName(agencyName);
        o.setContactPerson(contactPerson);
        o.setCommissionRate(new BigDecimal(commissionRate));
        agencyF.addAgency(o);
        List<Agency> list = agencyF.getAllAgency();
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
        ticketF.addTicket(o);
        List<Ticket> list = ticketF.getAllTicket();
        return list.get(list.size() - 1).getTicketId();
    }

    static int baggage(int ticketId, String weightKg, boolean isDelivered) throws Exception {
        Baggage o = new Baggage();
        o.setTicketId(ticketId);
        o.setWeightKg(new BigDecimal(weightKg));
        o.setIsDelivered(isDelivered);
        baggageF.addBaggage(o);
        List<Baggage> list = baggageF.getAllBaggage();
        return list.get(list.size() - 1).getBaggageId();
    }

    static int paymentMethod(String methodName) throws Exception {
        PaymentMethod o = new PaymentMethod();
        o.setMethodName(methodName);
        paymentMethodF.addPaymentMethod(o);
        List<PaymentMethod> list = paymentMethodF.getAllPaymentMethod();
        return list.get(list.size() - 1).getPaymentMethodId();
    }

    static int invoice(int ticketId, String invoiceNumber, String totalAmount, String issueDate) throws Exception {
        Invoice o = new Invoice();
        o.setTicketId(ticketId);
        o.setInvoiceNumber(invoiceNumber);
        o.setTotalAmount(new BigDecimal(totalAmount));
        o.setIssueDate(parseTimestamp(issueDate).toLocalDateTime());
        invoiceF.addInvoice(o);
        List<Invoice> list = invoiceF.getAllInvoice();
        return list.get(list.size() - 1).getInvoiceId();
    }

    static int payment(int invoiceId, int paymentMethodId, String paymentDate, String amount, String transactionReference) throws Exception {
        Payment o = new Payment();
        o.setInvoiceId(invoiceId);
        o.setPaymentMethodId(paymentMethodId);
        o.setPaymentDate(parseTimestamp(paymentDate).toLocalDateTime());
        o.setAmount(new BigDecimal(amount));
        o.setTransactionReference(transactionReference);
        paymentF.addPayment(o);
        List<Payment> list = paymentF.getAllPayment();
        return list.get(list.size() - 1).getPaymentId();
    }
}