public class Donor {
    int donorId;
    String name;
    String bloodGroup;
    String phone;

    Donor next;

    Donor(int donorId, String name, String bloodGroup, String phone) {
        this.donorId = donorId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.next = null;
    }
}