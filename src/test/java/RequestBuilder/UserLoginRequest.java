package RequestBuilder;

import PayloadBuilder.UserLoginPayload;
import io.restassured.RestAssured;
import io.restassured.response.Response;


import static Common.BasePaths.BaseURL;
import static Common.BasePaths.LOGIN_PATH;
import static Common.TestData.adminUsername;
import static Common.TestData.adminPassword;
import static PayloadBuilder.UserLoginPayload.userLoginPayload;

public class UserLoginRequest {

    private static String adminToken;

    public static Response AdminUserLogin(){

        String username = adminUsername;
        String password = adminPassword;

        Response response = RestAssured.given()
                .baseUri(BaseURL)
                .basePath(LOGIN_PATH)
                .header("Content-Type","application/json")
                .body(userLoginPayload(username,password))
                .post()
                .then()
                .log().all()
                .extract().response();

        adminToken = response.jsonPath().getString("data.token");
        return response;
    }

    public static String getAdminToken(){
        return adminToken;
    }
}
