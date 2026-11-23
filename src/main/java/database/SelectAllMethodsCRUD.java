
package database;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class SelectAllMethodsCRUD {

    public static List<Object[]> screenRegionCountry(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenRegionCountry(isActive);
    }

    public static List<Object[]> screenPortType(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenPortType(isActive);
    }

    public static List<Object[]> screenRoute(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenRoute(isActive);
    }

    public static List<Object[]> screenShipModels(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenShipModels(isActive);
    }

    public static List<Object[]> screenCabinType(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenCabinType(isActive);
    }

    public static List<Object[]> screenShipMaintenance(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenShipMaintenance(isActive);
    }

    public static List<Object[]> screenHumanResourcesEmployee(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesEmployee(isActive);
    }

    public static List<Object[]> screenHumanResourcesContactPhone(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesContactPhone(isActive);
    }

    public static List<Object[]> screenHumanResourcesContactAddress(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesContactAddress(isActive);
    }

    public static List<Object[]> screenHumanResourcesCurrentShip(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesCurrentShip(isActive);
    }

    public static List<Object[]> screenVoyageList(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenVoyageList(isActive);
    }

    public static List<Object[]> screenVoyageStops(Boolean isActive, int voyageId) throws SQLException {
        return SelectAllMethods1.screenVoyageStops(isActive, voyageId);
    }

    public static List<Object[]> screenTicketQuota(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenTicketQuota(isActive);
    }

    public static List<Object[]> screenTicketVoyageList(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenTicketVoyageList(isActive);
    }

    public static List<Object[]> screenPassanger(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenPassanger(isActive);
    }

    public static List<Object[]> screenPassangerVoyageView(Boolean isActive, int personId) throws SQLException {
        return SelectAllMethods1.screenPassangerVoyageView(isActive, personId);
    }

    public static List<Object[]> screenFinancialInvoice(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return SelectAllMethods1.screenFinancialInvoice(isActive, startDate, endDate);
    }

    public static List<Object[]> screenFinancialPayment(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return SelectAllMethods1.screenFinancialPayment(isActive, startDate, endDate);
    }

    public static List<Object[]> screenHumanResourcesPhoneIds(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesPhoneIds(isActive);
    }

    public static List<Object[]> screenHumanResourcesAddressIds(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesAddressIds(isActive);
    }

    public static List<Object[]> screenHumanResourcesEmployeeCurrentShip(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesEmployeeCurrentShip(isActive);
    }

    public static List<Object[]> screenPassangerTotalSpent(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenPassangerTotalSpent(isActive);
    }

    public static List<Object[]> screenFinancialVoyageRevenue(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return SelectAllMethods1.screenFinancialVoyageRevenue(isActive, startDate, endDate);
    }

    public static Object[] screenFinancialTotalSummary(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        return SelectAllMethods1.screenFinancialTotalSummary(isActive, startDate, endDate);
    }

    public static List<Object[]> screenVoyageRouteStops(Boolean isActive, int routeId) throws SQLException {
        return SelectAllMethods1.screenVoyageRouteStops(isActive, routeId);
    }

    public static Object[] getUserInfo(int personId) throws SQLException {
        return SelectAllMethods1.getUserInfo(personId);
    }

    public static List<Object[]> getVoyageList(String voyageType, String voyageDate, String destination) throws SQLException {
        return SelectAllMethods1.getVoyageList(voyageType, voyageDate, destination);
    }

    public static List<Object[]> getUserCart(int passengerId) throws SQLException {
        return SelectAllMethods1.getUserCart(passengerId);
    }

    public static List<Object[]> getPastTickets(int passengerId) throws SQLException {
        return SelectAllMethods1.getPastTickets(passengerId);
    }

    public static Object[] getVoyageDetails(int voyageId) throws SQLException {
        return SelectAllMethods1.getVoyageDetails(voyageId);
    }

    public static List<Object[]> getVoyageBrowse() throws SQLException {
        return SelectAllMethods1.getVoyageBrowse();
    }

    public static List<Object[]> getRouteItinerary(int routeId) throws SQLException {
        return SelectAllMethods1.getRouteItinerary(routeId);
    }

    public static List<Object[]> screenHumanResourcesPersonDetails(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesPersonDetails(isActive);
    }

    public static List<Object[]> screenHumanResourcesCrew(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenHumanResourcesCrew(isActive);
    }

    public static boolean validateStopOrder(int routeId, int stopOrder, int excludeRouteStopId) throws SQLException {
        return SelectAllMethods1.validateStopOrder(routeId, stopOrder, excludeRouteStopId);
    }

    public static boolean isShipAvailableForVoyage(int shipId, java.time.LocalDateTime departureTime,
            java.time.LocalDateTime arrivalTime, int excludeVoyageId) throws SQLException {
        return SelectAllMethods1.isShipAvailableForVoyage(shipId, departureTime, arrivalTime, excludeVoyageId);
    }

    public static List<Object[]> screenAdminAdmins(Boolean isActive) throws SQLException {
        return SelectAllMethods1.screenAdminAdmins(isActive);
    }
}
