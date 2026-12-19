# Private Class Data Pattern — Pizza Order

## Intent

Put a class's attributes into a separate **data object** that is set once and has no setters, so the attributes cannot be changed after construction — not by callers, and not by the class's own methods.

## Problem

With ordinary mutable fields, any method of the class (or a caller holding a shared list) can change state that should be fixed once the object is created:

```java
class Pizza {
    String size;
    int slices;
    List<String> toppings;            // shared with the caller

    void eatSlice() {
        slices--;                     // oops: the order now says 7 slices
    }
}

toppings.add("pineapple");            // caller silently changes the pizza
```

`final` fields alone don't help when the class needs some mutable fields too, and they don't protect a shared list.

## Solution

Move the attributes into a `PizzaData` object (here a `record`, with a read-only copy of the list). `Pizza` keeps one `private final PizzaData` and can only **read** it through accessors. To "change" a pizza, build a new one.

```java
private final PizzaData data;

void eatSlice() {
    // data.slices--;                 // does not compile
}
```

## Structure

```
+-----------------------+        +------------------------+
|        Pizza          |        |       PizzaData        |
|-----------------------|  has   |------------------------|
| - data: PizzaData     |------->| size, slices, toppings |
|-----------------------|        |------------------------|
| + price()             |        | + size()   (read only) |
| + eatSlice()          |        | + slices()             |
| + withTopping(t)      |        | + toppings()           |
+-----------------------+        +------------------------+
```

## Participants

| Class | Role |
|-------|------|
| `PizzaData` | Data class: holds the attributes, set in the constructor, no setters |
| `Pizza` | Main class: holds a private `PizzaData` and only reads from it |
| `ZMain` | Client: shows the data can't be changed from outside or inside |

## Run

```bash
java -cp target/classes other.privateclassdata.pizzaorder.ZMain
```
