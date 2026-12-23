public class AC28_ReverseArray {

    public static void reverse_array(int numbers[]){
        int start=0; int last=numbers.length-1;

        // for(start=0; start<last; start++){
        //     int temp=numbers[last];
        //     numbers[last]=numbers[start];
        //     numbers[start]=temp;

        //     last--;
        // }


        while(start<last){
            int temp=numbers[last];
            numbers[last]=numbers[start];
            numbers[start]=temp;

            start++;
            last--;
        }
    }

        

    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10,12};


        reverse_array(numbers);

        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+" ");
        }

    }
}
