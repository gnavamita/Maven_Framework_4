package utilities;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

public class ReadXLSData2 {

    @DataProvider(name = "BVTdata")
    public String[][] getData(Method m) throws IOException {
        String excelSheetName = m.getName();

        File f = new File(System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx"); // read the file

        FileInputStream fis = new FileInputStream(f); // streeam of file

        Workbook wb = WorkbookFactory.create(fis); // workbook will able to go to sheer

        Sheet sheetname = wb.getSheet(excelSheetName); // able to read the data from here

        //get total rows and cols dynanimacally

        int totalRows = sheetname.getLastRowNum();
        System.out.println(totalRows); // total rows

        Row rowCells = sheetname.getRow(0); // capture logical row, total cells

        int totalCols = rowCells.getLastCellNum();
        System.out.println(totalCols);

        DataFormatter format = new DataFormatter(); // whatevr we get data we format it get fomatted

        String Navamita[][] = new String[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                Navamita[i - 1][j] = format.formatCellValue(sheetname.getRow(i).getCell(j));
                System.out.println(Navamita[i - 1][j]);
            }
        }

        return Navamita;
    }
}