import java.util.Scanner;

public class AC24_Array {

    public static void updateNumber(int numbers[],int updateNum){

        updateNum=10;
        for(int i=0; i<numbers.length; i++){
            numbers[i]=numbers[i]+1;
        }
    }

    public static void main(String[] args) {
        int marks[]=new int[100];
        // int numbers[]={1,2,3};
        // String fruits[]={"apple","banana","orange"};

        // System.out.println(numbers[1]);
        // System.out.println(fruits[1]);
        // System.out.println(marks.length);

        //input
        Scanner sc=new Scanner(System.in);
        // marks[0]=sc.nextInt();
        // marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();

        // System.out.println(marks[0] + " " + marks[1] + " " + marks[2]);

        //Passing array as an argument
        int numbers[]={14,15,16};
        int nonChangeble=5;

        updateNumber(numbers,nonChangeble);

        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+" ");
        }
        System.out.println();
        System.out.println(nonChangeble);

        sc.close();
    }
}
