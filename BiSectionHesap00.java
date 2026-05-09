import java.util.Scanner;

public class BiSectionHesap00 {
    public static void main(String[] args) {
        Scanner giris=new Scanner(System.in);
        System.out.println("Alt değeri giriniz.");
        float altDeger=giris.nextFloat();
        System.out.println("Üst değeri giriniz.");
        float ustDeger=giris.nextFloat();
        System.out.println("Maksimum iterasyon sayısını giriniz.");
        int maxit=giris.nextInt();
        System.out.println("Durdurma kriterini giriniz:");
        float durdurma=giris.nextFloat();


//        falsePosition(altDeger,ustDeger,maxit,durdurma);
        biSect(altDeger,ustDeger,maxit,durdurma);

    }

    public static double biSect(double altDeger, double ustDeger, int maxit, double durdurma) {
        if (function(altDeger)*function(ustDeger)>0){
            System.out.println("Bu yöntem kullanılamaz.");
            return Double.NaN;
        }
        double eskiX=0;
        double yenix=0;
        double bagilHata=0;
        int iterasyonSayisi=0;
        do {
            eskiX=yenix;
            iterasyonSayisi++;
            yenix=(altDeger+ustDeger)/2;
            if (iterasyonSayisi>1){
                bagilHata=Math.abs((yenix-eskiX)/yenix)*100;
            }
            System.out.printf("%4d %15.7f %15.7f %15.7f %15.7f\n", iterasyonSayisi, altDeger, ustDeger, yenix, bagilHata);

            if (function(altDeger)*function(yenix)<0){
                altDeger=yenix;
            }else {
                ustDeger=yenix;
            }
        }while (durdurma<bagilHata&&iterasyonSayisi<maxit);
return yenix;
    }


//    public static double falsePosition(double altDeger,double ustDeger,int maxit,double durdurma){
//        if (function(altDeger)*function(ustDeger)>0){
//            System.out.println("Fonksiyon iki değerde de aynı işaretli olduğu için yer değiştirme yöntemi kullanılamaz!");
//            return Double.NaN;
//        }
//        double eskiX;
//        double yeniX=0;
//        int iterasyonSayisi=0;
//        double bagilHata=0;
//        do {
//            eskiX=yeniX;
//            iterasyonSayisi++;
//            yeniX=ustDeger-(function(ustDeger)*(altDeger-ustDeger))/(function(ustDeger)-function(altDeger));
//            if (iterasyonSayisi>1){
//                bagilHata=Math.abs((yeniX-eskiX)/yeniX)*100;
//            }
//            System.out.printf("%4d %15.7f %15.7f %15.7f %15.7f\n", iterasyonSayisi, altDeger, ustDeger, yeniX, bagilHata);
//            if (function(altDeger)*function(yeniX)<0){
//                ustDeger=yeniX;
//            }
//            else {
//                altDeger=yeniX;
//            }
//        }while (durdurma<bagilHata&&iterasyonSayisi<maxit);
//        return yeniX;
//    }












//    public static float falsePosition(double altDeger, double ustDeger, int maxit, double durdurma){
//float kok=0;
//float hata=0;
//float oncekiKok=0;
//if (function(altDeger)*function(ustDeger)>0){
//    System.out.println("Fonksiyon iki değerde de aynı işaretli olduğu için yer değiştirme yöntemi kullanılamaz!");
//return Float.NaN;
//}
//        for (int i = 1; i <= maxit; i++) {
//            oncekiKok=kok;
//            kok = (float) (ustDeger - (function(ustDeger) * (altDeger - ustDeger)) / (function(altDeger) - function(ustDeger)));
//           double fonksiyonDegeri=function(kok);
//            if (i > 1) {
//                hata = Math.abs((kok - oncekiKok) / kok) * 100;
//            }
//            System.out.printf("%4d %15.7f %15.7f %15.7f %15.7f\n", i, altDeger, ustDeger, kok, hata);
//            if (i > 1 && hata < durdurma) {
//                break;
//            }
//            if (function(altDeger) * function(kok) < 0) {
//                ustDeger = kok;
//            } else {
//                altDeger = kok;
//            }
//        }
//        System.out.println("-------------------+------------------+------------------+------------------+-------------------");
//        System.out.printf("Bulunan Sonuç: %.4f\n", kok);
//
//        return kok;
//    }
    public static double function(double x){
        return (668.06/x)*(1-Math.exp((-0.145843*x)))-40;
    }
}
