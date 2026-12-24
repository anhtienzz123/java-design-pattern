package other.registry.reportexporter;

import java.util.List;

/**
 * Registry Pattern demo.
 *
 * Exporters are registered once at startup under a format name.
 * ReportService looks them up by that name, so it never depends on the
 * concrete exporter classes.
 */
public class ZMain {

    public static void main(String[] args) {
        System.out.println("--- Startup: fill the registry ---");
        ExporterRegistry.register("csv", new CsvExporter());
        ExporterRegistry.register("json", new JsonExporter());

        Report report = new Report("Monthly Sales", List.of("Jan,100", "Feb,120"));
        ReportService service = new ReportService();

        System.out.println("\n--- Look up exporters by name ---");
        service.export(report, "csv");
        service.export(report, "json");

        System.out.println("\n--- Add a new format: ReportService is unchanged ---");
        ExporterRegistry.register("html", new HtmlExporter());
        service.export(report, "html");

        System.out.println("\n--- Unknown key ---");
        try {
            service.export(report, "pdf");
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
    }
}
