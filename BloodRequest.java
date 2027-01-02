public class BloodRequest {

    int requestId;
    String patientName;
    String bloodGroup;
    int units;
    int priority;

    BloodRequest(int id, String name, String group,
                 int units, int priority) {

        this.requestId = id;
        this.patientName = name;
        this.bloodGroup = group;
        this.units = units;
        this.priority = priority;
    }
}