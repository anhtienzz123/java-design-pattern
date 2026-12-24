package other.registry.reportexporter;

import java.util.stream.Collectors;

public class JsonExporter implements ReportExporter {

    @Override
    public String export(Report report) {
        String rows = report.rows().stream()
                .map(row -> "\"" + row + "\"")
                .collect(Collectors.joining(", "));
        return "{\"title\": \"" + report.title() + "\", \"rows\": [" + rows + "]}";
    }
}
