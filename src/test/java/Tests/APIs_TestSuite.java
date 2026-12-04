package Tests;

import RequestBuilder.RegisterUserRequest;
import RequestBuilder.UserLoginRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static RequestBuilder.RegisterUserRequest.getRegisteredUserId;
import static RequestBuilder.UserLoginRequest.getAdminToken;


// This is the final part of the architecture where we now build and run our test (Like pressing send on Postman)
public class APIs_TestSuite {

    @Test
    public void testRegisterUserApi(){

        // here were creating a response variable and assign it to the request we build, more like
        // attaching the request instruction
        Response response = RegisterUserRequest.registerUser();


        // Assessions are our actual tests
        Assert.assertEquals(response.getStatusCode(), 201, "Status code must be 201, for a successfully registered user.");

        Assert.assertNotNull(getRegisteredUserId(),"The user Id must not be null");
        System.out.println("This is the taken user id " + getRegisteredUserId());
    }

    @Test(priority = 1)
    public void testAdminLogin(){

        Response response = UserLoginRequest.AdminUserLogin();

        Assert.assertEquals(response.getStatusCode(), 200,"Status code must be 200, for a successful user login");
        Assert.assertNotNull(getAdminToken(),"The admin token must not be null");

    }

    @Test(priority = 2)
    public void testAdminApproveUser(){

        String userId = getRegisteredUserId();

        Response response = UserLoginRequest.approveUser(userId);

        Assert.assertEquals(response.getStatusCode(),200,"status code must be 200 for successful user approval ");
    }

    @Test(priority = 3)
    public void testGetUserProfile(){

        Response response = UserLoginRequest.getUserProfile();

        Assert.assertNotNull(getAdminToken(),"The admin token must not be null");
        Assert.assertEquals(response.getStatusCode(),200,"Status should be 200 to successfully retrieve the user profile");
        Assert.assertEquals(response.jsonPath().getString("data.FirstName"),"PlayTest","The admin's name must be PlayTest");
    }
}
