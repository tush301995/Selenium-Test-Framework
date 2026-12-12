
package com.pro.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.testng.annotations.DataProvider;

public class DataProviders {

    private static final String FILE_PATH =
            System.getProperty("user.dir") + "/src/main/resources/TestData.xlsx";

    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() throws FileNotFoundException, IOException {
        return getSheetData("validLoginData");
    }
    
    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() throws FileNotFoundException, IOException {
        return getSheetData("invalidLoginData");
    }

    private static Object[][] getSheetData(String sheetName) throws FileNotFoundException, IOException
    {
        List<String[]> sheetData =
                ExcelReaderUtility.getSheetData(FILE_PATH, sheetName);

        Object[][] data = new Object[sheetData.size()][];

        for(int i = 0; i < sheetData.size(); i++)
        {
            data[i] = sheetData.get(i);
        }

        return data;
    }
}
