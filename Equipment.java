public abstract class Equipment implements Rentable {
    private String id;
    private String name;
    private double dailyRate;
    private String status;

    public Equipment(String id, String name, double dailyRate, String status) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Daily Rate: " + dailyRate);
        System.out.println("Status: " + status);
    }

     public abstract double calculateFee(int days);

     
     @Override
    public void rent(int days) {
        if (status.equals("Available")) {
            status = "Rented";
        }
    }

    @Override
    public void returnItem() {
        status = "Available";
    }
}