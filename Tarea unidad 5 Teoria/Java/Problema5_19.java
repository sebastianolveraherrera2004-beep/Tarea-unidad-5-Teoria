import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_19 {
    static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    static int leer(String m)throws Exception{System.out.print(m);return Integer.parseInt(br.readLine());}
    public static void main(String[]args)throws Exception{
        Random r=new Random(); int n=leer("n: "), w=leer("w: "), x=leer("x: ");
        int[] a=new int[n]; int suma=0;
        System.out.println("Datos generados entre "+w+" y "+x+":");
        for(int i=0;i<n;i++){a[i]=w+r.nextInt(x-w+1); suma+=a[i]; System.out.print(a[i]+" ");}
        double media=(double)suma/n, sumc=0;
        System.out.println("\nObs\tDatos\t(xi-xmed)^2");
        for(int i=0;i<n;i++){double c=Math.pow(a[i]-media,2); sumc+=c; System.out.printf("%d\t%d\t%.8f%n",i+1,a[i],c);}
        double s=Math.sqrt(sumc/(n-1));
        System.out.printf("suma= %d %.8f%nxmed= %.3f%nS= %.4f%n",suma,sumc,media,s);
    }
}
