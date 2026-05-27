public class SimpleValidationsPractice {
    public static void validateAge() {

        int age = 20;

        if (age >= 18) {

            System.out.println("Age validation passed");

        } else {

            System.out.println("Age validation failed");
        }
    }

    public static void validatePasswordLength() {

        String password = "Java123";

        if (password.length() >= 8) {

            System.out.println("Password length is valid");

        } else {

            System.out.println("Password is too short");
        }
    }

    public static void validateEmail() {

        String email = "test@gmail.com";

        if (email.contains("@")) {

            System.out.println("Email validation passed");

        } else {

            System.out.println("Invalid email");
        }
    }

    public static void validateEmptyString() {

        String username = "";

        if (username.isEmpty()) {

            System.out.println("Username is empty");

        } else {

            System.out.println("Username is valid");
        }
    }

    public static void validateNullValue() {

        String city = null;

        if (city == null) {

            System.out.println("City value is null");

        } else {

            System.out.println("City value exists");
        }
    }

    public static void main(String[] args) {

        validateAge();
        validatePasswordLength();
        validateEmail();
        validateEmptyString();
        validateNullValue();
    }
}
