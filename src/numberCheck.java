import java.util.Scanner;

/*WAP to create a custom unchecked exception - invalidNumberException if num<0 and
        handle it , also use finally block.*/
class InvalidNumberException extends RuntimeException {
    public InvalidNumberException(String message) {
        super(message);
    }
}
public class numberCheck {
    static void checkNumber(int num){
        if (num<0){
            throw new InvalidNumberException("Number is negative - Invalid number.");
        }else {
            System.out.println("It's a valid number "+num);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid number");
        int num = sc.nextInt();

        try {
            checkNumber(num);
        }catch (InvalidNumberException e){
            System.out.println("Exception caught: "+e.getMessage());
        }finally {
            System.out.println("This is the final block which is always executed.");
        }
        System.out.println("\nProgram ended...");
    }
}
