import java.util.ArrayList;

public class javacollection3 {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();

        shoppingList.add("Milk");
        shoppingList.add("Bread");
        shoppingList.add("Eggs");
        shoppingList.add("Butter");
        shoppingList.add("Apples");

        System.out.println("Initial Shopping List: " + shoppingList);

        shoppingList.set(1, "Whole Wheat Bread");
        System.out.println("After updating 2nd item: " + shoppingList);

        if (shoppingList.size() >= 5) {
            System.out.println("5th element exists: " + shoppingList.get(4));
        } else {
            System.out.println("5th element does not exist.");
        }

        if (shoppingList.size() >= 4) {
            String removedItem = shoppingList.remove(3);
            System.out.println("Deleted 4th element: " + removedItem);
        }

        System.out.println("Final Shopping List: " + shoppingList);
    }
}
