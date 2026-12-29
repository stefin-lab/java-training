import java.util.ArrayList;

public class javacollection3 {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Bread");
        shoppingList.add("Eggs");
        shoppingList.add("Apples");
        shoppingList.add("Rice");

        System.out.println("Shopping list:");
        System.out.println(shoppingList);

        shoppingList.set(1, "Whole wheat bread");
        System.out.println("Updated second item: " + shoppingList.get(1));

        if (shoppingList.size() >= 5) {
            System.out.println("The fifth element exists: " + shoppingList.get(4));
        } else {
            System.out.println("The fifth element does not exist.");
        }

        shoppingList.remove(3);
        System.out.println("Final shopping list:");
        System.out.println(shoppingList);
    }
}
