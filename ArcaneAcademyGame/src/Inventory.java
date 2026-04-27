import java.util.*;

public class Inventory {

    private ArrayList<String> items = new ArrayList<>();

    public void addItem(String item) {
        items.add(item);
    }

    public void show() {
        System.out.println("\nINVENTORY:");
        for (String i : items) {
            System.out.println("- " + i);
        }
    }
}

