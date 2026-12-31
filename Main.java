import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       // LCM Least common multiple
       System.out.print("Ente number1 : ");
       int num1 = sc.nextInt();
       System.out.print("Enter number2 : ");
       int num2 = sc.nextInt();
        int maxNum = Math.max(num1, num2);
       while (true) {
            if((maxNum%num1 == 0) && (maxNum % num2 == 0)){
                
                break;
            }
            maxNum++;
       }
       System.out.print("LCM = " + maxNum);
       
       sc.close();
    }
}
