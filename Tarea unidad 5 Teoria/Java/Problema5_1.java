import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_1 {
 public static void main(String[] args){ Random r=new Random(); int[][] a=new int[6][5];
  for(int c=0;c<a[0].length;c++) for(int f=0;f<a.length;f++) a[f][c]=100+r.nextInt(801);
  for(int f=0;f<a.length;f++){ for(int c=0;c<a[f].length;c++) System.out.print(a[f][c]+"	"); System.out.println(); }
 }
}
