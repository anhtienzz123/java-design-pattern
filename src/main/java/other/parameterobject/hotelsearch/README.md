# Parameter Object Pattern — Hotel Search

## Intent

Replace a long list of parameters that always travel together with **one object** that holds them.

## Problem

Every method that deals with a hotel search repeats the same five parameters:

```java
List<Hotel> search(String city, LocalDate checkIn, LocalDate checkOut, int guests, double maxPrice);
double totalPrice(Hotel hotel, LocalDate checkIn, LocalDate checkOut);

search("Da Nang", in, out, 100.0, 2);   // compiles - but price and guests are swapped!
```

- Long signatures are hard to read and easy to call in the wrong order.
- Adding a new criterion (e.g. `petsAllowed`) changes every method and every caller.
- Logic about the data (how many nights?) gets duplicated wherever the values are used.

## Solution

Group the values into a `SearchCriteria` record and pass that instead:

```java
SearchCriteria criteria = new SearchCriteria("Da Nang", in, out, 2, 100.0);
service.search(criteria);
service.totalPrice(hotel, criteria);
```

Behaviour that belongs to the data moves into the object too: `criteria.nights()`.

## Structure

```
ZMain --creates--> SearchCriteria(city, checkIn, checkOut, guests, maxPricePerNight)
  |                      + nights()
  |
  +--search(criteria)-------------> HotelSearchService --> List<Hotel>
  +--totalPrice(hotel, criteria)--> HotelSearchService --> double
```

## Participants

| Class | Role |
|-------|------|
| `SearchCriteria` | Parameter Object: immutable record grouping the search values, plus `nights()` |
| `HotelSearchService` | Methods that take the Parameter Object instead of a long parameter list |
| `Hotel` | Search result data |
| `ZMain` | Client: builds criteria and reuses them across calls |

## Run

```bash
java -cp target/classes other.parameterobject.hotelsearch.ZMain
```

## Related

- Builder / Step Builder: useful when the Parameter Object itself has many optional fields.
- Refactoring name: *Introduce Parameter Object* (Martin Fowler).

## Real-World Examples

`HttpRequest` in `java.net.http` (passed to `HttpClient.send`), Spring `Pageable` (page, size, sort in one object).
