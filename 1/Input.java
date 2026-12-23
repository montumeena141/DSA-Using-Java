import java.util.*; //package import

public class Input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.print("Enter your name : ");
        // String str=sc.nextLine();
        // System.out.println(str);


        // System.out.print("Enter your number : ");
        // int number=sc.nextInt();
        // System.out.println(number);


        System.out.print("Enter your number 1 : ");
        int num1=sc.nextInt();
        System.out.print("Enter your number 2 : ");
        int num2=sc.nextInt();
        System.out.println(num1+num2);


        sc.close();
    }
}
