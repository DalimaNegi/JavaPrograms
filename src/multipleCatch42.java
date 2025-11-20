import java.util.Scanner;

class multipleCatch42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5};

        System.out.println("Your array is {1,2,3,4,5}");
        System.out.println("Enter an array index to retrieve value");
        int index = sc.nextInt();

        System.out.println("Enter the numerator:");
        int a = sc.nextInt();
        System.out.println("Enter the denominator:");
        int b = sc.nextInt();

        try{
            System.out.println("Element at "+index+" is "+ arr[index]);
            int quotient = a/b;
            System.out.println("Resultant quotient is "+quotient);
        } catch (ArrayIndexOutOfBoundsException e1) {
            System.out.println("ERROR!!! - Invalid index for array" +
                    " Please enter value between 0 and "+ (arr.length-1));
        }catch(ArithmeticException e2){
            System.out.println("Error: Division by zero is not allowed.");
        }
        System.out.println("Program finished !");
    }
}
