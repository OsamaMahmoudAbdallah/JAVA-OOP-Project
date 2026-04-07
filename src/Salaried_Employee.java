public class Salaried_Employee extends Employee implements Displayable{
    double Salary;
    double Bonus;
    double Deductions;

    public void setSalary(double salary) {
        Salary = salary;
    }

    public void setBonus(double bonus) {
        Bonus = bonus;
    }

    public void setDeductions(double deductions) {
        Deductions = deductions;
    }

    public double getSalary() {
        return Salary;
    }

    public double getBonus() {
        return Bonus;
    }

    public double getDeductions() {
        return Deductions;
    }

    public Salaried_Employee(){

    }

    public Salaried_Employee(double salary, double bonus, double deductions) {
        Salary = salary;
        Bonus = bonus;
        Deductions = deductions;
    }

    public Salaried_Employee(String Name, int SSN, String Address, double salary, double bonus, double deductions, Gender sex) {
        super(Name, SSN, Address, sex);
        this.Salary = salary;
        this.Bonus = bonus;
        this.Deductions = deductions;
    }

    @Override
    public double earning() {
        return (Salary + Bonus)- Deductions;
    }



    @Override
    public void DisplayAllDetails() {
        System.out.println(super.toString());
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Salaried_Employee{" + "Salary=" + Salary + ", Bonus=" + Bonus + ", Deductions=" + Deductions + '}';
    }

    public void DisplayEarning() {
        System.out.println(earning());
    }
}
