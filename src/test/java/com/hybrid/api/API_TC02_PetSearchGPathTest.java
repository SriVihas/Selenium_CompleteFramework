package com.hybrid.api;

import com.hybrid.endpoints.PetEndpoints;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.Matchers.lessThan;

public class API_TC02_PetSearchGPathTest {
    @Test(description = "API-TC05: Search available pets and validate response time & GPath filtering")
    public void testFindAvailablePetsWithGPath() {
        Response response = PetEndpoints.findPetsByStatus("available");
        response.then()
                .statusCode(200)
                .time(lessThan(5000L));
        JsonPath jp=response.jsonPath();
        List<Long> allIds = jp.getList("id");
        Assert.assertTrue(allIds.size() > 0, "Available pets list should not be empty!");
        List<String> nonAvailable=jp.getList("findAll{it.status!='available'}.status");
        Assert.assertTrue(nonAvailable.isEmpty());
    }
}
