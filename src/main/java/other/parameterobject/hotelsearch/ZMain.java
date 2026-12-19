package other.parameterobject.hotelsearch;

import java.time.LocalDate;

/**
 * Parameter Object Pattern demo.
 *
 * The client builds one SearchCriteria and passes it around, instead of
 * repeating (city, checkIn, checkOut, guests, maxPrice) in every method call.
 */
public class ZMain {

    public static void main(String[] args) {
        HotelSearchService service = new HotelSearchService();

        System.out.println("--- Couple trip to Da Nang ---");
        SearchCriteria couple = new SearchCriteria("Da Nang",
                LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), 2, 100.0);
        printResults(service, couple);

        System.out.println("\n--- Same dates, family of 5, bigger budget ---");
        SearchCriteria family = new SearchCriteria(couple.city(), couple.checkIn(), couple.checkOut(), 5, 200.0);
        printResults(service, family);
    }

    // The same object is passed to search() and totalPrice() - no parameter list to repeat.
    private static void printResults(HotelSearchService service, SearchCriteria criteria) {
        for (Hotel hotel : service.search(criteria)) {
            System.out.println("  " + hotel.name() + " - " + criteria.nights() + " nights, total $"
                    + service.totalPrice(hotel, criteria));
        }
    }
}
