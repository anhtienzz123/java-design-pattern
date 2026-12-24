package other.registry.reportexporter;

/** Common interface for everything stored in the registry. */
public interface ReportExporter {
    String export(Report report);
}
