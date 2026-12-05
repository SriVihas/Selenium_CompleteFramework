package com.hybrid.config;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.specification.RequestSpecification;

import java.time.Duration;

public class ApiSpecFactory {
    public static RequestSpecification getPetStoreRequestSpec() {
        RestAssuredConfig customConfig=RestAssured.config()
                .httpClient(HttpClientConfig.httpClientConfig().connectTimeout(Duration.ofSeconds(5)).readTimeout(Duration.ofSeconds(5)))
                .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
        return new RequestSpecBuilder().setBaseUri(Routes.API_BASE_URL).setConfig(customConfig).addHeader("Content-Type","application/json").addHeader("Accept","application/json").build();
    }
}
