public class Base_Plus_Commission_Employee extends Commission_Employee {

    double Base;

    public double getBase() {
        return Base;
    }

    public void setBase(double base) {
        Base = base;
    }

    @Override
    public double earning() {
        return Base + super.earning();
    }

    @Override
    public void DisplayAllDetails() {
        super.DisplayAllDetails();
        DisplayAllDetails();
    }

    public void DisplayEarning() {
        System.out.println(earning());
    }
}
