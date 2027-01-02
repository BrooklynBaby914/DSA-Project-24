import java.util.PriorityQueue;

public class RequestManager {

    PriorityQueue<BloodRequest> requests =
        new PriorityQueue<>(
            (a, b) -> b.priority - a.priority
        );

    void addRequest(BloodRequest request) {

        requests.add(request);

        System.out.println("Request registered!");
    }

    void processRequest(BloodInventory inventory) {

        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        BloodRequest request = requests.peek();

        if (inventory.checkAvailability(
                request.bloodGroup, request.units)) {

            requests.poll();

            inventory.issueBlood(
                request.bloodGroup, request.units);

            System.out.println("Request processed for: "
                               + request.patientName);
        }
        else {
            System.out.println("Insufficient stock for highest-priority request.");
        }
    }
}