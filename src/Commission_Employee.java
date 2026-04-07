public class Commission_Employee extends Employee implements Displayable{
    private double commission_rate;
    private double gross_sales;

    public Commission_Employee() {
    }

    public Commission_Employee(double commission_rate, double gross_sales) {
        this.commission_rate = commission_rate;
        this.gross_sales = gross_sales;
    }

    public Commission_Employee(String N, int SSN, String A, Gender sex, double commission_rate, double gross_sales) {
        super(N, SSN, A, sex);
        this.commission_rate = commission_rate;
        this.gross_sales = gross_sales;
    }

    public double getCommission_rate() {
        return commission_rate;
    }

    public void setCommission_rate(double commission_rate) {
        this.commission_rate = commission_rate;
    }

    public double getGross_sales() {
        return gross_sales;
    }

    public void setGross_sales(double gross_sales) {
        this.gross_sales = gross_sales;
    }

    @Override
    public  double earning() {
        return gross_sales *  commission_rate;
    }

    @Override
    public String toString() {
        return "Commission_Employee{" + "commission_rate=" + commission_rate + ", gross_sales=" + gross_sales + '}';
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
