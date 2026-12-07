abstract class person {
    int id;
    String name;
    int age;

    person (int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void showDeatails() {
        System.out.println( "id : " + id + "name" + name + "age : " + age);
    }

    abstract double calculatePayment(); 
    abstract void displayRole();
}
 
class student extends person {
    String course;
    double fee;

    Student (int id, String name, int age, String course, double fee) {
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




public class projava {
    
}
