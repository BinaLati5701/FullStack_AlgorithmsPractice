public class ReadingSimpleCodePractice {
    public static void simpleIfStatement() {

        int age = 20;

        if (age >= 18) {

            System.out.println("Person is adult");
        }
    }

    public static void simpleLoop() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Current number is: " + i);
        }
    }

    public static void simpleArray() {

        String[] fruits = {"Apple", "Banana", "Orange"};

        for (String fruit : fruits) {

            System.out.println(fruit);
        }
    }

    public static void simpleMethod() {

        printMessage();
    }

    public static void printMessage() {

        System.out.println("Methods can call other methods");
    }

    public static void simpleValidation() {

        String password = "Java123";

        if (password.length() >= 8) {

            System.out.println("Password length is valid");

        } else {

            System.out.println("Password is too short");
        }
    }

    public static void main(String[] args) {

        simpleIfStatement();
        simpleLoop();
        simpleArray();
        simpleMethod();
        simpleValidation();
    }
}
