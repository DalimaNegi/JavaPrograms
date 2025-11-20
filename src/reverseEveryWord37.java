import java.util.Scanner;

public class reverseEveryWord37 {
    public static void main(String[] args) {
        System.out.println("Enter a sentence:");
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");

        String newSentence = " ";
        for(String i : words){
            String reversed = new StringBuilder(i).reverse().toString();
            newSentence = newSentence + reversed + " ";
        }

        System.out.println("New Sentence -> "+newSentence);
    }
}
