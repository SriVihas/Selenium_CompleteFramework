package com.hybrid.endpoints;

import com.hybrid.config.ApiSpecFactory;
import com.hybrid.config.Routes;
import com.hybrid.pojo.Pet;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetEndpoints {
 public static Response createPet(Pet payload){
     return given()
             .body(payload)
             .spec(ApiSpecFactory.getPetStoreRequestSpec())
             .when()
             .post(Routes.CREATE_PET);
 }
    public static Response getPet(long petId) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .pathParam("petId", petId)
                .when()
                .get(Routes.GET_PET);
    }
    public static Response updatePet(Pet payload) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .body(payload)
                .when()
                .put(Routes.UPDATE_PET);
    }
    public static Response findPetsByStatus(String status) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .queryParam("status", status)
                .when()
                .get(Routes.FIND_BY_STATUS);
    }public static Response deletePet(long petId) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .header("api_key", "special-key")
                .pathParam("petId", petId)
                .when()
                .delete(Routes.DELETE_PET);
    }
}
