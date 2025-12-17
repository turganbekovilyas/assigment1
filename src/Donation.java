public class Donation {
    private int amount;
    private Donor donor;
    private Charity charity;

    public Donation(int amount, Donor donor, Charity charity) {
        this.amount = amount;
        this.donor = donor;
        this.charity = charity;
    }

    public int getAmount() {
        return amount;
    }
}
