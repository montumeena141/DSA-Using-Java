import java.util.Scanner;

public class AC14_Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Number 1 : ");
        int num1=sc.nextInt();

        System.out.print("Enter Number 2 : ");
        int num2=sc.nextInt();

        System.out.print("Enter a Operator (+ , - , * , / , % ) : ");
        char op=sc.next().charAt(0);

        switch(op){
            case '+':
                System.out.println(num1+num2);
            break;
            case '-':
                System.out.println(num1-num2);
            break;
            case '*':
                System.out.println(num1*num2);
            break;
            case '/':
                System.out.println(num1/num2);
            break;
            case '%':
                System.out.println(num1%num2);
            break;
            default:
                System.out.println("wrong input");
            break;
        }
        sc.close();
    }
}
