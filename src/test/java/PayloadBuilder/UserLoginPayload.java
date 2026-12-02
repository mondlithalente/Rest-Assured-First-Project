package PayloadBuilder;

import org.json.simple.JSONObject;

public class UserLoginPayload {

    public static JSONObject userLoginPayload(String username, String password)

    {
        JSONObject payload = new JSONObject();
        payload.put("email",username);
        payload.put("password",password);

        return payload;

    }
}
