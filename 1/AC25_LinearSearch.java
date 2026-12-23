import java.util.Scanner;

public class AC25_LinearSearch {

    public static int linearSearch(int arr[],int key){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }


    public static void practiceArray(){
        
    }
    public static void main(String[] args) {
        int number[]={2,4,6,8,10,12,14,16};
        int key=10;

        int index=linearSearch(number, key); 
        
        // if(index==-1){
        //     System.out.println("Not Present");
        // }else{
        //     System.out.println(index+" Present");
        // }
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array: ");
        int arrSize=sc.nextInt();
        int arr[]=new int[arrSize];

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        System.out.print("Enter a Key: ");
        int target=sc.nextInt();

        boolean isPresent=false;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
                System.out.println("value is: " + arr[i] + " and index is: " + i);
                isPresent=true;
            }
        }
        if(!isPresent){
         System.out.println("Not Present");
        }


        sc.close();
    }
}
