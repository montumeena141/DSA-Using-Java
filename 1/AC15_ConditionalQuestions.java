import java.util.Scanner;

public class AC15_ConditionalQuestions {
    public static void main(String[] args) {
        //question 1

        Scanner sc=new Scanner(System.in);
        // System.out.print("Enter a Number : ");
        // int number=sc.nextInt();

        // String result=(number>=0)?"Positive":"Negative";

        // System.out.println(result);


        //question 2
        // double temp=101;
        // if(temp>=100){
        //     System.out.println("you have a fever");
        // }
        // else{
        //     System.out.println("you don't have a fever");
        // }


        // Write a Java program to input week number(1-7) and print day of week name using switch case.

        // int a=63,b=36;
        // boolean x = (a<b)?true:false;
        // int y= (a>b)?a:b;

        // System.out.println(x);
        // System.out.println(y);

        //write a java program that takes a year from the user and print whether that year is leap year or not
        System.out.print("Enter a year : ");

        int year=sc.nextInt();
        
        boolean x=(year%4)==0;
        boolean y=(year%100)!=0;
        boolean z=((year%100==0) && (year%400==0));

        if(x && (y || z)){
            System.out.println(year + " is a leap year");
        }
        else{
            System.out.println(year + " is not a leap year");
        }
        sc.close();
    }
}