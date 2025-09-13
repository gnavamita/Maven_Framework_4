package utilities;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;

public class ReadXLSdata {

@DataProvider(name = "BVTdata")
    public String[][] getData(Method m) throws IOException {

    String excelSheetName = m.getName();
        File f = new File(System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx");

        FileInputStream fis = new FileInputStream(f);

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheetname = wb.getSheet(excelSheetName);

        int totalrows = sheetname.getLastRowNum();
        System.out.println(totalrows);

        Row rowCells = sheetname.getRow(0);

        int totalCols = rowCells.getLastCellNum();
        System.out.println(totalCols);

        DataFormatter format = new DataFormatter();

        String testData[][] = new String[totalrows][totalCols];
        for (int i = 1; i <= totalrows; i++) {
            for (int j = 0; j < totalCols; j++) {
                testData[i - 1][j] = format.formatCellValue(sheetname.getRow(i).getCell(j));
                System.out.println(testData[i - 1][j]);
            }
        }

        return testData;


    }
}
