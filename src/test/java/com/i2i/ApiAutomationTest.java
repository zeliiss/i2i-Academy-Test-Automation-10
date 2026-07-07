package com.i2i;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.Test;

public class ApiAutomationTest {

    // 1. GET İsteği Testi
    @Test
    public void testGetSingleUser() {
        given()
            .baseUri("https://jsonplaceholder.typicode.com")
            .log().all() // İsteğimizin tüm detaylarını konsola yazdırır
        .when()
            .get("/users/2")
        .then()
            .log().all() // Sunucudan gelen yanıtı konsola yazdırır
            .statusCode(200) // Başarılı (200) olmalı
            .time(lessThan(3000L)) // 3 saniyeden kısa sürmeli
            .body("id", equalTo(2))
            .body("name", equalTo("Ervin Howell")); // 2 numaralı kullanıcı Ervin olmalı
    }

    // 2. POST İsteği Testi
    @Test
    public void testCreateUser() {
        String jsonBody = "{\"title\": \"API Test\", \"body\": \"Otomasyon basarili\", \"userId\": 1}";

        given()
            .baseUri("https://jsonplaceholder.typicode.com")
            .header("Content-Type", "application/json; charset=UTF-8")
            .body(jsonBody)
            .log().all()
        .when()
            .post("/posts")
        .then()
            .log().all()
            .statusCode(201) // 201 Created dönmeli
            .body("title", equalTo("API Test"))
            .body("id", notNullValue()); // Sunucu yeni bir ID atamalı
    }
}