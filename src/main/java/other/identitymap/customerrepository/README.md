# Identity Map Pattern — Customer Repository

## Intent

Make sure each database row is loaded **only once** per session, by keeping every loaded object in a map keyed by its id. Asking for the same id again returns the **same object**.

## Problem

Loading the same row twice gives two separate objects:

```java
Customer a1 = database.load(1);
Customer a2 = database.load(1);   // second query, second object
a1.setName("Alice Smith");
a2.getName();                     // still "Alice" - the copies are out of sync
```

- Two objects for one row can hold different values, and whichever is saved last wins.
- The same data is queried again and again.

## Solution

Put an `IdentityMap` (`Map<id, object>`) in front of the database. The repository looks in the map first and only queries the database on a miss, then remembers the result:

```java
Customer c1 = repository.findById(1);   // db query, stored in the map
Customer c2 = repository.findById(1);   // from the map, no query
c1 == c2;                               // true - one object per row
```

## Structure

```
ZMain --findById(id)--> CustomerRepository --get/add--> IdentityMap (Map<Integer, Customer>)
                               |
                               +--load(id) on a miss--> CustomerDatabase --> new Customer
```

## Participants

| Class | Role |
|-------|------|
| `IdentityMap` | Remembers loaded objects by id |
| `CustomerRepository` | Data mapper: checks the map first, loads from the database on a miss |
| `CustomerDatabase` | Fake data source; every `load` is a query that builds a new object |
| `Customer` | The domain object (a class, not a record, because identity matters) |
| `ZMain` | Client: shows the problem without the map and the fix with it |

## Run

```bash
java -cp target/classes other.identitymap.customerrepository.ZMain
```

## Identity Map vs Cache

A cache exists for speed and may hold stale or duplicate copies. An Identity Map exists for **consistency**: one object per row within a session (a request or a transaction). Fewer queries is a side effect.

## Related

- Unit of Work: usually owns the Identity Map and tracks which objects changed.
- Data Mapper / Repository: the place where the map is checked.

## Real-World Examples

JPA / Hibernate persistence context (first-level cache): `em.find(Customer.class, 1) == em.find(Customer.class, 1)` inside one `EntityManager`.
