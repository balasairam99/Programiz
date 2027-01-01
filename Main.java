import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     //Reverse a Number
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter numbers : ");
     int num = sc.nextInt();
    String rev = "";
    int temp = 0;
    while(true){
        temp = num % 10;
        rev = rev + temp ;
        num = num / 10;
        if(num == 0){
            break;
        }

    }
     
    System.out.print("Reversed Number : " + rev);
    sc.close();     
      
    }
}
