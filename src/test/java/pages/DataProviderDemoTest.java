package pages;

import com.google.gson.Gson;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import com.google.gson.reflect.TypeToken;

public class DataProviderDemoTest {

    @DataProvider(name = "basicData")
    public Object[][] basicData() {
        return new Object[][]{{"user@yahoo.com", "password@123"}, {"user@gmail.com", "password@12"}};

    }

    @Test(dataProvider = "basicData")
    public void testFillForm(String email, String password) {
        System.out.println(email);
        System.out.println(password);
    }

    @DataProvider(name = "hashMapData")
    public Object[][] hashMapData() {
        HashMap<String, String> user1 = new HashMap<>();
        user1.put("email", "user@yahoo.com");
        user1.put("password", "password@123");

        HashMap<String, String> user2 = new HashMap<>();
        user2.put("email", "user@gmail.com");
        user2.put("password", "password@12");
        return new Object[][]{{user1}, {user2}};

    }

    @Test(dataProvider = "hashMapData")
    public void testWithHashMap(HashMap<String, String> data) {
        System.out.println(data.get("email"));
        System.out.println(data.get("password"));

    }

    @DataProvider(name = "jsonData")
    public Object[][] jsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir"),"src/main/resources/testData_TC1.json")));
        Type type = new TypeToken<List<HashMap<String, String>>>() {}.getType();
        List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);

        Object[][] table = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            table[i][0] = list.get(i);
        }
        return table;

    }

    @Test(dataProvider = "jsonData")
    public void testWithHashMap1(HashMap<String, String> data) {
        System.out.println(data.get("email"));
        System.out.println(data.get("password"));
    }
}