import java.util.Scanner;
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        // Quadratic equation
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 'a' value : ");
        double a = sc.nextDouble();
        System.out.print("Enter 'b' value : ");
        double b = sc.nextDouble();
        System.out.print("Enter 'c' value : ");
        double c = sc.nextDouble();
        if(a == 0){
            System.out.print("'a' Value can not be zero, Quadratic equation a value must be another than 0");
            
            sc.close();
            return;
        }
        double d = b*b - 4 *a * c;
        double x1,x2;
        if(d == 0){
             x1 = (-(b) + Math.sqrt(d))/( 2 * a);
             x2 = (-(b) - Math.sqrt(d))/ (2 * a);
        System.out.println("Root x1 value : " + x1);
        System.out.println("Root x1 value : " + x2);
            
        }else if(d > 0){
            x1 = (-(b) + Math.sqrt(d))/ (2 * a);
            x2 = (-(b) - Math.sqrt(d))/ (2 * a);
        System.out.println("Root x1 value : " + x1);
        System.out.println("Root x1 value : " + x2);
        }else{
            System.out.print("Not a Square Root, less than 0 which means imaginary numbers");
        }
       sc.close();


    }
}
