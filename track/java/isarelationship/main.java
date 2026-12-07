class OS {
    OS() {
        System.out.println("OS is Installing");
    }
    void checkOS() {
        System.out.println("OS is still executing");
    }
}

class Mobile {
    OS os = new OS();  // "has-a" relationship

    Mobile() {
        System.out.println("Mobile created with OS");
    }

    void checkOS() {
        os.checkOS();   // delegate to OS
    }
}

public class main {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.checkOS();
    }
}
