void main(){
    Department d1 = new Department(1, "Information System");

        Salaried_Employee s1 = new Salaried_Employee("Ammar", 500, "5th", 2000, 500,50, Gender.Male);
        d1.add_employee(s1);

        Hourly_Employee h1 = new Hourly_Employee("Ahmed", 599, "Rehab",Gender.Male, 100, 6);
        d1.add_employee(h1);

        Commission_Employee ce = new Commission_Employee("Fatma", 1200, "10th", Gender.Female, 0.25, 1500);
        d1.add_employee(ce);

        System.out.println(d1.getemployeecount());

        d1.print_basic_data();
        d1.print_employee_data();
}



