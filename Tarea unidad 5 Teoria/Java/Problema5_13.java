import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_13 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); public static void main(String[]args)throws Exception{System.out.print("n: "); int n=Integer.parseInt(br.readLine()); int[] a=new int[n]; System.out.println("Dame los "+n+" numeros:"); for(int i=0;i<n;i++)a[i]=Integer.parseInt(br.readLine()); int mayor=-1,pos=0; System.out.println("Diferencia entre consecutivos"); for(int i=0;i<n-1;i++){int d=Math.abs(a[i+1]-a[i]); System.out.println(d); if(d>mayor){mayor=d; pos=i;}} System.out.println("La diferencia mayor es "+mayor+" y esta entre el "+a[pos]+" y "+a[pos+1]); } }
