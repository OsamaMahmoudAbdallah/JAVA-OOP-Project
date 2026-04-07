import java.util.ArrayList;

public class Department {
    int dno;
    String Dname;
    ArrayList<Employee> emplist;

    public Department() {
    }

    public Department(int dno, String dname) {
        this.dno = dno;
        this.Dname = dname;
        emplist = new ArrayList<Employee>();
    }

    public int getDno() {
        return dno;
    }

    public void setDno(int dno) {
        this.dno = dno;
    }

    public String getDname() {
        return Dname;
    }

    public void setDname(String dname) {
        this.Dname = dname;
    }
    //__________________________________________//
     public void add_employee(Employee e) {
        emplist.add(e);
     }
     public void remove_employee(Employee index) {
        emplist.remove(index);
     }
     public int getemployeecount() {
        return emplist.size();
     }

     public void print_basic_data(){
        for (int i = 0; i < emplist.size(); i++) {
            System.out.println(emplist.get(i).getSSN()+ " " + emplist.get(i).getName() + " " + " "  + emplist.get(i).sex);
        }
     }
    //__________________________________________//
    public  void print_employee_data(){
        for (int i = 0; i < emplist.size(); i++) {
            if(emplist.get(i) instanceof Salaried_Employee)
                ((Salaried_Employee) emplist.get(i)).DisplayAllDetails();
            if (emplist.get(i) instanceof Hourly_Employee)
                ((Hourly_Employee) emplist.get(i)).DisplayAllDetails();
            if (emplist.get(i) instanceof Commission_Employee)
                ((Commission_Employee) emplist.get(i)).DisplayAllDetails();

        }
    }
}
