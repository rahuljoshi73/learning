package DSA.Patterns;

import java.util.Scanner;

class pattern1 {

    public static void p1(int n){
        /*
        Hi i do this 
        ****
        ****
        ****
        ****
        */



       for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    
    }


    public static void p2(int n){
        /*
        Hi i do this 
        *
        **
        ***
        ****
        */



       for(int i=0; i<n; i++){
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    
    }
    
    public static void p3(int n){
        /*
        Hi i do this 
        1
        12
        123
        1234
        12345
        */



       for(int i=0; i<=n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    
    }

    public static void p4(int n)
    {
         /*
        Hi i do this 
        ******
        *****
        ****
        ***
        **
        *
        */

       for (int i = 1; i<= n; i++){

        for(int j=n; j<i;j--){

            System.out.println("*");
        }
        System.out.println();
     }
    }


    public static void main(String[] args) {
        int n = 5;
        p4(n);
    }
}