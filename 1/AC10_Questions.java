import java.util.Scanner;

public class AC10_Questions {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // Question1
        // int num1=sc.nextInt();
        // int num2=sc.nextInt();
        // int num3=sc.nextInt();

        // float total=(num1+num2+num3)/3;
        // System.out.println(total);

        // Question 2
        // System.out.print("Enter the Area: ");
        // int area=sc.nextInt();
        // System.out.println(area*area);


        // Question 3
        // System.out.print("Item 1: ");
        // float item1=sc.nextFloat();

        // System.out.print("Item 2: ");
        // float item2=sc.nextFloat();

        // System.out.print("Item 3: ");
        // float item3=sc.nextFloat();

        // float cost = item1+item2+item3;
        //  float gst = cost * 0.18f;
        //  float totalWithGst=cost+gst;

        // System.out.println("Total cost of the item without GST : "+cost);

        // System.out.println("GST (18%) : "+gst);

        // System.out.println("Total cost with GST: " + totalWithGst);

        
        // Question 4
        byte b=4;
        char c='a';
        short s=512;
        int i=1000;
        float f=3.14f;
        double d=99.9954;

        double result=(f*b) + (i%c) - (d*s);
        System.out.println(result);
        sc.close(); 
    }
}
