public class ReverseStringPractice {
    public static void reverseString() {

        String word = "Automation";

        String reversedWord = "";

        // start from last character
        for (int i = word.length() - 1; i >= 0; i--) {

            // add each character into reversed string
            reversedWord = reversedWord + word.charAt(i);
        }

        System.out.println("Original word: " + word);

        System.out.println("Reversed word: " + reversedWord);
    }

    public static void main(String[] args) {

        reverseString();
    }
}
