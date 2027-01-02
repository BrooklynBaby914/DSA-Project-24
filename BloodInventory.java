import java.util.HashMap;

public class BloodInventory {

    HashMap<String, Integer> stock = new HashMap<>();

    BloodInventory() {
        stock.put("A+", 10);
        stock.put("A-", 5);
        stock.put("B+", 8);
        stock.put("B-", 4);
        stock.put("AB+", 6);
        stock.put("AB-", 3);
        stock.put("O+", 12);
        stock.put("O-", 5);
    }

    void addStock(String group, int units) {

        stock.put(group, stock.getOrDefault(group, 0) + units);

        System.out.println("Blood stock updated!");
    }

    void displayStock() {

        System.out.println("\n--- BLOOD INVENTORY ---");

        for (String group : stock.keySet()) {
            System.out.println(group + " : " + stock.get(group) + " units");
        }
    }

    boolean checkAvailability(String group, int units) {

        return stock.getOrDefault(group, 0) >= units;
    }

    void issueBlood(String group, int units) {

        if (checkAvailability(group, units)) {

            stock.put(group, stock.get(group) - units);

            System.out.println("Blood issued successfully!");
        }
        else {
            System.out.println("Insufficient stock!");
        }
    }
}