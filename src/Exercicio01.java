import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] m = new int[3][2];

        for (int i=0; i < m.length; i++){
            for (int j=0; j<m[i].length;j++){
                System.out.println("Valor -> ");
                m[i][j]=sc.nextInt();
            }
        }

        for (int i=0; i<m.length; i++){
            for (int j=0; j<m[i].length; j++){
                System.out.println(m[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
