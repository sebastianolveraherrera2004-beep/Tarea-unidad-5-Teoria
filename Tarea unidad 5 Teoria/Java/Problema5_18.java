import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_18 {
    static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[]args)throws Exception{
        Random r=new Random(); System.out.print("n: "); int n=Integer.parseInt(br.readLine());
        int[] a=new int[n]; int may=-1,men=51;
        System.out.println("Valores generados:");
        for(int i=0;i<n;i++){a[i]=r.nextInt(51); if(a[i]>may)may=a[i]; if(a[i]<men)men=a[i]; System.out.print(a[i]+" ");}
        System.out.print("\nMayor = "+may+" en posicion: ");
        for(int i=0;i<n;i++)if(a[i]==may)System.out.print((i+1)+" ");
        System.out.print("\nMenor = "+men+" en posicion: ");
        for(int i=0;i<n;i++)if(a[i]==men)System.out.print((i+1)+" ");
        System.out.println();
    }
}
