package com.hybrid.endpoints;

import com.hybrid.config.ApiSpecFactory;
import com.hybrid.config.Routes;
import com.hybrid.pojo.Order;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class StoreEndpoints {
    public static Response getInventory() {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .when()
                .get(Routes.GET_INVENTORY);
    }

    public static Response placeOrder(Order payload) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .body(payload)
                .when()
                .post(Routes.PLACE_ORDER);
    }

    public static Response getOrder(long orderId) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .pathParam("orderId", orderId)
                .when()
                .get(Routes.GET_ORDER);
    }

    public static Response deleteOrder(long orderId) {
        return given()
                .spec(ApiSpecFactory.getPetStoreRequestSpec())
                .pathParam("orderId", orderId)
                .when()
                .delete(Routes.DELETE_ORDER);
    }
}
