import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 18) {
                throw new InvalidAgeException("Not eligible for Driving License");
            }
             System.out.println("Eligible for Driving License");
        } 
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}