public class Main {
    public static void main(String[] args) {

        Donor donor1 = new Donor("Ilyas", 18);
        Donor donor2 = new Donor("Amir", 19);

        Charity charity = new Charity("Help Children");

        Donation d1 = new Donation(5000, donor1, charity);
        Donation d2 = new Donation(3000, donor2, charity);

        System.out.println(donor1.getName() + " donated " + d1.getAmount());
        System.out.println(donor2.getName() + " donated " + d2.getAmount());

        if (d1.getAmount() > d2.getAmount()) {
            System.out.println("First donation is bigger");
        } else {
            System.out.println("Second donation is bigger");
        }
    }
}
