

public class Main {
    public static void main(String[] args) {
        int num1 = 3, num2 = 5, num3 = 4;
        int largest = num1;

        if (num2 > largest) {
            largest = num2;
        }
        if (num3 > largest) {
            largest = num3;
        }

        System.out.print("Largest : " + largest);
    }
}
