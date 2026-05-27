public class StringPractice {
    public static void printName() {
        System.out.println("Erika");

    }
    public static void printCity() {
        System.out.println("Houston");
    }

    public static void stringConcatenation(){
        String flower1 = "Rose";
        String flower2 = "Lilly";
        String flowers = flower1+flower2;
        String method = "string";
        String name = "Concatenation";
        String camelCaseMethodName = method+name;
        String folder =  "Automation";
        String practice = "Practice";
        String folderNameAndClassName = folder+practice;
        System.out.print("I am concatenating two strings "  +  flower1  + " and " + flower2  + " into Pascal Case : " + flowers);
        System.out.println("\n I am printing first string  into lower case and expect all letters to be small: " + flower1.toLowerCase());
        System.out.println("\n I am printing first string  into upper case and expect all letters to be capital: " + flower1.toUpperCase());
        System.out.println("\n I have learned that method names in Java start with small letter and next word starts with Capital Letter : " + camelCaseMethodName );
        System.out.println("\n I am starting new line by typing in the beginning of a string back slash then small letter 'n'");
        System.out.println("\n method and variable names in Java usually use camelCase: " + camelCaseMethodName);
        System.out.println("\nI have learned that computer is not a human and does not understand human language. " +
                "\nWhen I create a project, class, or folder, I usually combine words using PascalCase naming convention, " +
                "\nbecause computer understands structured instructions and naming conventions: " + folderNameAndClassName);
    }
}
