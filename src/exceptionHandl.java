import java.util.Scanner;

class invalidAgeException extends Exception{
    public invalidAgeException(String message){
        super(message);
    }
}
class VotingCheck {
    static void checkAge(int age) throws invalidAgeException {
        if (age < 18) {
            throw new invalidAgeException("Age is less than 18 — You cannot vote!");
        } else {
            System.out.println("You are eligible to vote.");
        }
    }
}
public class exceptionHandl {
    public static void main(String[] args) {
        /* 1.Write a program to create a custom checked exception - invalidAgeException that if age<18
        can't vote . Take input from user and handle it using try,catch and throws.
        2. WAP to create a custom unchecked exception - invalidNumberException if num<0 and
           handle it , also use finally block.*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age to check voting eligibilty");
        int age = sc.nextInt();

        try{
            VotingCheck.checkAge(age);
        } catch (invalidAgeException e) {
            System.out.println("Exception caught "+e.getMessage());
        }
        System.out.println("Program ended normally");
    }
}
