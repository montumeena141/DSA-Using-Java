import java.util.*;

public class AC17_Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number: ");

        int num=sc.nextInt();
        boolean isPrime=true;


        if(num==2){
            System.out.println(num+" Prime Number");
        }
        for(int i=2; i<=Math.sqrt(num); i++){
            if(num%i==0){
                isPrime=false;
            }
        }

        if(isPrime==true){
            System.out.println(num +" is Prime Number");
        }else{
            System.out.println(num+ " not a Prime number");
        }

        sc.close();
    }
}
