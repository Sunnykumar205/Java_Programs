import java.util.Scanner;
public class printing_the_number_of_letter_comes_in_a_word {
    public static void main(String[]args){
        String word;
        char letter;
        int answer=0;
        Scanner sc = new Scanner(System.in);
        word = sc.nextLine();
        letter = sc.nextLine().charAt(0);
        // boolean a = word.equals(letter);
        // System.out.println(a);
        // char ans = letter.charAt(0);

        for(int i=0;i<word.length();i++){
            if(letter == word.charAt(i)){
                answer++;
            }
        }
        System.out.println("number of letter "+letter+"  "+answer);
    }
}
