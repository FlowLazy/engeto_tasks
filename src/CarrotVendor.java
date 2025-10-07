import java.time.LocalDate;

public class CarrotVendor {

    private String name;
    private LocalDate birthDate;
    private int numberOfContracts;
    private double weightSold;
    private boolean isSenior;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public int getNumberOfContracts() {
        return numberOfContracts;
    }

    public void setNumberOfContracts(int numberOfContracts) {
        this.numberOfContracts = numberOfContracts;
    }

    public double getWeightSold() {
        return weightSold;
    }

    public void setWeightSold(double weightSold) {
        this.weightSold = weightSold;
    }

    public boolean isSenior() {
        return isSenior;
    }

    public void setSenior(boolean senior) {
        isSenior = senior;
    }
}
