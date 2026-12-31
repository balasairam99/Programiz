import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter 'n' value : ");
       int num = sc.nextInt();
       int sum = 0;
       for(int i = 1; i <= num; i++){
        sum+=i;
       }
       System.out.print("Sum : "+ sum);
       sc.close();
    }
}
