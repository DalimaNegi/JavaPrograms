import java.util.Locale;
import java.util.Scanner;

public class characterFrequencyString {
    public static void main(String[] args) {
        System.out.println("Enter a sentence:");
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        sentence = sentence.toLowerCase(Locale.ROOT);

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if(ch == ' '){
                continue;
            }
            boolean count = false;
            for(int j =0; j<i; j++){
                if (sentence.charAt(j)==ch){
                    count = true;
                    break;
                }
            }
            if(!count){
                int counted = 0;
                for (int k=0; k<sentence.length(); k++){
                    if(sentence.charAt(k)==ch){
                        counted++;
                    }
                }
                System.out.println(ch + " = " + counted);
            }
        }
    }
}
