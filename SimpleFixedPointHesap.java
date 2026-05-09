import java.util.Scanner;

public class SimpleFixedPointHesap {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Başlangıç değerini giriniz:");
        double baslangicDegeri= scanner.nextDouble();
        System.out.println("Tolerans değerini giriniz:");
        double tolerans=scanner.nextFloat();
        System.out.println("Maksimum iterasyon sayısını giriniz:");
        int maxit= scanner.nextInt();
        System.out.printf("%15s%15s%15s%20s%n", "iter", "initialValue", "root", "Yaklasma Hata (%)");
        SimpleFixedPoint(baslangicDegeri,tolerans,maxit);
    }
    public static double function(double x){
       // return (668.06/x)*(1-Math.exp((-0.145843*x)))-40;
        // 40'ı denklemde sağa attım x'i yanına aldım sonra denklemi 40 a bölünce x yalnız kalmış oldu
        return (668.06 * (1 - Math.exp(-0.145843 * x))) / 40.0;
    }
    public static double SimpleFixedPoint(double baslangicDegeri, double tolerans, int maxit) {
        double eskiX;
        double yeniX=baslangicDegeri;
        double bagilHata;
        int iterasyonSayisi=0;
        do {
            iterasyonSayisi++;
            eskiX=yeniX;
            yeniX=function(eskiX);
            bagilHata=Math.abs((yeniX-eskiX)/yeniX)*100;
            System.out.printf("%15d%15.7f%15.7f%15.7f%n",iterasyonSayisi, eskiX, yeniX, bagilHata);
        }while (iterasyonSayisi<maxit&&bagilHata>tolerans);
        System.out.printf("%nRoot = %.4f  EpsilonA = %% %.7f%n",yeniX,bagilHata);
return yeniX;
    }
}
