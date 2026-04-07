enum Gender {Male, Female};

public abstract class Employee {
    String Name;
    int SSN;
    String Address;
    Gender sex;
public Employee() {

}
public Employee(String Name, int SSN, String Address, Gender sex ) {
    this.Name = Name;
    this.SSN = SSN;
    this.Address = Address;
    this.sex = sex;
}

    public void setName(String name) {
        Name = name;
    }

    public void setSSN(int SSN) {
        this.SSN = SSN;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getName() {
        return Name;
    }

    public int getSSN() {
        return SSN;
    }

    public String getAddress() {
        return Address;
    }

public abstract double earning();

    @Override
    public String toString() {
        return "Employee{" + "Name='" + Name + '\'' + ", SSN=" + SSN + ", Address='" + Address + '\'' + ", sex=" + sex + '}';
    }
}

