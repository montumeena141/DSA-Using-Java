public class AC21_binaryToDecimal {

    public static void binToDec(int binNum){
        int myNum=binNum;
        int pow=0;
        int decNum=0;

        while(binNum>0){
            int lastDigit=binNum%10;

            decNum=decNum+(lastDigit*(int)Math.pow(2, pow));

            pow++;
            binNum=binNum/10;
        }

        System.out.println("decimal of "+myNum + " = "+decNum);
    }

    public static void decToBin(int decNum){
        int myNum=decNum;
        int pow=0;
        int binNum=0;

        while(decNum>0){
            int rem=decNum%2;
            binNum=binNum+(rem*(int)Math.pow(10,pow));

            pow++;
            decNum=decNum/2;
        }
        System.out.println("binary form of "+myNum+" = "+binNum);
    }

    public static void printS(){
        // int s=45;
    }
 public static void main(String[] args) {
    // binToDec(111);
    // decToBin(7);
    // System.out.println(s);   

    int p=10;

    {
        int s=45;
        System.out.println(s); //block scope
        System.out.println(p); //global scope
    }
 }   
}