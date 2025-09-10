import java.text.DecimalFormat;
import java.util.Random;

public class Exercicio03 {
    public static void main(String[] args) {
        Random rd= new Random();
        double[][] temperatura = new double[3][12];
        DecimalFormat dc = new DecimalFormat("0.0");
        double[] media = new double[temperatura.length];
        double aux=0;
        double maiormedia = Double.MIN_VALUE;
        double menormedia = Double.MAX_VALUE;
        int anomaior= 0, anomenor=0;

        for (int i=0; i<temperatura.length; i++){
            for (int j=0; j<temperatura.length; j++){
                temperatura[i][j]=rd.nextDouble(5,38);
                System.out.println(dc.format(temperatura) + "\t");
                aux += temperatura[i][j];
            }
            System.out.println();
            media[i] = aux/ temperatura[i].length;
            if (media[i] > maiormedia) {
                maiormedia = media[i];
                anomenor = i;
            }
            if (media[i] < menormedia){

            }
        }
        System.out.println();
        for (int i =0; i<media.length; i++){
            System.out.println("Ano " + (i+1) + " ---->" + dc.format(media[1]));

        }
    }
}
