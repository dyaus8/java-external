class Student{
    String name;
    int age;
    int roll;

    void display(){
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Roll Number: " + roll);
    }
}

public class q5 {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Aditya Jha";
        s.age = 20;
        s.roll = 39;

        s.display();
    }
}
