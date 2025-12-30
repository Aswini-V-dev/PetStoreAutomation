package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class dataproviders {

    @DataProvider(name = "Data")
    public static String[][] getAllData() throws IOException {

        String path = System.getProperty("user.dir") + "/Testdata/Userdata.xlsx";

        XLUtility xl = new XLUtility(path);

        int rowCount = xl.getRowCount("Sheet1");
        int colCount = xl.getCellCount("Sheet1", 1);

        String[][] loginData = new String[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                loginData[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }
        return loginData;
    }
    
    @DataProvider(name = "Usernames")
    public static String[] getUsernames() throws IOException {

        String path = System.getProperty("user.dir") + "/Testdata/Userdata.xlsx";

        XLUtility xl = new XLUtility(path);

        int rowCount = xl.getRowCount("Sheet1");
        //int colCount = 1; // only username column

        String[] usernames = new String[rowCount];

        for (int i = 1; i <= rowCount; i++) {
            usernames[i - 1] = xl.getCellData("Sheet1", i, 1);
        }

        return usernames;
    }

}

