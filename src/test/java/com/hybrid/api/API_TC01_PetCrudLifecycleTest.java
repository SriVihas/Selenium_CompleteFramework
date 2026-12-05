package com.hybrid.api;

import com.hybrid.endpoints.PetEndpoints;
import com.hybrid.pojo.Category;
import com.hybrid.pojo.Pet;
import com.hybrid.pojo.Tag;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class API_TC01_PetCrudLifecycleTest {
    private long petId;
    private Pet petPayload;
    @BeforeClass
    public void setupTestData() {
        petId = System.currentTimeMillis(); // Unique ID per run
        Category category = new Category(1, "Dogs");
        List<String> photoUrls = Arrays.asList("https://example.com/snoop1.jpg");
        List<Tag> tags = Arrays.asList(new Tag(101, "friendly"), new Tag(102, "trained"));

        petPayload = new Pet(petId, "Snoop", category, photoUrls, tags, "available");
    }

    @Test(priority = 1, description = "API-TC01: Create Pet and validate against JSON Schema")
    public void test01_CreatePetAndValidateSchema() {
        Response response= PetEndpoints.createPet(petPayload);
        response.then().statusCode(200).body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/pet-schema.json"));
        Assert.assertEquals(response.jsonPath().getLong("id"),petId);
    }
    @Test(priority = 2, description = "API-TC02: Get Pet by ID and Deserialize into POJO")
    public void test02_GetPetAndDeserialize() {
        Response response = PetEndpoints.getPet(petId);
        //response.then().statuscode(200)
        Assert.assertEquals(response.getStatusCode(), 200);
        Pet fetchedPet=response.as(Pet.class);
        Assert.assertEquals(fetchedPet.getId(),petId);
        Assert.assertEquals(fetchedPet.getName(), "Snoop");
        Assert.assertEquals(fetchedPet.getCategory().getName(), "Dogs");
        Assert.assertEquals(fetchedPet.getTags().get(0).getName(), "friendly");
        Assert.assertEquals(fetchedPet.getPhotoUrls().get(0), "https://example.com/snoop1.jpg");
    }
    @Test(priority = 3, description = "API-TC03: Update Pet status via PUT")
    public void test03_UpdatePet() {
        petPayload.setName("Snoop Dogg");
        petPayload.setStatus("sold");
        Response response = PetEndpoints.updatePet(petPayload);
        Assert.assertEquals(response.getStatusCode(), 200);
        Pet updatedPet=response.as(Pet.class);
        Assert.assertEquals(updatedPet.getName(), "Snoop Dogg");
        Assert.assertEquals(updatedPet.getStatus(), "sold");
    }
    @Test(priority = 4, description = "API-TC04: Delete Pet and verify 404 Not Found")
    public void test04_DeletePetAndVerifyNotFound() {
        Response deleteResponse = PetEndpoints.deletePet(petId);
        Assert.assertEquals(deleteResponse.getStatusCode(), 200);
        Response getAfterDelete = PetEndpoints.getPet(petId);
        Assert.assertEquals(getAfterDelete.getStatusCode(), 404,
                "Deleted pet should return 404 Not Found!");
    }

}
