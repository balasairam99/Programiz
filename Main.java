import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a character : ");
       char ch = sc.nextLine().charAt(0);
       if((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122)){
        System.out.print(ch + " is an Alphabet");
       }else{
        System.out.print(ch + " not a alphabet");
       }
       
       sc.close();
    }
}
