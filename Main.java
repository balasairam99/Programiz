import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Ente fibonacci up to : ");
       int fibo = sc.nextInt();
       int num1 = 0;
       int num2 = 1;
    int temp;
       System.out.print(num1 + " ");
       System.out.print(num2 + " ");
        for(int i = 1; i <= fibo-2; i++){
            temp = num1 + num2;
            System.out.print(temp + " ");
            num1 = num2; 
            num2 = temp;
        }
       sc.close();
    }
}
