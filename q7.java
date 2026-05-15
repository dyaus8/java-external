class Box{
    int l, b, h;
    // Default Constructor
    Box(){
        l = b = h = 1;
        System.out.println("Default Constructor was Called");
    }
    // Parameterized
    Box(int len, int wid, int hi){
        l = len;
        b = wid;
        h = hi;
        System.out.println("Parameterized Constructor was Called");
    }

    // Copy
    Box(Box other){
        l = other.l;
        b = other.b;
        h = other.h;
        System.out.println("Copy Constructor Was Called");
    }

    void display(){
        System.out.println(l + " " + b + " " + h);
    }
}

public class q7 {
    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(1,2,3);
        Box b3 = new Box(b2);

        b1.display();
        b2.display();
        b3.display();
    }
}
