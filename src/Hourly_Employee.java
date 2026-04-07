public class Hourly_Employee extends Employee implements Displayable{
    private double hourly_rate;
    private int number_of_hours;

    public Hourly_Employee(double hourly_rate, int number_of_hours) {
        this.hourly_rate = hourly_rate;
        this.number_of_hours = number_of_hours;
    }

    public Hourly_Employee(String N, int SSN, String A, Gender sex, double hourly_rate,  int number_of_hours) {
        super(N, SSN, A, sex);
        this.hourly_rate = hourly_rate;
        this.number_of_hours = number_of_hours;
    }

    public void setHourly_rate(double hourly_rate) {
        this.hourly_rate = hourly_rate;
    }

    public void setNumber_of_hours(int number_of_hours) {
        number_of_hours = number_of_hours;
    }

    public double getHourly_rate() {
        return hourly_rate;
    }

    public int getNumber_of_hours() {
        return number_of_hours;
    }

    @Override
    public  double earning() {
        return number_of_hours * hourly_rate;
    }

    @Override
    public String toString() {
        return "Hourly_Employee{" + "hourly_rate=" + hourly_rate + ", number_of_hours=" + number_of_hours + '}';
    }

    @Override
    public void DisplayAllDetails() {
        System.out.println(super.toString());
        System.out.println(toString());
    }

    public void DisplayEarning() {
        System.out.println(earning());
    }
}
