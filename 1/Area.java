import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        System.out.println("Area");
        Scanner sc=new Scanner(System.in);

        float pie=3.14f;

        System.out.print("Enter A Radius : ");
        float f=sc.nextFloat();

        System.out.println(pie*f*f);

        sc.close();
    }
}