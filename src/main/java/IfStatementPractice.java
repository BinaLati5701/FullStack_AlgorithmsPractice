public class IfStatementPractice {
    /**
     * Executes the FizzBuzz algorithm from 1 to a specified limit.
     *
     * LeetCode / HackerRank practice exercise:
     * - Multiples of 3 print "Fizz"
     * - Multiples of 5 print "Buzz"
     * - Multiples of both 3 and 5 print "FizzBuzz"
     *
     * @param limit number to count to
     */
    public static void runFizzBuzz(int limit) {
        for (int i = 1; i <= limit; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
