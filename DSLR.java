public class DSLR extends Equipment {

    public DSLR(String id, String name, double dailyRate, String status) {
        super(id, name, dailyRate, status);
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + 200;
    }
}