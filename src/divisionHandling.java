import java.util.Scanner;

class divisionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numerator:");
        int a = sc.nextInt();
        System.out.println("Enter the denominator:");
        int b = sc.nextInt();

        try {
            int quotient = a/b;
            System.out.println("Resultant quotient is "+quotient);
        }catch(ArithmeticException ae){
            System.out.println("Error: Division by zero is not allowed.");
        }
        System.out.println("Program continues....");
    }
}
