package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class DataProviderUtil {
    @DataProvider(name = "jsonData")
    public static Object[][] jsonData(String FilePath) throws IOException {
        String jsonContent = new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir"), FilePath)));

        List<HashMap<String, String>> users = new Gson().fromJson(
                jsonContent, new TypeToken<List<HashMap<String, String>>>() {}.getType());

        Object[][] data = new Object[users.size()][1];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i);
        }
        return data;
    }
}
