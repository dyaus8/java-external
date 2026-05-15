interface EmployeeDetails {
    // implicitly public abstract
    void showName();
    void showDepartment();
    void showAge();
}

class Employee implements EmployeeDetails {
    String name, dept;
    int    age;

    Employee(String name, String dept, int age) {
        this.name = name;
        this.dept = dept;
        this.age  = age;
    }

    @Override
    public void showName()       { System.out.println("Name      : " + name); }

    @Override
    public void showDepartment() { System.out.println("Department: " + dept); }

    @Override
    public void showAge()        { System.out.println("Age       : " + age);  }
}

public class interfacee{
    public static void main(String[] args) {
        EmployeeDetails e = new Employee("Rohan Mehta", "IT", 32);
        e.showName();
        e.showDepartment();
        e.showAge();
    }
}
