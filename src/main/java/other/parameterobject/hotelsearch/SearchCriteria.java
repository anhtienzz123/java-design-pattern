package other.parameterobject.hotelsearch;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * The Parameter Object: groups the values that always travel together
 * into one named, immutable object.
 */
public record SearchCriteria(String city, LocalDate checkIn, LocalDate checkOut,
                             int guests, double maxPricePerNight) {

    /** Behaviour that belongs to the data can live with the data. */
    public long nights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }
}
