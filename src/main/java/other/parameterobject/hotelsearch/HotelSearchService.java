package other.parameterobject.hotelsearch;

import java.util.List;

/**
 * Takes ONE SearchCriteria instead of five loose parameters:
 * search(String city, LocalDate checkIn, LocalDate checkOut, int guests, double maxPrice)
 */
public class HotelSearchService {

    private final List<Hotel> hotels = List.of(
            new Hotel("Sunrise Inn", "Da Nang", 2, 40.0),
            new Hotel("Ocean View", "Da Nang", 4, 95.0),
            new Hotel("Family Suites", "Da Nang", 6, 150.0),
            new Hotel("Old Quarter Hotel", "Hanoi", 3, 60.0));

    public List<Hotel> search(SearchCriteria criteria) {
        System.out.println("  [service] " + criteria);
        return hotels.stream()
                .filter(h -> h.city().equals(criteria.city()))
                .filter(h -> h.maxGuests() >= criteria.guests())
                .filter(h -> h.pricePerNight() <= criteria.maxPricePerNight())
                .toList();
    }

    public double totalPrice(Hotel hotel, SearchCriteria criteria) {
        return hotel.pricePerNight() * criteria.nights();
    }
}
