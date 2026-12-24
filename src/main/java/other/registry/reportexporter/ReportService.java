package other.registry.reportexporter;

/**
 * Client of the registry. It knows only the format name, never the
 * concrete exporter classes, so new formats need no change here.
 */
public class ReportService {

    public void export(Report report, String format) {
        ReportExporter exporter = ExporterRegistry.get(format);
        System.out.println("  [" + format + "] " + exporter.export(report));
    }
}
