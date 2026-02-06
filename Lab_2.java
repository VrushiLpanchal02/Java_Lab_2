import java.util.ArrayList;
import java.util.Arrays;

public class Lab_2 {
    public static void main(String[] args) {

        // Lab 2 – COMP1008 Programming Fundamentals
        // Topic: Arrays & ArrayLists
        // Name: Vrushil Panchal

        // ================================================
        // STEP 1: Create an array of grocery items (String)
        // Add at least 6 items to the array
        // ================================================
        String[] groceries = {
                "Milk",
                "Eggs",
                "Bread",
                "Apple",
                "Orange",
                "Onion"
        };

        // ================================================
        // STEP 2: Print the array using Arrays.toString()
        // ================================================
        System.out.println("Grocery Array:");
        System.out.println(Arrays.toString(groceries));

        // ================================================
        // STEP 3: Transfer all array items into an ArrayList
        // Use a loop to add each item
        // ================================================
        ArrayList<String> groceryList = new ArrayList<>();

        for (int i = 0; i < groceries.length; i++) {
            groceryList.add(groceries[i]);
        }

        // ================================================
        // STEP 4: Modify the ArrayList
        // Add two new items
        // Remove one item by name or index
        // Print the updated ArrayList
        // ================================================
        groceryList.add("Ice Cream");
        groceryList.add("Butter");

        // Remove item by name
        groceryList.remove("Eggs");

        System.out.println("\nUpdated Grocery List:");
        System.out.println(groceryList);

        // ================================================
        // STEP 5: Count how many items start with a vowel
        // Hint: vowels = a, e, i, o, u
        // ================================================
        int vowelCount = 0;

        for (String item : groceryList) {
            String lowerItem = item.toLowerCase();
            if (lowerItem.startsWith("a") ||
                lowerItem.startsWith("e") ||
                lowerItem.startsWith("i") ||
                lowerItem.startsWith("o") ||
                lowerItem.startsWith("u")) {
                vowelCount++;
            }
        }

        // ================================================
        // STEP 6: Print the final results
        // ================================================
        System.out.println("\nNumber of items starting with a vowel: " + vowelCount);
    }
}
