import java.util.Scanner;

public class ikinciDereceKokBulma {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Köklerini istediğiniz denklem ax² + bx + c = 0 şeklinde olmalıdır. a,b,c katsayılarını girmeniz yeterlidir.");
        System.out.println("a sayısını giriniz: ");
        double a=scanner.nextDouble();
        System.out.println("b sayısını giriniz: ");
        double b=scanner.nextDouble();
        System.out.println("c sayısını giriniz: ");
        double c=scanner.nextDouble();

        double delta=(b*b)-(4*a*c);
        if (delta>0){
            System.out.println("Denklem iki reel köke sahiptir.");
            double birinciReelKok=(-b+Math.sqrt(delta))/(2*a);
            double ikinciReelKok=(-b-Math.sqrt(delta))/(2*a);
            System.out.println("Denklemin birinci reel kökü:"+birinciReelKok);
            System.out.println("Denklemin ikinci reel kökü: "+ikinciReelKok);
        }
        if (delta==0){
            System.out.println("Denklem çakışık köke sahiptir: ");
           double kok=(-1*b)/(2*a);
            System.out.println("Denklemin kökü: "+kok);
        }
        if (delta<0){
            System.out.println("Denklem reel köke sahip değildir.");
            double reelKisim=(-1*b/(2*a));
            double sanalKisim=(Math.sqrt(-1*delta)/(2*a));
            System.out.println("Denklemin birinci karmaşık kökü: "+reelKisim+"+"+sanalKisim+"i");
            System.out.println("Denklemin ikinci karmaşık kökü: "+reelKisim+"-"+sanalKisim+"i");
        }

    }}
