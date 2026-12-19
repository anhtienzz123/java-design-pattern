package other.converter.userdto;

/** Domain entity, as stored in the database. */
public record User(long id, String firstName, String lastName, String email, boolean active) {
}
