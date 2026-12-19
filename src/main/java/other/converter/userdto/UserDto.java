package other.converter.userdto;

/** Data sent over the API: a single full name, no id, status as text. */
public record UserDto(String fullName, String email, String status) {
}
