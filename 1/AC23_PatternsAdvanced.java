import java.util.Scanner;

public class AC23_PatternsAdvanced {

    public static void hollow_rectangle(int totalRows,int totalCol){
        //outer loop
        for(int i=1; i<=totalRows; i++){
            //inner loops
            for(int j=1; j<=totalCol; j++){
                //cell(i,j)
                if(i==1 || i==totalRows || j==1 || j==totalCol){
                    //boundary cells
                     System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


    public static void half_pyramid(int row){

        for(int i=1; i<=row; i++){
            //spaces
            for(int j=1; j<=row-i; j++){
                System.out.print(" ");
            }
            //patterns
            for(int k=1; k<=i; k++){
                System.out.print("*");
            }
            System.out.println();
        }
}


    public static void half_pyramid_number(int row){
        for(int i=1; i<=row; i++){
            for(int j=1; j<=row-i+1; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }


    public static void floydTriangle(int row){
        int num=1;
        for(int i=0; i<=row; i++){
            for(int j=1; j<=i; j++){
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
        // System.out.println(num);
    }


     public static void zeroOne(int row){
        for(int i=1; i<=row; i++){
            for(int j=1; j<=i; j++){
                int even=i+j;
                if(even%2==0){
                    System.out.print("0 ");
                }
                else{
                    System.out.print("1 ");
                }
            }
            System.out.println();
        }
     }


     public static void butterflyPattern(int row){
        //1st half

        for(int i=1; i<=row; i++){
            //star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }

            //spaces 2*(n-i)
            for(int j=1; j<=2*(row-i); j++){
                System.out.print(" ");
            }


            //star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //2nd half
        for(int i=row; i>=1; i--){
            //star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }

            //spaces 2*(n-i)
            for(int j=1; j<=2*(row-i); j++){
                System.out.print(" ");
            }


            //star - i
            for(int j=1; j<=i; j++){
                System.out.print
                ("*");
            }
            System.out.println();
        }
     }

     public static void rhombus(int row){
        for(int i=1; i<=row; i++){
            //spaces
            for(int j=1; j<=row-i; j++){
                System.out.print(" ");
            }

            //star
            for(int j=1; j<=row; j++){
                System.out.print("*");
            }
            System.out.println();

        }
     }

     public static void hollow_rhombus(int row){
        for(int i=1; i<=row; i++){
            //spaces
            for(int j=1; j<=row-i; j++){
                System.out.print(" ");
            }

            //hollow rhombus
            for(int j=1; j<=row; j++){
                if(i==1 || i==row || j==1 || j==row){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
     }

     public static void diamond(int row){
        //First Half
        for(int i=1; i<=row; i++){
          //spaces
          for(int j=1; j<=row-i; j++){
            System.out.print(" ");
          }  

          //stars
          for(int j=1; j<=2*(i)-1; j++){
            System.out.print("*");  
          }
          System.out.println();
        }

        //Second Half
        for(int i=row; i>=1; i--){
          //spaces
          for(int j=1; j<=row-i; j++){
            System.out.print(" ");
          }  

          //stars
          for(int j=1; j<=2*(i)-1; j++){
            System.out.print("*");  
          }
          System.out.println();
        }
     }

    public static void main(String[] args) {
        
        // hollow_rectangle(5, 7);

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of Rows: ");
        int row=sc.nextInt();

        // half_pyramid(row);
        // half_pyramid_number(row);
        // floydTriangle(row);
        // zeroOne(row);
        butterflyPattern(row);
        // rhombus(row);
        // hollow_rhombus(row);
        // diamond(row);



        sc.close();
    }
}
