import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_14 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); static int leer(String m)throws Exception{System.out.print(m);return Integer.parseInt(br.readLine());} public static void main(String[]args)throws Exception{Random r=new Random(); int fa=leer("Filas de A: "), ca=leer("Columnas de A: "), fb=leer("Filas de B: "), cb=leer("Columnas de B: "); int[][] A=new int[fa][ca],B=new int[fb][cb]; for(int i=0;i<fa;i++)for(int j=0;j<ca;j++)A[i][j]=-9+r.nextInt(30); for(int i=0;i<fb;i++)for(int j=0;j<cb;j++)B[i][j]=-9+r.nextInt(30); if(ca!=fb){System.out.println("No es posible multiplicar las matrices");return;} int[][] C=new int[fa][cb]; for(int i=0;i<fa;i++)for(int j=0;j<cb;j++)for(int k=0;k<ca;k++)C[i][j]+=A[i][k]*B[k][j]; imprimir("Matriz A",A); imprimir("Matriz B",B); imprimir("Matriz C",C);} static void imprimir(String t,int[][]m){System.out.println(t); for(int[] f:m){for(int v:f)System.out.print(v+"	");System.out.println();}} }
