class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void showPerson(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}

class Employee extends Person{
    int empID;

    Employee(String name, int age, int empID){
        super(name, age);
        this.empID = empID;
    }

    void showEmployee(){
        showPerson();
        System.out.println("Employee ID: "+empID);
    }
}

public class superman {
    public static void main(String[] args) {
        Employee n = new Employee("Aditya Jha", 20, 007);
        n.showEmployee();
    }
}
