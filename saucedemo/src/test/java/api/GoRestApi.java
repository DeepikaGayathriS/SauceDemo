package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class GoRestApi {
    private static final String BASE_URL = "https://gorest.co.in/public/v2";
    private static final String TOKEN = "bfa62400db480548a1ed59340a4fdfd5b402568e193a9ec9db382953f31fb0ee"; // Put your API token here

    public static Response createUser(String name, String email, String gender, String status) {
        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("email", email);
        body.put("gender", gender);
        body.put("status", status);

        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + TOKEN)
                .header("Content-Type", "application/json")
                .body(body)
                .post("/users");
    }

    public static Response getUser(int userId) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + TOKEN)
                .get("/users/" + userId);
    }

    public static Response updateUser(int userId, String name, String status) {
        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("status", status);

        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + TOKEN)
                .header("Content-Type", "application/json")
                .body(body)
                .put("/users/" + userId);
    }
}