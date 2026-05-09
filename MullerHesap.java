import java.util.Scanner;
public class MullerHesap {
    public static void main(String[] args) {
        Scanner giris=new Scanner(System.in);
        System.out.println("3 adet başlangıç değerini giriniz: ");
        double x1= giris.nextDouble();
        double x2= giris.nextDouble();
        double x3= giris.nextDouble();
        System.out.println("Maksimum iterasyon sayısını giriniz: ");
        int maxit= giris.nextInt();
        System.out.println("Tolerans hatasını giriniz: ");
        double toleransHatasi= giris.nextDouble();
        MullerMetod(x1,x2,x3,maxit,toleransHatasi);
    }
    public static double function(double x){
        return Math.pow(x,3)-2*x-5;
//        return Math.pow(x,3)-13*x-12;
    }
    public static double MullerMetod(double x0,double x1,double x2,int maxit,double toleransHatasi){
        double a,b,c,diskriminant,payda,kok=0,hata;
        int iterasyonSayisi=0;
        System.out.println("iter        xRoot          Yaklaşma Hata");
        do {
            iterasyonSayisi++;
            double adimAraligi0 = x1 - x0;
            double adimAraligi1 = x2 - x1;
            double delta0 = (function(x1) - function(x0)) / adimAraligi0;
            double delta1 = (function(x2) - function(x1)) / adimAraligi1;
            a = (delta1 - delta0) / (adimAraligi1 + adimAraligi0);
            b = a * adimAraligi1 + delta1;
            c = function(x2);
            if (b * b - 4 * a * c<0){
                System.out.println("Diskriminant negatif çıktı, yeniden deneyin!!!");
                break;
            }
            else {
                diskriminant=Math.sqrt(b * b - 4 * a * c);
            }
            if (Math.abs(b + diskriminant) > Math.abs(b - diskriminant)) {
                payda = b + diskriminant;
            } else {
                payda = b - diskriminant;
            }
            if (payda==0){
                System.out.println("Payda sıfır olamaz.");
                break;
            }
            kok = x2 + (-2 * c / payda);
            hata = Math.abs((kok - x2) / kok) * 100;
            System.out.printf("%4d %15.6f %15.6f\n", iterasyonSayisi,kok,hata);
         x0=x1;
         x1=x2;
         x2=kok;

        }while (iterasyonSayisi<maxit&&hata>toleransHatasi);
        System.out.println("Root= "+kok);
        return kok;
    }
}
