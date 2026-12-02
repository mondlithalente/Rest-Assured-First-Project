package RequestBuilder;

import io.restassured.RestAssured;
import io.restassured.response.Response;


import static Common.TestData.generateFirstName;
import static Common.TestData.generateLastName;
import static Common.TestData.generateEmail;
import static Common.TestData.generatePassword;
import static Common.TestData.groupID;
import static Common.BasePaths.BaseURL;
import static Common.BasePaths.REGISTER_PATH;
import static PayloadBuilder.RegisterUserPayload.registerUserPayload;


// In this class in where we now build the actual request, to invoke a response
public class RegisterUserRequest {

    // This is the declaration of the registered user id that we expect to retrieve from the response
    public static String registeredUserId;


    // Then this the method we're going to detail everything about the request we're sending
    public static Response registerUser()
    {
        // assigning that faked test data so we can send it along with the requets
        String firstName = generateFirstName();
        String lastName = generateLastName();
        String email=  generateEmail();
        String password = generatePassword();
        String confirmPassword = password;


        // The crucial config of the response where we detail  everything on how we expect the response to be
        Response response = RestAssured.given()
                .baseUri(BaseURL)
                .basePath(REGISTER_PATH)
                .header("Content-Type","application/json")

                // Remember the payload we built?? Yes now we're passing all the parameters we defined while creating
                // our payload in the payload class
                .body(registerUserPayload(firstName,lastName,email,password,confirmPassword,groupID))
                //Obviously we're passing something here
                .post()
                .then()
                .log().all()
                .extract().response();


        //Okay here im just saving the id that comes from the response after registering
        registeredUserId = response.jsonPath().getString("data.id");
        return  response;
    }

    //To make an assert test on the Tests file I need to make the id visible and accessible for other classes
    public static String getRegisteredUserId(){
        return registeredUserId;
    }

}
