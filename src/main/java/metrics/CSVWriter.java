package metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVWriter {
    private final List<String[]> data;
    private final String[] headers;

    public CSVWriter(String... headers) {
        this.headers = headers;
        this.data = new ArrayList<>();
    }

    public void addRow(Object... values) {
        String[] row = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            row[i] = String.valueOf(values[i]);
        }
        data.add(row);
    }

    public void writeToFile(String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            // Write headers
            writer.write(String.join(",", headers));
            writer.write("\n");

            // Write data
            for (String[] row : data) {
                writer.write(String.join(",", row));
                writer.write("\n");
            }
        }
    }

    public void clear() {
        data.clear();
    }
}