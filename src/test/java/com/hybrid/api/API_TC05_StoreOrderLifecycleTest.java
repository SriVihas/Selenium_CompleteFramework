package com.hybrid.api;

import com.hybrid.endpoints.StoreEndpoints;
import com.hybrid.pojo.Order;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.concurrent.ThreadLocalRandom;

public class API_TC05_StoreOrderLifecycleTest {
    private long orderId;
    private Order orderPayload;

    @BeforeClass
    public void setupOrderData() {
        orderId = ThreadLocalRandom.current().nextInt(1000, 99999);
        orderPayload = new Order(
                orderId,
                9876543210L,
                2,
                "2026-12-15T10:00:00.000Z",
                "placed",
                true
        );
    }
    @Test(priority = 1, description = "API-TC11: Verify Store Inventory returns status counts")
    public void test01_GetStoreInventory() {
        Response response = StoreEndpoints.getInventory();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getMap("$").size() > 0,
                "Inventory map should not be empty!");
    }
    @Test(priority = 2, description = "API-TC12: Place a new Store Order using Order POJO")
    public void test02_PlaceOrder() {
        Response response = StoreEndpoints.placeOrder(orderPayload);
        Assert.assertEquals(response.getStatusCode(), 200);

        Order createdOrder = response.as(Order.class);
        Assert.assertEquals(createdOrder.getId(), orderId);
        Assert.assertEquals(createdOrder.getStatus(), "placed");
        Assert.assertTrue(createdOrder.isComplete());
    }
}
