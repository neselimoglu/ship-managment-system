/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Service katmani: selectAllMethods1 icindeki
 * stored procedure cagri metodlarina tek noktadan erisim saglar.
 *
 * @author erens
 */
public class selectAllMethodsCRUD {

    // ==================== selectAllMethods1 ====================

    // 1. screenRegionCountry - Country ile Region birleştiren
    public static List<Object[]> screenRegionCountry(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenRegionCountry(isActive);
    }

    // 2. screenPortType - Port ile Country ve Port_Type birleştiren
    public static List<Object[]> screenPortType(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenPortType(isActive);
    }

    // 3. screenRoute - Route_Stop ile Route ve Port birleştiren
    public static List<Object[]> screenRoute(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenRoute(isActive);
    }

    // 4. screenShipModels - Ship ile Ship_Model birleştiren
    public static List<Object[]> screenShipModels(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenShipModels(isActive);
    }

    // 5. screenCabinType - Cabin ile Ship ve Cabin_Type birleştiren
    public static List<Object[]> screenCabinType(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenCabinType(isActive);
    }

    // 6. screenShipMaintenance - Ship_Maintenance ile Ship birleştiren
    public static List<Object[]> screenShipMaintenance(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenShipMaintenance(isActive);
    }

    // 7. screenHumanResources (Employee) - Employee -> Person -> Country + Role
    public static List<Object[]> screenHumanResourcesEmployee(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesEmployee(isActive);
    }

    // 8. screenHumanResources (Contact - Phone) - Person_Phone ile Person
    public static List<Object[]> screenHumanResourcesContactPhone(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesContactPhone(isActive);
    }

    // 9. screenHumanResources (Contact - Address) - Person_Address ile Person + Country
    public static List<Object[]> screenHumanResourcesContactAddress(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesContactAddress(isActive);
    }

    // 10. screenHumanResources (Current Ship) - Employee -> Voyage_Crew -> Voyage -> Ship
    public static List<Object[]> screenHumanResourcesCurrentShip(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesCurrentShip(isActive);
    }

    // 11. screenVoyage (Voyage listesi) - Voyage ile Route, Ship, Voyage_Type
    public static List<Object[]> screenVoyageList(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenVoyageList(isActive);
    }

    // 12. screenVoyage (Duraklar) - Voyage_Stop ile Route_Stop ve Port
    public static List<Object[]> screenVoyageStops(Boolean isActive, int voyageId) throws SQLException {
        return selectAllMethods1.screenVoyageStops(isActive, voyageId);
    }

    // 13. screenTicket - Voyage_Ticket_Quota ile Ticket_Type
    public static List<Object[]> screenTicketQuota(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenTicketQuota(isActive);
    }

    // 14. screenTicket - Voyage listesi - Voyage ile Route ve Ship
    public static List<Object[]> screenTicketVoyageList(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenTicketVoyageList(isActive);
    }

    // 15. screenPassanger - Passenger ile Person ve Passenger_Type
    public static List<Object[]> screenPassanger(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenPassanger(isActive);
    }

    // 16. screenPassanger (Voyage görünümü) - Ticket -> Voyage -> Route/Ship
    public static List<Object[]> screenPassangerVoyageView(Boolean isActive, int personId) throws SQLException {
        return selectAllMethods1.screenPassangerVoyageView(isActive, personId);
    }

    // 17. screenFinancial (Invoice tarafı) - Invoice -> Ticket -> Voyage -> Route/Ship
    public static List<Object[]> screenFinancialInvoice(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return selectAllMethods1.screenFinancialInvoice(isActive, startDate, endDate);
    }

    // 18. screenFinancial (Payment tarafı) - Payment -> Invoice -> Payment_Method -> Ticket -> Voyage
    public static List<Object[]> screenFinancialPayment(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return selectAllMethods1.screenFinancialPayment(isActive, startDate, endDate);
    }

    // 19. screenHumanResources - Phone IDs kolonu (kişi başına telefon ID'leri)
    public static List<Object[]> screenHumanResourcesPhoneIds(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesPhoneIds(isActive);
    }

    // 20. screenHumanResources - Address IDs kolonu (kişi başına adres ID'leri)
    public static List<Object[]> screenHumanResourcesAddressIds(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesAddressIds(isActive);
    }

