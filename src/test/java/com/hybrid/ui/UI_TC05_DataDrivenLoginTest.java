package com.hybrid.ui;

import com.hybrid.base.BaseTest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hybrid.base.BaseTest;
import com.hybrid.pages.SauceLoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class UI_TC05_DataDrivenLoginTest extends BaseTest {

    @DataProvider(name="loginData")
    public Object[][] getLoginData() throws IOException{
        File file=new File("src/test/resources/testdata/loginData.json");
        ObjectMapper mapper=new ObjectMapper();
        List<Map<String, String>> dataList = mapper.readValue(
                file, new TypeReference<List<Map<String, String>>>() {}
        );
        Object[][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i);
        }
        return data;
    }
    @Test(dataProvider = "loginData",description = "UI-TC09: Data-driven login validation from external JSON")
    public void testDataDrivenLogin(Map<String, String> testData) {
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.login(testData.get("username"), testData.get("password"));
        if ("success".equals(testData.get("expectedType"))) {
            Assert.assertTrue(driver.getCurrentUrl().contains(testData.get("expectedValue")),
                    "Valid user should land on Inventory page!");
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains(testData.get("expectedValue")),
                    "Error message mismatch for user: " + testData.get("username"));
        }
    }
}
