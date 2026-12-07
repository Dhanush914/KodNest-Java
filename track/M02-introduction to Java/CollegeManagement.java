// Abstract class Person
abstract class Person {
    int id;
    String name;
    int age;

    // Constructor
    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Concrete method
    void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }

    // Abstract methods
    abstract double calculatePayment();
    abstract void displayRole();
}

// Student subclass
class Student extends Person {
    String course;
    double fee;

    Student(int id, String name, int age, String course, double fee) {
        super(id, name, age);
        this.course = course;
        this.fee = fee;
    }

    @Override
    double calculatePayment() {
        return fee;
    }

    @Override
    void displayRole() {
        System.out.println("Role: Student");
    }
}

// Professor subclass
class Professor extends Person {
    String subject;
    double salary;

    Professor(int id, String name, int age, String subject, double salary) {
        super(id, name, age);
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    double calculatePayment() {
        return salary;
    }

    @Override
    void displayRole() {
        System.out.println("Role: Professor");
    }
}

// AdminStaff subclass
class AdminStaff extends Person {
    String department;
    double salary;

    AdminStaff(int id, String name, int age, String department, double salary) {
        super(id, name, age);
        this.department = department;
        this.salary = salary;
    }

    @Override
    double calculatePayment() {
        return salary;
    }

    @Override
    void displayRole() {
        System.out.println("Role: Admin Staff");
    }
}

// Main class
public class CollegeManagement {
    public static void main(String[] args) {
        // Create objects
        Student s1 = new Student(101, "Rahul", 20, "Java", 25000);
        Student s2 = new Student(102, "Priya", 21, "Python", 30000);
        Professor p1 = new Professor(201, "Mahesh", 40, "Java", 60000);
        Professor p2 = new Professor(202, "Kavya", 35, "SQL", 65000);
        AdminStaff a1 = new AdminStaff(301, "Ramesh", 32, "Accounts", 35000);

        // Store in array
        Person[] people = {s1, s2, p1, p2, a1};

        double totalPayment = 0;

        // Loop through array
        for (Person person : people) {
            person.showDetails();
            person.displayRole();
            double payment = person.calculatePayment();
            System.out.println("Payment: " + payment);
            System.out.println("-------------------------");
            totalPayment += payment;
        }

        System.out.println("Total Payment: " + totalPayment);
    }
}
