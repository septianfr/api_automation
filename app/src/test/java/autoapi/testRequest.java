package autoapi;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class testRequest {

/*  @Test
    public void getUsers(){
        RestAssured
        .given().when()
        .get("https://reqres.in/api/users?page=2")
        .then()
        .log().all()
        .assertThat().statusCode(200)
        .assertThat().body("page", Matchers.equalTo(2))
        .assertThat().body("per_page", Matchers.equalTo(6));
    }*/

    @Test
    public void testCasePositive(){

        String valueName = "Jayjay";
        String valueJob = "QA";

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("x-api-key", "reqres-free-v1")
            .body(bodyObj.toString())
            .when()
            .post("https://reqres.in/api/users")
            .then().log().all()
            .assertThat().statusCode(201);
    }

 /*   @Test
    public void testCaseNegative(){

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("name", 12345);
        bodyObj.put("job", "Product Manager");

        RestAssured.given()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("x-api-key", "reqres-free-v1")
            .body(bodyObj.toString())
            .when()
            .post("https://reqres.in/api/users")
            .then().log().all()
            .assertThat().statusCode(201);
    }*/

    @Test
    public void getUsersTestCaseNegative(){
        RestAssured.given()
        .header("Content-Type", "application/json")
        .header("Accept", "application/json")
        .header("x-api-key", "reqres-free-v1")
        .when()
        .get("https://reqres.in/api/users/99999")
        .then()
        .log().all()
        .assertThat().statusCode(404);
        //.assertThat().body("page", Matchers.equalTo(999999));
    }

    @Test
    public void testCaseBoundary(){

        String valueName = "";
        String valueJob = "QA";

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("x-api-key", "reqres-free-v1")
            .body(bodyObj.toString())
            .when()
            .post("https://reqres.in/api/users")
            .then().log().all()
            .assertThat().statusCode(201);
    }
}
