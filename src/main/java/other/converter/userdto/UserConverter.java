package other.converter.userdto;

/** Concrete converter: only supplies the two mapping functions for User <-> UserDto. */
public class UserConverter extends Converter<UserDto, User> {

    public UserConverter() {
        super(UserConverter::toEntity, UserConverter::toDto);
    }

    private static User toEntity(UserDto dto) {
        String[] names = dto.fullName().split(" ", 2);
        return new User(0, names[0], names[1], dto.email(), dto.status().equals("ACTIVE"));
    }

    private static UserDto toDto(User user) {
        return new UserDto(user.firstName() + " " + user.lastName(),
                user.email(),
                user.active() ? "ACTIVE" : "INACTIVE");
    }
}
