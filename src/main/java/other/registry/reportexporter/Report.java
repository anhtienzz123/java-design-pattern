package other.registry.reportexporter;

import java.util.List;

/** The data every exporter turns into a file format. */
public record Report(String title, List<String> rows) {
}
