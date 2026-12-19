import java.util.Scanner;

public class PalindromeNumber {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0 ;
        int org = num ;
        while(num!=0){
            int digit = num % 10 ;
            rev = (rev*10) + digit ;
            num /= 10;   
        }
        if(org==rev){
                System.out.println("Palindrome");
        } else{
                System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}
