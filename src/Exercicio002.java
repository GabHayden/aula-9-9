import java.util.Random;

public class Exercicio002 {
    public static void main(String[] args) {
        Random rd = new Random();
        int [][]x = new int[10][10];

        int maior=0;

        for (int i=0; i<x.length; i++){
            for (int j=0; j<x.length; i++){
                x[i][j] = rd.nextInt(0,1000);
                System.out.println(x[i][j] + "\n");
                if (x[i][j]>maior){
                    maior = x[i][j];
                }
            }
            System.out.println();
        }
        System.out.println("Maior valor = " + maior);

        //Imprime a localização do maior valor

        for (int i=0; i< x.length; i++){
            for (int j=0; j<x.length; j++){
                if (x[i][j] == maior){
                    System.out.println("{" + i + ", " + j + "}");
                }
            }
        }
    }
}
