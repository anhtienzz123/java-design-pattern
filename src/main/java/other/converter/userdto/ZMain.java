package other.converter.userdto;

import java.util.List;

/**
 * Converter Pattern demo.
 *
 * The client never maps fields by hand: one UserConverter turns entities into DTOs
 * (for the API response) and DTOs back into entities (for a sign-up request),
 * for single objects and for whole lists.
 */
public class ZMain {

    public static void main(String[] args) {
        UserConverter converter = new UserConverter();

        System.out.println("--- Entity -> DTO (API response) ---");
        User alice = new User(1, "Alice", "Nguyen", "alice@example.com", true);
        System.out.println("entity: " + alice);
        System.out.println("dto   : " + converter.convertFromEntity(alice));

        System.out.println("\n--- DTO -> Entity (sign-up request) ---");
        UserDto request = new UserDto("Bob Tran", "bob@example.com", "INACTIVE");
        System.out.println("dto   : " + request);
        System.out.println("entity: " + converter.convertFromDto(request));

        System.out.println("\n--- List of entities -> list of DTOs ---");
        List<User> users = List.of(
                alice,
                new User(2, "Carol", "Le", "carol@example.com", false),
                new User(3, "Dan", "Pham", "dan@example.com", true));
        converter.createFromEntities(users).forEach(dto -> System.out.println("dto   : " + dto));

        System.out.println("\n--- Ad-hoc converter from two lambdas (String <-> Integer) ---");
        Converter<String, Integer> numbers = new Converter<>(Integer::parseInt, String::valueOf);
        System.out.println("\"42\" -> " + (numbers.convertFromDto("42") + 1));
        System.out.println("7    -> \"" + numbers.convertFromEntity(7) + "\"");
    }
}
