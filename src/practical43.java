import java.util.Scanner;

class practical43 {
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
        }finally{
            System.out.println("This is the finally block which is always executed" +
                    " irrespective of exception has occurred or not.");
        }
        System.out.println("Program continues....");
    }
}
