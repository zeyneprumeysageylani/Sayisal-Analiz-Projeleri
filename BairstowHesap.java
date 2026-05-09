import java.util.Scanner;

public class BairstowHesap {
    public static void main(String[] args) {
        Scanner giris=new Scanner(System.in);
        System.out.println("Maksimum iterasyon sayısını giriniz: ");
        int maxit= giris.nextInt();
        System.out.println("Tolerans hatasını giriniz: ");
        double toleransHatasi= giris.nextDouble();
        System.out.println("Polinomun derecesini giriniz: ");
        int derece=giris.nextInt();
        double [] a=new double[derece+1];
        for (int i =0; i <=derece; i++) {
            System.out.println("x^"+(derece-i)+"teriminin katsayısını giriniz: ");
            a[derece-i]= giris.nextDouble();
        }
        BairstowMetodu(derece,a,maxit,toleransHatasi);
    }

    public static double BairstowMetodu(int derece,double[] a,int maxit,double toleransHatasi){
        double x1=0,x2=0;
        int iterasyonSayisi=0;
        double epsilon_r=100;
        double epsilon_s=100;
        System.out.println("iter     r      s     delta_r      delta_s     xRoot1    xRoot2   epsilon_r(%) epsilon_s(%) ");
        System.out.println("------+------+------+-----------+------------+---------+---------+-------------+-------------");
        while (derece>=3){

        double[] b=new double[derece+1];
        double[] c=new double[derece+1];
        double r=-1+2*Math.random();
        double s=-1+2*Math.random();

        while (iterasyonSayisi<maxit&&(Math.abs(epsilon_s)>toleransHatasi||Math.abs(epsilon_r)>toleransHatasi)){

            b[derece] = a[derece];
            b[derece - 1] = a[derece - 1] + r * b[derece];
            for (int i = derece - 2; i >= 0; i--) {
                b[i] = a[i] + r * b[i + 1] + s * b[i + 2];
            }
            c[derece] = b[derece];
            c[derece - 1] = b[derece - 1] + r * c[derece];
            for (int i = derece - 2; i >= 1; i--) {
                c[i] = b[i] + r * c[i + 1] + s * c[i + 2];
            }
            //c2*dr+c3*ds=-b1//(*c1)
            //c1dr+c2ds=-b0//(*c2)
            double ds = (c[2] * b[0] - c[1] * b[1]) / (c[1] * c[3] - c[2] * c[2]);
            double dr = (-b[0] - c[2] * ds) / c[1];
            epsilon_r = dr / r * 100;
            epsilon_s = ds / s * 100;
            r+=dr;
            s+=ds;
            if (Math.pow(r,2)+4*s>=0){
             x1=(r+Math.sqrt(r*r+4*s))/2;
             x2=(r-Math.sqrt(r*r+4*s))/2;}
            System.out.printf("%6d %10.6f %10.6f %12.6f %12.6f %15.6f %15.6f %15.6f %15.6f\n",(iterasyonSayisi+1),r,s,dr,ds,x1,x2,epsilon_r,epsilon_s);

            iterasyonSayisi++;
        }  System.out.println("------+------+------+-----------+------------+---------+---------+-------------+-------------");
            System.out.println();
            System.out.printf("xRoot1: %-10.6f xRoot2: %-10.6f epsilon_r: %% %-10.6f epsilon_s: %% %-10.6f\n",
                    x1, x2, epsilon_r, epsilon_s);
        Quadroot(r,s);
        for (int i = 0; i <= derece-2; i++) {
                a[i]=b[i+2];
            }
        derece=derece-2;
        }    if (derece==2){
            Quadroot(-a[1] / a[2], -a[0] / a[2]);

        }
        else if (derece==1){
            System.out.println("Son Reel Kök: "+(-a[0]/a[1]));
        }

//        System.out.println("xRoot1:"+x1+"   xRoot2:"+x2+"epsilon_r:"+epsilon_r+"   epsilon_s:"+epsilon_s);
        return 0.0;
    }
    public static void Quadroot(double r,double s){
double diskriminant=r*r+4*s;
if (diskriminant==0){

    double kok=r/2;
    System.out.println("Çakışık kök: "+kok);
} else if (diskriminant<0) {
    double reelKisim=(r/(2));
    double sanalKisim=(Math.sqrt(-1*diskriminant)/(2));;
    System.out.printf("Karmaşık Kök1: %.6f + %.6fi\n ",reelKisim,sanalKisim);
    System.out.printf("Karmaşık Kök2: %.6f - %.6fi\n ",reelKisim,sanalKisim);

}
else {
    double kok1=(r+Math.sqrt(diskriminant))/2;
    double kok2=(r-Math.sqrt(diskriminant))/2;
    System.out.printf("Reel Kök1: %.6f\n ",kok1);
    System.out.printf("Reel Kök2: %.6f\n",kok2);
}
    }
}
