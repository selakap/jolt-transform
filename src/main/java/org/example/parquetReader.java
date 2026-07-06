package org.example;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.duckdb.DuckDBResultSet;

public class parquetReader {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        ObjectMapper mapper = new ObjectMapper();
        String condition = "phone = '0488295731'";
        List<Map<String, Object>> results = new ArrayList<>();
        try (InputStream parquetStream = JoltTransformer.class.getResourceAsStream("/names.parquet")) {

            File tempFile = Files.createTempFile("parquet_", ".parquet").toFile();
            try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                parquetStream.transferTo(fos);
            }

            // Load DuckDB JDBC driver
            Class.forName("org.duckdb.DuckDBDriver");

            // Establish connection
            try (Connection conn = DriverManager.getConnection("jdbc:duckdb:")) {
                try (Statement stmt = conn.createStatement()) {
                    String query = String.format("SELECT * FROM read_parquet('%s') WHERE %s",
                            tempFile.getAbsolutePath(), condition);

                    try (ResultSet rs = stmt.executeQuery(query)) {
                        ResultSetMetaData meta = rs.getMetaData();
                        int columnCount = meta.getColumnCount();

                        while (rs.next()) {
                            Map<String, Object> rowMap = new HashMap<>();
                            for (int i = 1; i <= columnCount; i++) {
                                Object value = rs.getObject(i);
                                if (value instanceof org.duckdb.DuckDBArray) {
                                    org.duckdb.DuckDBArray array = (org.duckdb.DuckDBArray) value;
                                    value = array.toString(); // Convert to List<Object> for Jackson
                                }
                                rowMap.put(meta.getColumnLabel(i), value);
                            }
                            String jsonString = mapper.writeValueAsString(rowMap);
                            System.out.println(jsonString);
                            results.add(rowMap);
                        }
                    }
                }
            }

            // Delete temp file
            tempFile.delete();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
