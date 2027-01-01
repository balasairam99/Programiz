import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     //Count Number of Digits In an Integer
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter numbers : ");
     int num = sc.nextInt();
     
     int count = 0;
     //54321
     while(true){
       // rem = num%10;
        num = num/10;
        count++;
        if(num == 0){
            break;
        }
        
        sc.close();
     }
     System.out.print("Total numbers : " + count);
     
      
    }
}
