public class Mirrorless extends Equipment {

    public Mirrorless(String id, String name, double dailyRate, String status) {
        super(id, name, dailyRate, status);
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + 100;
    }
}