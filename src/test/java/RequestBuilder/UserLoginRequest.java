package RequestBuilder;

import PayloadBuilder.UserLoginPayload;
import io.restassured.RestAssured;
import io.restassured.response.Response;


import static Common.BasePaths.*;
import static Common.TestData.adminUsername;
import static Common.TestData.adminPassword;
import static PayloadBuilder.UserLoginPayload.userLoginPayload;

public class UserLoginRequest {

    private static String adminToken;

    public static Response AdminUserLogin() {

        String username = adminUsername;
        String password = adminPassword;

        Response response = RestAssured.given()
                .log().all()
                .baseUri(BaseURL)
                .basePath(LOGIN_PATH)
                .header("Content-Type", "application/json")
                .body(userLoginPayload(username, password))
                .post()
                .then()
                .log().all()
                .extract().response();

        adminToken = response.jsonPath().getString("data.token");
        return response;
    }

    public static String getAdminToken() {
        return adminToken;
    }

    public static Response getUserProfile() {

        Response response = RestAssured.given()
                .log().all()
                .baseUri(BaseURL)
                .basePath(GETUSER_PATH)
                .header("Authorization", "Bearer " + adminToken)
                .get()
                .then()
                .log().all()
                .extract()
                .response();

        return response;
    }

    public static Response approveUser(String userId) {

        String approvePath = APPROVE_USER_PATH.replace("{userId}",userId);

        Response response = RestAssured.given()
                .log().all()
                .baseUri(BaseURL)
                .basePath(approvePath)
                .header("Authorization", "Bearer " + adminToken)
                .put()
                .then()
                .log().all()
                .extract().response();


        return response;
    }
}
