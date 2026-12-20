package other.identitymap.customerrepository;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A plain (mutable) class, not a record: Identity Map is about object
 * identity (==), so two loads of the same row must be comparable by reference.
 */
@Getter
@AllArgsConstructor
public class Customer {
    private final int id;
    @Setter
    private String name;
}
