package data;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class JsonSplitter {
    private static final int MAX_OBJECTS_TO_READ = 22635;
    private static final int MAX_OBJECTS_TO_SAVE = 2699;

    public static void main(String[] args) {
//        ObjectMapper mapper = new ObjectMapper();
//        //https://bulk.openweathermap.org/sample/weather_14.json.gz
//        File inputFile = new File("json/weather_14.json");
//        File outputDir = new File("src/main/resources/json");
//        outputDir.mkdirs();
//
//        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
//            String line;
//            int count = 0;
//            int savedCount = 0;
//
//            while ((line = br.readLine()) != null && count < MAX_OBJECTS_TO_READ) {
//                count++;
//                if (savedCount < MAX_OBJECTS_TO_SAVE) {
//                    // Парсим JSON объект из строки
//                    JsonNode jsonObject = mapper.readTree(line);
//                    // Сохраняем в отдельный файл
//                    File outFile = new File(outputDir, "object_" + (savedCount + 1) + ".json");
//                    mapper.writerWithDefaultPrettyPrinter().writeValue(outFile, jsonObject);
//                    savedCount++;
//                }
//            }
//            System.out.println("Количество прочитанных объектов: " + count);
        try{
            System.out.println("Количество сохраненных файлов: ");
        } finally {
            System.out.println("Количество сохраненных файлов: ");
        }
    }
}
