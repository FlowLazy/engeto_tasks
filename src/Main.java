import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        CarrotVendor vendor1 = new CarrotVendor();
        CarrotVendor vendor2 = new CarrotVendor();

        vendor1.setName("Jazz Jackrabbit");
        vendor1.setBirthDate(LocalDate.of(1994, 8, 1));
        vendor1.setNumberOfContracts(1);
        vendor1.setWeightSold(1.11);
        vendor1.setSenior(false);

        vendor2.setName("Jára Cimrman");
        vendor2.setBirthDate(LocalDate.of(1853, 7, 28));
        vendor2.setNumberOfContracts(999);
        vendor2.setWeightSold(666.66);
        vendor2.setSenior(true);

        System.out.println("Jméno: " + vendor1.getName());
        System.out.println("Jméno: " + vendor2.getName());

    }
}