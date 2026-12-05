package com.hybrid.api;

import com.hybrid.endpoints.PetEndpoints;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class API_TC03_GPathQueriesTest {
    @Test(description = "API-TC06: Live API GPath 'find' and 'findAll' on root JSON array")
    public void test01_LiveApiFindAndFindAll(){
        Response response= PetEndpoints.findPetsByStatus("available");
        Assert.assertEquals(response.getStatusCode(), 200);
        JsonPath jp=response.jsonPath();
        Map<String, Object> firstValidPet = jp.get("find { it.id > 0 && it.name != null }");
        Assert.assertNotNull(firstValidPet, "Should find at least one valid available pet");
        Assert.assertEquals(firstValidPet.get("status"), "available");

        // 2. 'findAll': Collect all pets with positive IDs
        List<Long> validIds = jp.getList("findAll { it.id > 0 }.id");
        Assert.assertFalse(validIds.isEmpty(), "Filtered pet IDs list should not be empty");
    }
    @Test(description = "API-TC07: Live API GPath 'min', 'max', and 'collect' on sold pets")
    public void test02_LiveApiMinMaxAndCollect() {
        Response response= PetEndpoints.findPetsByStatus("available");
        Assert.assertEquals(response.getStatusCode(), 200);
        JsonPath jp=response.jsonPath();
        long minId = ((Number) jp.get("min { it.id }.id")).longValue();
        long maxId = ((Number) jp.get("max { it.id }.id")).longValue();
        List<String> petSummaries = jp.getList("collect { it.id + ' - ' + it.status }");
    }
}
