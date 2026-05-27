public class LoopsPractice {
    /*   1. for loop - Best when you know exact number of iterations. */
    public static void printEquals() {

        for (int i = 0; i < 5; i++) {

            System.out.print("=");

        }
    }

    /* 2. while loop- Runs while condition is true.  */
    public static void printNumbers() {

        int i = 0;

        while (i < 5) {

            System.out.println("\nCurrent number is: " + i);

            i++;
        }
    }

    /* 3. do while loop - Runs AT LEAST once. Very important difference. */
    public static  void printNumbersUpToFive(){
        int i = 0;

        do {
            System.out.println(i);
            i++;
        }
        while (i < 5);
    }

    /* pseudo code :
    1. assign a variable  int i;
    2. print value from 0 to 5,  start from zero i = 0; up to 5, i < 5 Loop continues while i is less than 5
    3. Increment i by 1 after each iteration, i ++ means i = i + 1.
    Example: we start from zero i = 0 -->  first print is 0
    next   0 + 1 -> i = 1 -->  second print 1
    next we know now i =1 ->  1+1 -> i becomes 2-->  third print 2
    next we know i is now equals 2 ( i = 2)-> 2+1 = 3 , now i =3--> fourth print 3
    next we know i is now equals 3 (i=3)-> 3+1 = 4  i = 4 -->  last fifth print 4
    loop ends because we said in the code do not iterate more than 5 times
    */
    public  static  void main(String[]args){
        LoopsPractice.printEquals();
        LoopsPractice.printNumbers();
        LoopsPractice.printNumbersUpToFive();
    }
}
