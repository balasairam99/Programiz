import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     //power 
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter a number : ");
     int num1 = sc.nextInt();
     System.out.print("Enter the power of Above Number : ");
     int power = sc.nextInt();
    int temp = 1;
     for(int i = 1; i <= power; i++){
          temp = temp * num1; 
    }
     System.out.print(num1 + " Power " + power + " is : "+ temp);
     sc.close();
    
    }
}
