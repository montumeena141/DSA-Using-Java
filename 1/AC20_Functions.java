import java.util.*;

public class AC20_Functions {
    public static void Speak(){
        System.out.println("Hello World");
    }

    public static int calculateSum(int num1,int num2){
        return num1+num2;
    }

    public static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;

        System.out.println("a = "+a);
        System.out.println("b = "+b);
    }


    public static int Product(int num1,int num2){
        return num1*num2;
    }

    public static int Factorial(int num){
        int fact=1;
        for(int i=1; i<=num; i++){  
            fact*=i;     
            }
            return fact;  
    }

    public static int Binominial(int n,int r){
        int fact_n=Factorial(n); //helper function Factorial(n)
        int fact_r=Factorial(r);
        int fact_nmr=Factorial(n-r);

        int result=fact_n/(fact_r*fact_nmr);

        return result;
    }

    public static int sum(int num1,int num2){
        return num1+num2;
    }

    public static int sum(int num1,int num2,int num3){
        return num1+num2+num3;
    }

    public static float sum(float num1,float num2){
        return num1+num2;
    }

    public static boolean prime(int num){
        boolean isPrime=true;
        if(num==2){
            return true;
        }

        for(int i=2; i<num-1; i++){
            if(num%i==0){
                isPrime=false;
            }
        }

        return isPrime;
        // if(isPrime){
        //     System.out.println(num+" is Prime Number");
        // }
        // else{
        //     System.out.println(num+ " Not a prime number");
        // }
    }


    public static boolean isPrime2(int num){
        if(num==2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(num); i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }

    public static void printPrime(int num) {
        for(int i=2; i<=num; i++){
            if(isPrime2(i)){    //true
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Speak();
        // System.out.println("you are in a function");
        Scanner sc=new Scanner(System.in);
        // int num1=sc.nextInt();
        // int num2=sc.nextInt();
        // System.out.println(calculateSum(num1,num2));


        //call by value and Call by refrences
        // int a=5;
        // int b=15;
        // swap(a, b);


        //find Product of a & b

        // System.out.print("Enter a Number 1: ");
        // int num1=sc.nextInt();
        // System.out.print("Enter a Number 2: ");
        // int num2=sc.nextInt();

        // System.out.println(Product(num1, num2));
        // System.out.println(Product(9, 9));



        //Factorial of number

        // System.out.print("Enter a Number: ");
        // int num=sc.nextInt();

        // System.out.println(Factorial(num));


        //Binominal Coefficient

        // System.out.print("Enter a N: ");
        // int n=sc.nextInt();
        // System.out.print("Enter a R: ");
        // int r=sc.nextInt();

        // System.out.println(Binominial(n, r));
        


        //user defined methods and inbuild methods

        //function overloading :- multiple functions with the same name but different parameteres

        // System.out.println(sum(2,3));
        // System.out.println(sum(2,3,4));
        // System.out.println(sum(1.2f,3.2f));



        //check if number is prime number is not
        // System.out.print("Enter a Number: ");
        // int num=sc.nextInt();
        // System.out.println(prime(num));
        // System.out.println(isPrime2(num));  //optimizes
        


        //Print all primes in a Range

        // System.out.print("Enter a Number: ");
        // int num=sc.nextInt();

        // printPrime(num);
        sc.close();
    }
}
