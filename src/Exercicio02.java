import java.util.Random;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Random rd = new Random();

        int [][]x=new int[4][4];

        int dp=0, ds=0;

        //ler dados
        for (int i=0; i<x.length;i++ ){
            for (int j=0;j< x.length;j++){
                x[i][j]= rd.nextInt(2,30);
                System.out.print(x[i][j] + "\t");

                //verificar se ta na principal
                if ( i ==j ){
                    dp +=x[i][j];
                }
                if (i+j ==x.length - 1){
                    ds +=x[i][j];
                }
                }
            System.out.println();
            }
        System.out.println("\nSoma da diagonal principal = " + dp);
        System.out.println("\nSOma da diagonal secundaria" + ds);
        }

    }

