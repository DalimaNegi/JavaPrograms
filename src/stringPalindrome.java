import java.util.Scanner;

public class stringPalindrome {
    public static void main(String[] args) {
        System.out.println("Enter String that needs to be reversed");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();
        // converted to StringBuilder so that it can be modified(reversed)
        if (str.equalsIgnoreCase(reversed)){
            System.out.println(str+" is a palindrome");
        }else{
            System.out.println(str+" is not a palindrome");
        }
    }
}
