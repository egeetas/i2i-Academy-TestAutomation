package api;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

class ApiTest {
    @BeforeAll
    static void configureApi() {
        io.restassured.RestAssured.baseURI = System.getProperty("api.baseUrl", "http://localhost:8080");
    }

    @Test
    void getHealthReturnsServiceStatus() {
        given()
        .when()
            .get("/api/health")
        .then()
            .statusCode(200)
            .time(lessThan(2_000L))
            .body("status", equalTo("UP"));
    }

    @Test
    void postItemCreatesMockItem() {
        given()
            .contentType("application/json")
            .body("{\"name\":\"test item\"}")
        .when()
            .post("/api/items")
        .then()
            .statusCode(201)
            .time(lessThan(2_000L))
            .body("id", equalTo(1))
            .body("name", equalTo("test item"));
    }
}
