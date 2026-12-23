import java.util.Scanner;

public class Conversio {
    public static void main(String[] args) {
        int a=25;
        long b=a;
        System.out.println(b);
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number : ");
        float number=sc.nextInt();

        System.out.println(number);

        System.out.println();
        sc.close();

    }
}
