import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_4 {
 static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
 static int leer(String m)throws Exception{System.out.print(m);return Integer.parseInt(br.readLine());}
 public static void main(String[] args)throws Exception{ Random r=new Random(); int n=leer("Cuantas filas tiene el arreglo: "); int[][] bits=new int[n][]; int[] dec=new int[n];
  for(int f=0;f<n;f++){ int cols=1+r.nextInt(10); bits[f]=new int[cols]; int valor=0; for(int c=0;c<cols;c++){ bits[f][c]=r.nextInt(2); valor=valor*2+bits[f][c]; } dec[f]=valor; }
  System.out.println("Bits generados aleatoriamente para cada fila son:");
  for(int f=0;f<n;f++){ for(int b:bits[f]) System.out.print(b); System.out.println(" equivale a "+dec[f]+" decimal"); }
 }
}
