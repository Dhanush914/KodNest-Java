import java.util.Scanner;
class exception {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Connection established");
        try {
        System.out.println("Enter the a : ");
        int a = scan.nextInt();
        System.out.println("Enter the b : ");
        int b = scan.nextInt();
            
        int res = a/b;
        System.out.println("Result: " + res);
        }

        catch(ArithmeticException e) {
            System.out.println(e.getMessage()2);
        
            System.out.println("Connection terminated");
        }
    }
}