public class CountCharactersPractice {
    public static void countCharacters() {

        String text = "QA Automation Engineer";

        // remove spaces
        String updatedText = text.replace(" ", "");

        // count all characters
        int charactersCount = updatedText.length();

        System.out.println("Original text: " + text);

        System.out.println("Character count without spaces: " + charactersCount);
    }

    public static void countSpecificCharacter() {

        String text = "Automation";

        char targetCharacter = 'o';

        int count = 0;

        // loop through each character
        for (int i = 0; i < text.length(); i++) {

            // compare current character
            if (text.charAt(i) == targetCharacter) {

                count++;
            }
        }

        System.out.println("Character '" + targetCharacter + "' appears " + count + " times");
    }

    public static void main(String[] args) {

        countCharacters();
        countSpecificCharacter();
    }
}
