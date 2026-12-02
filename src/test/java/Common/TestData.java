package Common;

import com.github.javafaker.Faker;

// In this class it's where I'll be setting test data and generating the fake and random test data to use for my APIs

public class TestData {

    private static final Faker faker = new Faker();

    public static String generateFirstName() {
        return faker.name().firstName();
    }

    public static String generateLastName() {
        return faker.name().lastName();
    }

    public static String generateEmail() {
        return faker.internet().emailAddress();
    }

    public static String generatePassword() {
        return faker.internet().password(8, 16, true, true);
    }

    public static String groupID = "99c545ce-aed3-4977-9d4b-0eb6adfec45e";

    public static String adminUsername = "playtest@gmail.com";
    public static String adminPassword = "1234567!";

}