    // 21. screenHumanResources - Employee "Current Ship" (en güncel seferin gemisi)
    public static List<Object[]> screenHumanResourcesEmployeeCurrentShip(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesEmployeeCurrentShip(isActive);
    }

    // 22. screenPassanger - Total Spent kolonu (kişi başına harcanan toplam para)
    public static List<Object[]> screenPassangerTotalSpent(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenPassangerTotalSpent(isActive);
    }

    // 23. screenFinancial - jTable1 sefer bazlı ciro (sefer başına revenue + bilet sayısı)
    public static List<Object[]> screenFinancialVoyageRevenue(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return selectAllMethods1.screenFinancialVoyageRevenue(isActive, startDate, endDate);
    }

    // 24. screenFinancial - Toplam gelir / toplam bilet (tarih filtreli)
    public static Object[] screenFinancialTotalSummary(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return selectAllMethods1.screenFinancialTotalSummary(isActive, startDate, endDate);
    }

    // 25. screenVoyage - Rota durakları (stop_order sıralı)
    public static List<Object[]> screenVoyageRouteStops(Boolean isActive, int routeId) throws SQLException {
        return selectAllMethods1.screenVoyageRouteStops(isActive, routeId);
    }

    // ==================== Kullanıcı SP metotları (sp_Get*) ====================

    // 1. Kullanıcı Bilgileri (sp_GetUserInfo)
    public static Object[] getUserInfo(int personId) throws SQLException {
        return selectAllMethods1.getUserInfo(personId);
    }

    // 2. Sefer Tablosu (sp_GetVoyageList)
    public static List<Object[]> getVoyageList(String voyageType, String voyageDate, String destination) throws SQLException {
        return selectAllMethods1.getVoyageList(voyageType, voyageDate, destination);
    }

    // 3. Sepet Tablosu (sp_GetUserCart)
    public static List<Object[]> getUserCart(int passengerId) throws SQLException {
        return selectAllMethods1.getUserCart(passengerId);
    }

    // 4. Geçmiş Biletler Tablosu (sp_GetPastTickets)
    public static List<Object[]> getPastTickets(int passengerId) throws SQLException {
        return selectAllMethods1.getPastTickets(passengerId);
    }

    // 5. Sefer Bilgileri (sp_GetVoyageDetails)
    public static Object[] getVoyageDetails(int voyageId) throws SQLException {
        return selectAllMethods1.getVoyageDetails(voyageId);
    }

    // 6. Kullanıcı Sefer Listeleme (sp_GetVoyageBrowse)
    public static List<Object[]> getVoyageBrowse() throws SQLException {
        return selectAllMethods1.getVoyageBrowse();
    }

    // 7. Rota durağı detayı (sp_GetRouteItinerary)
    public static List<Object[]> getRouteItinerary(int routeId) throws SQLException {
        return selectAllMethods1.getRouteItinerary(routeId);
    }

    // 26. screenHumanResources - Person details + Phone/Address IDs + Nationality
    public static List<Object[]> screenHumanResourcesPersonDetails(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesPersonDetails(isActive);
    }

    // 27. screenHumanResources - Voyage Crew list (Person join)
    public static List<Object[]> screenHumanResourcesCrew(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenHumanResourcesCrew(isActive);
    }

    // 8. Durak sırası çakışma kontrolü (sp_ValidateStopOrder)
    public static boolean validateStopOrder(int routeId, int stopOrder, int excludeRouteStopId) throws SQLException {
        return selectAllMethods1.validateStopOrder(routeId, stopOrder, excludeRouteStopId);
    }

    // 9. Gemi uygunluk kontrolü (sp_IsShipAvailableForVoyage)
    public static boolean isShipAvailableForVoyage(int shipId, java.time.LocalDateTime departureTime,
            java.time.LocalDateTime arrivalTime, int excludeVoyageId) throws SQLException {
        return selectAllMethods1.isShipAvailableForVoyage(shipId, departureTime, arrivalTime, excludeVoyageId);
    }

    // 10. screenAdminAdder - Admin listesi (sp_screenAdmin)
    public static List<Object[]> screenAdminAdmins(Boolean isActive) throws SQLException {
        return selectAllMethods1.screenAdminAdmins(isActive);
    }
}
