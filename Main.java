public class Main {
    public static void main(String[] args) {
        //Leap Year
        int year = 2012;
        if(year % 4 == 0){
            if(year % 100 != 0){
                System.out.print("Leap Year");
            }else{
                if(year % 400 == 0){
                    System.out.print("Leap Year");
                }else{
                    System.out.print("Not a leap Year");
                }
            }
        }else{
            System.out.print("Not a Leap Year");
        }
    }
}
