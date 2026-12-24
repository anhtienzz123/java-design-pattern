# Registry Pattern — Report Exporter

## Intent

Provide **one well-known object** where shared objects are registered under a key and looked up later by anyone who needs them.

## Problem

A report screen lets the user pick an export format. Without a registry the client picks the class itself:

```java
ReportExporter exporter = switch (format) {
    case "csv"  -> new CsvExporter();
    case "json" -> new JsonExporter();
    default     -> throw ...;
};
```

- The client depends on every concrete exporter.
- Adding a format means editing this `switch` (and every other one like it).

## Solution

Register each exporter once at startup in an `ExporterRegistry` (`Map<format, exporter>`). Clients ask the registry by name:

```java
ExporterRegistry.register("csv", new CsvExporter());     // startup
ExporterRegistry.get("csv").export(report);              // anywhere
```

A new format is one `register` call; `ReportService` does not change.

## Structure

```
startup --register(format, exporter)--> ExporterRegistry (Map<String, ReportExporter>)
                                               ^
ReportService --get(format)--------------------+
      |
      +--export(report)--> ReportExporter <|-- CsvExporter / JsonExporter / HtmlExporter
```

## Participants

| Class | Role |
|-------|------|
| `ExporterRegistry` | The Registry: global `register` / `get` by key |
| `ReportExporter` | Common type of the registered objects |
| `CsvExporter`, `JsonExporter`, `HtmlExporter` | Concrete objects stored in the registry |
| `ReportService` | Client: looks up an exporter by name only |
| `Report` | Data being exported |
| `ZMain` | Fills the registry, exports, adds a format at runtime |

## Run

```bash
java -cp target/classes other.registry.reportexporter.ZMain
```

## Registry vs Service Locator

Service Locator is a specialised Registry for **services** (often with lazy creation and caching). A Registry is the general idea: a global, keyed lookup of shared objects — exporters, plugins, commands, domain objects.

## Trade-offs

Global access is convenient but hides dependencies and makes tests share state. Prefer passing objects in (dependency injection) when that is easy; use a Registry when many unrelated parts need the same lookup.

## Real-World Examples

- `java.sql.DriverManager`: JDBC drivers register themselves; `getConnection(url)` finds the right one.
- `java.nio.charset.Charset.forName("UTF-8")`.
- Spring's `ApplicationContext.getBean(name)`.
