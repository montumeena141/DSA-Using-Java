public class AC26_LargestNumber {
    public static int getLargestNumber(int arr[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }

        System.out.println(smallest);

        return largest;
    }
    public static void main(String[] args) {
        int arr[]={11,2,11,3,5,10};

        System.out.println(getLargestNumber(arr));
        
    }
}
