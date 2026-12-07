import java.util.*;

// Snippet 1: Basic HashMap Example
public class Demo1 {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(1, "Anu");
        hm.put(2, "Raju");
        hm.put(3, "Manu");
        hm.put(4, "Vijay");
        hm.put(4, "Zooni");
        System.out.println(hm);
    }
}

// Snippet 2: Student Class
class Student {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

// Snippet 3: StudentApp demonstrating keySet, values, entrySet, and HashMap methods
public class StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 87.5);
        Student s2 = new Student(12, "Sumith", 68.5);
        Student s3 = new Student(13, "Rohith", 76.5);

        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println(hm);

        System.out.println("Keys.........");
        Set res1 = hm.keySet();
        Iterator itr1 = res1.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }

        System.out.println("Values........");
        Collection res2 = hm.values();
        Iterator itr2 = res2.iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }

        System.out.println("Key_values.......");
        Set res3 = hm.entrySet();
        Iterator itr3 = res3.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }

        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(2));
        System.out.println(hm.containsKey(10));
        System.out.println(hm.get(10));
    }
}
