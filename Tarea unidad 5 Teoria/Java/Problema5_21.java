import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_21 { public static void main(String[]args){ meter_nums_en_matriz(4); } static void meter_nums_en_matriz(int N){Random r=new Random(); int[][] m=new int[N][]; for(int f=0;f<N;f++){m[f]=new int[N+2*f]; for(int c=0;c<m[f].length;c++){int v=50+r.nextInt(50); if(f%2==0 && v%2!=0)v++; if(f%2!=0 && v%2==0)v++; if(v>99)v-=2; m[f][c]=v;}} for(int[] fila:m){for(int v:fila)System.out.print(v+" ");System.out.println();} } }
