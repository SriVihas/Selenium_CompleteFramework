package com.hybrid.api;

import com.hybrid.endpoints.PetEndpoints;
import com.hybrid.pojo.Category;
import com.hybrid.pojo.Pet;
import com.hybrid.pojo.Tag;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class API_TC04_PetUpdationTest {
    private long petId;
    private Pet petPayload;
    Pet newPet;
    @BeforeClass
    public void setupTestData() {
        petId = System.currentTimeMillis(); // Unique ID per run
        Category category = new Category(1, "Dogs");
        List<String> photoUrls = Arrays.asList("https://example.com/snoop1.jpg");
        List<Tag> tags = Arrays.asList(new Tag(101, "friendly"), new Tag(102, "trained"));

        petPayload = new Pet(petId, "Snoop", category, photoUrls, tags, "available");

        Response response = PetEndpoints.createPet(petPayload);
         newPet = response.as(Pet.class);
    }
    @Test(priority = 10, description = "API-TC04: Update Pet status from available to pending PUT")
    public void test03a_UpdatePet() {
        newPet.setStatus("pending");
        Response response = PetEndpoints.updatePet(newPet);
        Assert.assertEquals(response.getStatusCode(), 200);

        Response response1=PetEndpoints.getPet(petId);
        Pet getPet=response1.as(Pet.class);
        Assert.assertEquals(getPet.getStatus(),"pending");
    }
    @Test(priority = 101)
    public void test03b_getPetByPending() {
        Response response=PetEndpoints.findPetsByStatus("pending");
        JsonPath jp=response.jsonPath();
       Long ids=jp.getLong("find{it.id=="+petId+"}.id");
       Assert.assertNotNull(ids);
    }
    @Test(priority = 3, description = "API-TC10: Verify 404 error payload for non-existent Pet ID")
    public void test03c_GetInvalidPetReturns404() {
        Response response = PetEndpoints.getPet(9999999999999L);
        Assert.assertEquals(response.getStatusCode(), 404);
        Assert.assertEquals(response.jsonPath().getString("message"), "Pet not found");
    }
    @AfterClass
    public void cleanupTestPet() {
        PetEndpoints.deletePet(petId);
    }
}
