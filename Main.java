import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    // Prime or Not
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number1: ");
    int num1 = sc.nextInt();
    System.out.print("Enter a number2: ");
    int num2 = sc.nextInt();
    
    if (num1 <= 1 || num2 <= 1) {
      System.out.print("Prime Number can not be zero or less than one.");
      sc.close();
      return;
    }
    for(int i = num1; i <= num2; i++){
      boolean value = true;
        for(int j = 2; j < i; j++){
          if(i%j == 0){
            value = false;
          }
        }
        if(value){
          System.out.print(i + " ");
        }
        
    }
         sc.close();
      
    }
  }

