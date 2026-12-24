package other.registry.reportexporter;

import java.util.stream.Collectors;

public class HtmlExporter implements ReportExporter {

    @Override
    public String export(Report report) {
        String items = report.rows().stream()
                .map(row -> "<li>" + row + "</li>")
                .collect(Collectors.joining());
        return "<h1>" + report.title() + "</h1><ul>" + items + "</ul>";
    }
}
