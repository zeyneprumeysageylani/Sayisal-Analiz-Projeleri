import java.util.Scanner;

public class PolynomialDeflation {
    public static void main(String[] args) {
        Scanner giris=new Scanner(System.in);
        System.out.println("Polinomun derecesini giriniz: ");
        int derece=giris.nextInt();
        double [] katsayilar=new double[derece+1];
//       System.out.println("Sırasıyla katsayıları giriniz: ");
        for (int i = derece; i >=0 ; i--) {
            System.out.println("x^"+i+"teriminin katsayısını giriniz: ");
            katsayilar[i]= giris.nextDouble();
        }
        System.out.println("Polinomun bildiğiniz bir kökünü giriniz: ");
        double kok= giris.nextDouble();
        System.out.println("n. dereceden polinomun katsayıları: ");
        for (int i = derece; i >=0; i--) {
            System.out.print(katsayilar[i]+" ");
        }
        System.out.println();
        double[] sonuc=dereceDusurme(derece,kok,katsayilar);
        System.out.println("Yeni polinomun katsayıları:");
        for (int i = derece-1; i >=0; i--) {
            System.out.print(sonuc[i]+" ");
        }
    }
    public static double[] dereceDusurme(int derece,double kok,double[] katSayilar){
        double [] yeniKatsayi=new double[derece];
       yeniKatsayi[derece-1]=katSayilar[derece];
        for (int i = derece-1; i >=1 ; i--) {
            yeniKatsayi[i-1]=katSayilar[i]+(yeniKatsayi[i]*kok);

        }
        return yeniKatsayi;
    }

}
