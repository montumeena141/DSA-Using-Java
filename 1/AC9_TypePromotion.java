public class AC9_TypePromotion {
    public static void main(String[] args) {
        // char a='a';
        // char b='b';
        // System.out.println(b-a);

        // byte num1=2;
        // short num2=3;
        // char c='c';

        // byte total=(byte)(num1+num2+c);

        // System.out.println(total);




        //2

        int number1=10;
        float number2=10.25f;
        long number3=25;
        double number4=30;

        double ans=number1+number2+number3+number4;


        System.out.println(ans);


        //byte->short->int->float->long->double

        float b =20.25f;
        long c =25;  //
        float ans1 = b + c;
        System.out.println(ans1);
         // why float + long = float??

    }
} 
