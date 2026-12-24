package other.registry.reportexporter;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * The Registry: one well-known place where exporters are registered by key
 * and looked up later. Static methods make it reachable from anywhere
 * without passing it around.
 */
public final class ExporterRegistry {

    private static final Map<String, ReportExporter> EXPORTERS = new TreeMap<>();

    private ExporterRegistry() {
    }

    public static void register(String format, ReportExporter exporter) {
        EXPORTERS.put(format, exporter);
        System.out.println("  [registry] registered '" + format + "'");
    }

    public static ReportExporter get(String format) {
        ReportExporter exporter = EXPORTERS.get(format);
        if (exporter == null) {
            throw new IllegalArgumentException("No exporter for '" + format + "', available: " + formats());
        }
        return exporter;
    }

    public static Set<String> formats() {
        return EXPORTERS.keySet();
    }
}
