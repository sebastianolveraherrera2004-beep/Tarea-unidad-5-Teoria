import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_16 {
    static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    static int leer(String m)throws Exception{System.out.print(m);return Integer.parseInt(br.readLine());}
    public static void main(String[]args)throws Exception{
        Random r=new Random(); int n=leer("n: "), w=leer("w: "), x=leer("x: ");
        int[] a=new int[n]; int[] freq=new int[x-w+1];
        System.out.println("Datos generados entre "+w+" y "+x+":");
        for(int i=0;i<n;i++){a[i]=w+r.nextInt(x-w+1); freq[a[i]-w]++; System.out.print(a[i]+" ");}
        int max=0; for(int f:freq)if(f>max)max=f;
        System.out.println("\nModa(s):");
        for(int i=0;i<freq.length;i++)if(freq[i]==max)System.out.println((i+w)+" se repite "+max+" veces");
    }
}
