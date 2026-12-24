package other.registry.reportexporter;

public class CsvExporter implements ReportExporter {

    @Override
    public String export(Report report) {
        return report.title() + "\n" + String.join("\n", report.rows());
    }
}
