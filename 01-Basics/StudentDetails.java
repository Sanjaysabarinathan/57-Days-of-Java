import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        float mark = sc.nextFloat();
        System.out.println("Name:" + name);
        System.out.println("Age:"+age);
        System.out.println("Percentage:"+mark+"%");
        sc.close();
    }
}
