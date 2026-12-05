public class Equipment {

    String id;
    String name;
    double dailyRate;
    String status;

    public Equipment(String id, String name, double dailyRate) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Camera: " + name);
        System.out.println("Daily Rate: " + dailyRate);
        System.out.println("Status: " + status);
    }
}