import java.util.Scanner;

public class LifeLink {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DonorLinkedList donors = new DonorLinkedList();
        BloodInventory inventory = new BloodInventory();
        RequestManager manager = new RequestManager();

        int choice;
        int requestId = 1;

        do {

            System.out.println("\n===== LIFELINK =====");
            System.out.println("1. Register Donor");
            System.out.println("2. View Donors");
            System.out.println("3. View Blood Inventory");
            System.out.println("4. Add Blood Stock");
            System.out.println("5. Register Blood Request");
            System.out.println("6. Process Blood Request");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Donor ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Blood Group: ");
                    String group = sc.nextLine().toUpperCase();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    donors.addDonor(id, name, group, phone);
                    break;

                case 2:
                    donors.displayDonors();
                    break;

                case 3:
                    inventory.displayStock();
                    break;

                case 4:
                    System.out.print("Blood Group: ");
                    String bg = sc.nextLine().toUpperCase();

                    System.out.print("Units: ");
                    int units = sc.nextInt();

                    inventory.addStock(bg, units);
                    break;

                case 5:
                    System.out.print("Patient Name: ");
                    String patient = sc.nextLine();

                    System.out.print("Blood Group: ");
                    String blood = sc.nextLine().toUpperCase();

                    System.out.print("Units Required: ");
                    int required = sc.nextInt();

                    System.out.print("Priority (1-3): ");
                    int priority = sc.nextInt();

                    manager.addRequest(
                        new BloodRequest(
                            requestId++, patient,
                            blood, required, priority
                        )
                    );
                    break;

                case 6:
                    manager.processRequest(inventory);
                    break;

                case 0:
                    System.out.println("Exiting LifeLink...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}