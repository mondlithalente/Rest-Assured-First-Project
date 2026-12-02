package PayloadBuilder;

import org.json.simple.JSONObject;


// This class is a payloader builder, where we set or capture the API body as it was specified on the requirements
public class RegisterUserPayload {


    // So here is a Json object that we create, detailing everything we know about the API, we
    // will consider this when we are sending out our request
    public static JSONObject registerUserPayload(String firstName, String lastName,
                                                 String email, String password,
                                                 String confirmPassword, String groupId)
    {
        JSONObject payload = new JSONObject();
        payload.put("firstName", firstName);
        payload.put("lastName", lastName);
        payload.put("email", email);
        payload.put("password", password);
        payload.put("confirmPassword", confirmPassword);
        payload.put("groupId", groupId);

        return payload;
    }

}