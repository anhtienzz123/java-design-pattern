# Converter Pattern

## Intent

Provide a generic, two-way conversion between two types (e.g. entity and DTO), so the mapping logic lives in one reusable place.

## Problem

Mapping code gets copied everywhere: the controller builds a DTO from a `User`, the sign-up handler builds a `User` from a DTO, another service maps a whole list in a loop.

```java
UserDto dto = new UserDto(user.firstName() + " " + user.lastName(), user.email(),
        user.active() ? "ACTIVE" : "INACTIVE");   // repeated in many places
```

When a field changes, every copy must be found and fixed.

## Solution

A generic `Converter<D, E>` holds two functions — `D -> E` and `E -> D` — and offers the common operations once: convert one object either way, or convert a whole list. A concrete converter (`UserConverter`) only supplies the two mapping functions.

```java
UserConverter converter = new UserConverter();
UserDto dto = converter.convertFromEntity(user);
List<UserDto> dtos = converter.createFromEntities(users);
```

## Structure

```
              Converter<D, E>
   - fromDto:    Function<D, E>
   - fromEntity: Function<E, D>
   + convertFromDto(D): E
   + convertFromEntity(E): D
   + createFromDtos(List<D>): List<E>
   + createFromEntities(List<E>): List<D>
                    ^
                    |
   UserConverter extends Converter<UserDto, User>
          UserDto  <-------->  User
```

## Participants

| Class | Role |
|-------|------|
| `Converter` | Generic converter: stores the two functions, provides single and list conversions |
| `UserConverter` | Concrete converter: defines how `User` and `UserDto` map to each other |
| `User` | Entity (domain / database side) |
| `UserDto` | DTO (API side) |
| `ZMain` | Client: converts without knowing any field mapping |

## Run

```bash
java -cp target/classes other.converter.userdto.ZMain
```

## Real-World Examples

Spring's `Converter<S, T>` / `ConversionService`, JPA `AttributeConverter`, MapStruct mappers, ModelMapper.
