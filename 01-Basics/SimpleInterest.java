import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double principal = sc.nextInt();
        double interest = sc.nextInt();
        double time = sc.nextInt();
        int si = (principal*interest*time)/100;
        int tot = principal+si;
        System.out.println("Simple Interest: "+ si);
        System.out.println("Total Amount: "+ tot);
    }
}
