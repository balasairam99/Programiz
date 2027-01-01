import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     //PalinDrome
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter a word: ");
     String word = sc.nextLine();
     String rev = "";
     for(int i = word.length() - 1 ; i >= 0; i--){
        rev = rev + word.charAt(i);
     }
     System.out.println("Reversed word : " + rev);
    if(word.equals(rev)){
        System.out.print("PalinDrome");
    }else{
        System.out.print("Not a PalinDrome");
    }
     sc.close();
    
    }
}
