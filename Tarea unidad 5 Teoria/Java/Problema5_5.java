import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_5 {
 static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
 static int leer(String m)throws Exception{System.out.print(m);return Integer.parseInt(br.readLine());}
 static void generar(int[][] a){Random r=new Random(); for(int f=0;f<a.length;f++)for(int c=0;c<a[f].length;c++)a[f][c]=10+r.nextInt(90);}
 static void imprimir_arreglo(int[][] a){for(int[] fila:a){for(int v:fila)System.out.print(v+"	");System.out.println();}}
 static void imprimir_recorrido(int[][] a,int f,int c,int n){for(int i=0;i<n;i++){System.out.print(a[f][c]+" "); f=(f+1)%a.length; c=(c+1)%a[0].length;}System.out.println();}
 public static void main(String[]args)throws Exception{int[][] a=new int[4][7]; generar(a); System.out.println("Los numeros generados en el arreglo son:"); imprimir_arreglo(a); int f=leer("Renglon inicial: "); int c=leer("Columna inicial: "); int n=leer("Cuantas veces hacer el recorrido: "); System.out.println("Los numeros por los que se paso son:"); imprimir_recorrido(a,f,c,n);}
}
