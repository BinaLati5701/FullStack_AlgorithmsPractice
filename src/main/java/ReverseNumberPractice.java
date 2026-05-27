public class ReverseNumberPractice {
    public static void reverseNumber() {

        int number = 12345;

        int reversedNumber = 0;

        // loop runs until number becomes 0
        while (number != 0) {

            // get last digit
            int digit = number % 10;

            // build reversed number
            reversedNumber = reversedNumber * 10 + digit;

            // remove last digit from original number
            number = number / 10;
        }

        System.out.println("Reversed number is: " + reversedNumber);
    }

    public static void main(String[] args) {

        reverseNumber();
    }
}
