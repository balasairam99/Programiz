import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    //Check whether an alphabet is an VOWEL or Consonent
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a character : ");
    String chr = sc.nextLine().toLowerCase();
        if(chr.equals("a") || chr.equals("e") || chr.equals("i") || chr.equals("o") || chr.equals("u")){
            System.out.print("Vowel");
        }else{
            System.out.print("Consonent");
        }


    
    sc.close();


    }
}
