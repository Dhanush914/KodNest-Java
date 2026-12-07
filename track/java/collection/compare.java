import java.util.*;

class Student implements Comparable<Student> {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student obj) {
        if (this.roll > obj.roll) {
            return 1;
        } else if (this.roll < obj.roll) {
            return -1;
        } else {
            return 0;
        }
    }

    //or
    
 @Override
    public int compareTo(Student obj)
    {
        return this.roll - obj.roll;x           x
    }
    // Commented out alternative:
    // @Override
    // public int compareTo(Student obj) {
    //     return this.roll - obj.roll;
    // }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

class StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 80.5);
        Student s2 = new Student(13, "Rohit", 70.5);
        Student s3 = new Student(12, "Mohit", 60.5);

        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);

        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
