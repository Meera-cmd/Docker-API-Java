import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTests {

    // Setup base URI for all tests
    static {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    // 1. Test GET list users
    @Test
    public void testGetUsers() {
        given()
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("data", hasSize(greaterThan(0)));
    }

    // 2. Test POST create user
    @Test
    public void testCreateUser() {
        given()
                .body("{\"name\": \"morpheus\", \"job\": \"leader\"}")
                .header("Content-Type", "application/json")
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("morpheus"))
                .body("job", equalTo("leader"));
    }

    // 3. Test PUT update user
    @Test
    public void testUpdateUser() {
        given()
                .body("{\"name\": \"neo\", \"job\": \"the one\"}")
                .header("Content-Type", "application/json")
                .when()
                .put("/users/2")
                .then()
                .statusCode(200)
                .body("name", equalTo("neo"))
                .body("job", equalTo("the one"));
    }

    // 4. Test GET single unknown user returns 404
    @Test
    public void testUserNotFound() {
        given()
                .when()
                .get("/users/23")
                .then()
                .statusCode(404);
    }
}