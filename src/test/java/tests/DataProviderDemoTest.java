package tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class DataProviderDemoTest {
    @DataProvider(name="BasicData")
    public Object[][] BasicData(){

        return new Object[][] {{"elsayed","test1234"}};
    }

    @Test(dataProvider = "BasicData")
    public void testBasicData(String name, String password){
        System.out.println("name: "+name);
        System.out.println("password: "+password);
    }

    @DataProvider(name = "hashBasicData")
    public Object[][] hashBasicData(){
        HashMap<String, String> user1 = new HashMap<>();
        user1.put("name", "elsayed");
        user1.put("password", "test1234");

        HashMap<String, String> user2 = new HashMap<>();
        user2.put("name", "elsayed2");
        user2.put("password", "test12342");
        return new Object[][]{{user1},{user2}};
    }

    @Test(dataProvider = "hashBasicData")
    public void testhashBasicData(HashMap<String, String> userInfo){
        System.out.println("name: "+userInfo.get("name"));
        System.out.println("password: "+userInfo.get("password"));
    }

    @DataProvider(name = "jsonData")
    public Object[][] jsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir"), "src/test/resources/testData_TC1.json")));

        List<HashMap<String, String>> users = new Gson().fromJson(
                jsonContent, new TypeToken<List<HashMap<String, String>>>() {}.getType());

        Object[][] data = new Object[users.size()][1];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i);
        }
        return data;
    }

    @Test(dataProvider = "jsonData")
    public void testhashBasicData1(HashMap<String, String> userInfo){
        System.out.println("name: "+userInfo.get("name"));
        System.out.println("password: "+userInfo.get("password"));
    }
}
