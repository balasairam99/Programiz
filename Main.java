import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter number : ");
       float num = sc.nextFloat();
       if(num > 0 ){
        System.out.print("Positive number");
       }
       else if(num < 0){
        System.out.print("Negative number");
       }else{
        System.out.print("Neither Positive Nor Negative");
       }
       sc.close();
    }
}
