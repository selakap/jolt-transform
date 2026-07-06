package org.example;

import com.bazaarvoice.jolt.Chainr;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
public class JoltTransformer {
    /*public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();

        // Load spec1.json from resources
        try (InputStream specStream = JoltTransformer.class.getResourceAsStream("/spec3.json");
             InputStream inputStream = JoltTransformer.class.getResourceAsStream("/input3.json")) {

            if (specStream == null) {
                throw new IllegalArgumentException("spec1.json not found in resources folder");
            }
            if (inputStream == null) {
                throw new IllegalArgumentException("input1.json not found in resources folder");
            }

            // Parse both files
            List<Object> specs = mapper.readValue(specStream, List.class);
            Map<String, Object> inputJSON = mapper.readValue(inputStream, Map.class);

            System.out.println("===== Original Input JSON =====");
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(inputJSON));


            // Perform transformation
            Chainr chainr = Chainr.fromSpec(specs);
            Object output = chainr.transform(inputJSON);

            // Print the result
            System.out.println("===== Transformed Output =====");
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(output));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }*/

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream specStream = JoltTransformer.class.getResourceAsStream("/spec3.json")) {

            if (specStream == null) {
                throw new IllegalArgumentException("spec3.json not found in resources folder");
            }

            // Parse JOLT spec file
            List<Object> specs = mapper.readValue(specStream, List.class);

            // Example: incoming JSON as a string
            String inputJsonString = "{\n" +
                    "  \"AntennoReportCode\": \"AR19031729\",\n" +
                    "  \"Description\": \"This is a test report from Antenno\",\n" +
                    "  \"Address\": \"37 Oxford Street, London\",\n" +
                    "  \"ContactName\": \"Greg H\",\n" +
                    "  \"ContactPhone\": \"093031489\",\n" +
                    "  \"ContactEmail\": \"gregh@datacom.co.nz\",\n" +
                    "  \"AntennoReportCategoryCode\": \"ANIMAL\",\n" +
                    "  \"AntennoReportCategoryName\": \"Dog & animal issues\",\n" +
                    "  \"AntennoReportTypeCode\": \"DOG_ATK_RUSH\",\n" +
                    "  \"AntennoReportTypeName\": \"Dog attack or rushing\",\n" +
                    "  \"ServiceRequestTypeID\": \"11\",\n" +
                    "  \"ServiceRequestSubTypeID\": \"216\",\n" +
                    "  \"LocationLatitude\": 51.5143039,\n" +
                    "  \"LocationLongitude\": -0.1498629,\n" +
                    "  \"MapLink\": \"https://www.google.com/maps/search/?api=1&query=51.5143039,-0.1498629\",\n" +
                    "  \"DeviceContactHash\": \"-1882886126\",\n" +
                    "  \"ResponseLink\": \"https://sphere.antenno.co.nz/hash?url=/respond/AR19031729&tc=exampleshortname\",\n" +
                    "  \"NumberOfFiles\": 1,\n" +
                    "  \"Attachments\": [\n" +
                    "    {\n" +
                    "      \"FileName\": \"AR19031729-1.jpg\",\n" +
                    "      \"FileData\": \"/9j/4AAQSkZJRgABAQAAAQABAAD/\"\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"FileName\": \"AR19031729-2.jpg\",\n" +
                    "      \"FileData\": \"/9j/4AAQSkZJRgABAQAAAQABAAD/\"\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";

            // Convert JSON string to Map
            Map<String, Object> inputJSON = mapper.readValue(inputJsonString, Map.class);

            System.out.println("===== Original Input JSON =====");
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(inputJSON));

            // Perform transformation
            Chainr chainr = Chainr.fromSpec(specs);
            Object output = chainr.transform(inputJSON);

            // Print the result
            System.out.println("===== Transformed Output =====");
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(output));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}