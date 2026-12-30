import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    //Program to  Check Even or Odd
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number : ");
    int num = sc.nextInt();
    if(num % 2 == 0){
        System.out.print("Even");
    }else{
        System.out.print("Odd");
    }
    sc.close();


    }
}
