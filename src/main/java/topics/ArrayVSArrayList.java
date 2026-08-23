package topics;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayVSArrayList {

    public static int notMain(){
        String[] friendsArray = new String[4]; // need to specify a size
        String[] friendsArray2 = {"Diego", "Lucía", "Evelyn", "Kenny"}; // fixed size, hold primitives

        ArrayList<String> friendsArrayList = new ArrayList<>(); // diamond operator, no need to specify a size, hold Objects no primitives
        ArrayList<String> friendsArrayList2 = new ArrayList<>(Arrays.asList("Diego", "Lucía", "Evelyn", "Kenny")); // it's mutable, dynamic sizing

        // Getting an element
        IO.println(friendsArray2[1]);
        IO.println(friendsArrayList2.get(1));

        // Getting size
        IO.println(friendsArray2.length); // field
        IO.println(friendsArrayList2.size()); // method

        // Adding elements
        // You cannot add elements to primitive Arrays
        friendsArrayList2.add("Marycielo");
        IO.println(friendsArrayList2.get(4));

        // Setting elements
        friendsArray2[0] = "Alessandro";
        IO.println(friendsArray2[0]);
        friendsArrayList2.set(0, "Alessandro");
        IO.println(friendsArrayList2.get(0));

        // Removing elements
        // You can't do that with primitive Arrays
        friendsArrayList2.remove("Lucía");
        IO.println(friendsArrayList2.get(1));

        // Printing elements
        IO.println(friendsArray2);
        IO.println(friendsArrayList2);

        IO.println(friendsArrayList2.contains("Lucía"));
        IO.println(friendsArrayList2.contains("Alessandro"));

        return 1;
    }
}
