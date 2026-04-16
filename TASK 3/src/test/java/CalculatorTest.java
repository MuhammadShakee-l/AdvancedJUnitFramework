import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.io.*;
import java.util.*;
import java.util.stream.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.*;

public class CalculatorTest {

    Calculator calc = new Calculator();

    // ================= CSV TEST =================
    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    void testAddFromCSV(int a, int b, int expected) {
        Assertions.assertEquals(expected, calc.add(a, b));
    }

    // ================= EXCEL TEST =================
    static Stream<Arguments> excelValidData() throws Exception {
        return readExcel("VALID", true);
    }

    static Stream<Arguments> excelInvalidData() throws Exception {
        return readExcel("INVALID", false);
    }

    static Stream<Arguments> excelEdgeData() throws Exception {
        return readExcel("EDGE", true);
    }

    static Stream<Arguments> excelStressData() throws Exception {
        return readExcel("STRESS", true);
    }

    @ParameterizedTest
    @MethodSource("excelValidData")
    void testValidExcel(int a, int b, int expected) {
        Assertions.assertEquals(expected, calc.add(a, b));
    }

    @ParameterizedTest
    @MethodSource("excelEdgeData")
    void testEdgeExcel(int a, int b, int expected) {
        Assertions.assertEquals(expected, calc.add(a, b));
    }

    @ParameterizedTest
    @MethodSource("excelStressData")
    void testStressExcel(int a, int b, int expected) {
        Assertions.assertEquals(expected, calc.add(a, b));
    }

    @ParameterizedTest
    @MethodSource("excelInvalidData")
    void testInvalidExcel(int a, int b) {
        Assertions.assertThrows(IllegalArgumentException.class, () -> calc.divide(a, b));
    }

    // ================= JSON TEST =================
    static Stream<Arguments> jsonData() throws Exception {
        File file = new File("test-data/data.json");
        String content = new String(java.nio.file.Files.readAllBytes(file.toPath()));

        JSONArray array = new JSONArray(content);
        List<Arguments> args = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            args.add(Arguments.of(
                    obj.getInt("a"),
                    obj.getInt("b"),
                    obj.getInt("expected")
            ));
        }
        return args.stream();
    }

    @ParameterizedTest
    @MethodSource("jsonData")
    void testFromJSON(int a, int b, int expected) {
        Assertions.assertEquals(expected, calc.add(a, b));
    }

    // ================= HELPER METHOD =================
    static Stream<Arguments> readExcel(String sheetName, boolean hasExpected) throws Exception {

        FileInputStream file = new FileInputStream("test-data/data.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        List<Arguments> list = new ArrayList<>();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);

            int a = (int) row.getCell(0).getNumericCellValue();
            int b = (int) row.getCell(1).getNumericCellValue();

            if (hasExpected) {
                int expected = (int) row.getCell(2).getNumericCellValue();
                list.add(Arguments.of(a, b, expected));
            } else {
                list.add(Arguments.of(a, b));
            }
        }

        workbook.close();
        return list.stream();
    }
}