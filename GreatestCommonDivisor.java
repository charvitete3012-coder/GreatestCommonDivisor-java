public class GreatestCommonDivisor {
    public static void calculate(int a , int b){
      while(b!=0){
        int temp = b;
        b = a%b;
        a = temp;
      }  
      System.out.println("Greatest Common Divisor : " +a);
    }
    public static void main(String[] args) {
        calculate(96,54);
    }
}
