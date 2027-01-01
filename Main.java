import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     //Prime or Not
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter a number: ");
     int num = sc.nextInt();
     boolean value = true;
     if(num <= 1){
      System.out.print("Prime Number can not be zero or less than one.");
      sc.close();
      return;
     }
     for(int i = 2; i < num; i++){
       if(num%i == 0) {
        value = false;
       }
     }
    if(value){
                System.out.print("prime Number");
    }else{
                System.out.print("Not a Prime Number");
    }

    sc.close();
    
    }
}
