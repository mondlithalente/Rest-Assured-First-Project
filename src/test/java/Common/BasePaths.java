package Common;


//since we're using a framework now, this is where we declare our commons things that we will utilize
// And here are the Base URLs and API EndPoints
public class BasePaths {

    public static String BaseURL ="https://www.ndosiautomation.co.za/APIDEV";
    public static String REGISTER_PATH = "/register";
    public static String LOGIN_PATH = "/login";
    public static String GETUSER_PATH ="/profile";
    public static String APPROVE_USER_PATH="/admin/users/{userId}/approve";
}
