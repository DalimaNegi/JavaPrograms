import java.util.Locale;
import java.util.Scanner;

public class removeCharacterDuplicacy {
    public static void main(String[] args) {
        System.out.println("Enter a sentence:");
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        sentence = sentence.toLowerCase(Locale.ROOT);

        String newSentence = " ";
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (newSentence.indexOf(ch)==-1){
                newSentence +=ch;
            }
        }
        System.out.println("Without duplicates: " + newSentence);
    }
}
