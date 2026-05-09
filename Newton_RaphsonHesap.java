import java.util.Scanner;

public class Newton_RaphsonHesap {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
//        System.out.println("Alt değeri giriniz:");
//        float altDeger= scanner.nextFloat();
//        System.out.println("Üst değeri giriniz:");
//        float ustDeger= scanner.nextFloat();
        System.out.println("Başlangıç değerini giriniz:");
        float baslangicDegeri= scanner.nextFloat();
        System.out.println("Tolerans değerini giriniz:");
        float tolerans=scanner.nextFloat();
        System.out.println("Maksimum iterasyon sayısını giriniz:");
        int maxit= scanner.nextInt();
        System.out.printf("%15s%15s%15s%20s%n", "iter", "initialValue", "root", "Yaklasma Hata (%)");
        Newton_Raphson(baslangicDegeri,tolerans,maxit);

    }
    public static double function(double x){
        return (668.06/x)*(1-Math.exp((-0.145843*x)))-40;
    }
    public static double turevAlma(double x){
        return (-668.06/(x*x))*(1-Math.exp(-0.145843*x))+(668.06/x)*0.145843*Math.exp(-0.145843*x);
    }
    public static double Newton_Raphson(double x,double tolerans,int maxit){
        double bagilHata;
        double yeniX;
        double eskiX=x;
        int iterasyonSayisi=0;

     do {
         iterasyonSayisi++;
         yeniX = eskiX - (function(eskiX) / turevAlma(eskiX));
         bagilHata=Math.abs((yeniX-eskiX)/yeniX)*100;

         System.out.printf("%15d%15.7f%15.7f%15.7f%n",iterasyonSayisi, eskiX, yeniX, bagilHata);
         eskiX=yeniX;

     }while (tolerans<bagilHata&&iterasyonSayisi<maxit);
        System.out.printf("%nRoot = %.4f  EpsilonA = %% %.7f%n",yeniX,bagilHata);
        return yeniX;
    }
}
