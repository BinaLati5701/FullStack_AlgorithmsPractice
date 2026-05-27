import java.util.ArrayList;

public class ArraysAndListPractice {
    public static void arraysPractice() {

        // array stores fixed amount of values
        int[] numbers = {10, 20, 30, 40, 50};

        // print first value
        System.out.println(numbers[0]);

        // print last value
        System.out.println(numbers[4]);

        // print array length
        System.out.println(numbers.length);

        // loop through array
        for (int i = 0; i < numbers.length; i++) {

            System.out.println(numbers[i]);
        }
    }

    public static void listsPractice() {

        // ArrayList size can grow dynamically
        ArrayList<String> cities = new ArrayList<>();

        // add values into list
        cities.add("Houston");
        cities.add("Chicago");
        cities.add("Dallas");

        // print full list
        System.out.println(cities);

        // print specific value
        System.out.println(cities.get(0));

        // remove value
        cities.remove("Chicago");

        // print list size
        System.out.println(cities.size());

        // check if value exists
        System.out.println(cities.contains("Dallas"));

        // loop through list
        for (String city : cities) {

            System.out.println(city);
        }
    }
}
