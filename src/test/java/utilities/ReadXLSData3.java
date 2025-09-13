package utilities;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadXLSData3 {

    public static void main(String[] args) throws IOException {

        ReadXLSData3 read = new ReadXLSData3();

        read.getData("LoginTest");

    }

    @DataProvider(name = "hi")
    public String[][] getData(String Excelsheetname) throws IOException {

        File f = new File(System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx");

        FileInputStream fis = new FileInputStream(f);

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sheetname = wb.getSheet(Excelsheetname);

        int totalRows = sheetname.getLastRowNum();
        System.out.println(totalRows);

        Row rowCells = sheetname.getRow(0);

        int totalCols = rowCells.getLastCellNum();
        System.out.println(totalCols);

        DataFormatter format = new DataFormatter();

        String navamita[][] = new String[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                navamita[i - 1][j] = format.formatCellValue(sheetname.getRow(i).getCell(j));
                System.out.println(navamita[i - 1][j]);
            }
        }
        return navamita;


    }
}
