public class DonorLinkedList {

    Donor head;

    void addDonor(int id, String name, String group, String phone) {

        Donor newDonor = new Donor(id, name, group, phone);

        if (head == null) {
            head = newDonor;
        }
        else {
            Donor temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newDonor;
        }

        System.out.println("Donor added successfully!");
    }

    void displayDonors() {

        if (head == null) {
            System.out.println("No donors registered.");
            return;
        }

        Donor temp = head;

        while (temp != null) {
            System.out.println("--------------------");
            System.out.println("ID: " + temp.donorId);
            System.out.println("Name: " + temp.name);
            System.out.println("Blood Group: " + temp.bloodGroup);
            System.out.println("Phone: " + temp.phone);

            temp = temp.next;
        }
    }
}