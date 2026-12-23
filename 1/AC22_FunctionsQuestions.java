import java.util.*;

    public class AC22_FunctionsQuestions {
        public static int average(int num1,int num2,int num3){
        int avg=(num1+num2+num3)/3;
            return avg;
        }

    public static void isEven(int num){
        if(num%2==0){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }

    public static boolean isPalindrome(int number){
        int palindrome=number; //copied number into variable

        int reverse=0;

        while(palindrome!=0){
            int remainder=palindrome%10;
            reverse=reverse*10+remainder;

            palindrome=palindrome/10;
        }

        if(number==reverse){
            return true;
        }
        return false;
    }


    public static void mathFunctions(){
        // a. Math.min()
        System.out.println("Min of 10 & 20: " + Math.min(10, 20));

        // b. Math.max()
        System.out.println("Max of 10 & 20: " + Math.max(10, 20));

        // c. Math.sqrt()
        System.out.println("Square root of 49: " + Math.sqrt(49));

        // d. Math.pow()
        System.out.println("2 Power 3: " + Math.pow(2, 3));
        

        // e. Average (Math.avg doesn't exist)
        double avg = (10 + 20) / 2.0;
        System.out.println("Average of 10 & 20: " + avg);

        // f. Math.abs()
        System.out.println("Absolute of -50: " + Math.abs(-50));
    }

    public static int sumDigits(int n){
        int sumDigits=0;
        while(n>0){
            int lastDigit=n%10;
            sumDigits+=lastDigit;
            n/=10;
        }
        return sumDigits;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.print("Enter a Number 1: ");
        // int num1=sc.nextInt();
        // System.out.print("Enter a Number 2: ");
        // int num2=sc.nextInt();
        // System.out.print("Enter a Number 3: ");
        // int num3=sc.nextInt();

        // System.out.println(average(num1, num2, num3));


        //Q2isEven or Odd
        
        // System.out.print("Enter a Number : ");
        // int num=sc.nextInt();

        // isEven(num);
        // sc.close();

        //Q3 Palindrome or not

        // System.out.print("Please Enter a number : ");
        // int palindrome=sc.nextInt();

        // if(isPalindrome(palindrome)){
        //     System.out.println("Number : "+palindrome+" is a palidrome");
        // }
        // else{
        //     System.out.println("Number : "+palindrome+" is not a palidrome");
        // }


        //Q4 Math class in Java

        // mathFunctions();

        //Q5 Write a Java method to compute the sum of the digits in an integer.

        System.out.print("Input an integer: ");
        int digits=sc.nextInt();

        System.out.println("The sum is "+sumDigits(digits));
        

        sc.close();

    }
}