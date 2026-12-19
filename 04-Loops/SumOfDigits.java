import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        long sum = 0;

        while(num!=0){
            int digits = num % 10 ;
            sum += digits ;
            num /= 10;
        }
        System.out.println(sum);
        sc.close();
    }
}
