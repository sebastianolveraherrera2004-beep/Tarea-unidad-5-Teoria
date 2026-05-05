import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_2 {
 public static void main(String[] args){ int[][] p=new int[7][13]; p[0][6]=1;
  for(int f=1;f<p.length;f++) for(int c=0;c<p[f].length;c++){ int izq=(c>0)?p[f-1][c-1]:0; int der=(c<p[f].length-1)?p[f-1][c+1]:0; p[f][c]=izq+der; }
  for(int[] fila:p){ for(int v:fila) System.out.print(v+"	"); System.out.println(); }
 }
}
