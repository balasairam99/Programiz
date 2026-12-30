

public class Main {
    public static void main(String[] args) {
    //Compute quotient and remainder
        float dividend = 25, divisor = 4;
        float remainer, quotient;

        remainer = dividend % divisor;
        quotient = dividend / divisor;
        System.out.println("Remainder : " + remainer);
        System.out.print("Quotient : " + quotient);

    }
}
