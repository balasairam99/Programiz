import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       // GCD Greatest Common Divisor, Which also mean Greatest Common factor
       System.out.print("Ente number1 : ");
       int num1 = sc.nextInt();
       System.out.print("Enter number2 : ");
       int num2 = sc.nextInt();
        int gcd = 1;
       for(int i = 1; i <= num1 && i <= num2; i++){
            if((num1 % i == 0) && (num2 % i == 0)){
                gcd = i;
            }
       }
       System.out.print("GCD = " + gcd);
       
       sc.close();
    }
}
