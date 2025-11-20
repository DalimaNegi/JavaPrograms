import java.util.Locale;
import java.util.Scanner;

public class removeSpaces {
    public static void main(String[] args) {
        System.out.println("Enter a sentence:");
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();

        String newSentence = " ";
        for (int i =0; i<sentence.length(); i++){
            if (sentence.charAt(i)!=' '){
                newSentence += sentence.charAt(i);
            }
        }
        System.out.println("Sentence without space: "+ newSentence);
    }
}
