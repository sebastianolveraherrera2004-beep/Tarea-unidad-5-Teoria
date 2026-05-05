import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_12 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); public static void main(String[]args)throws Exception{Random r=new Random(); System.out.print("n: "); int n=Integer.parseInt(br.readLine()); int[][] m=new int[n][n]; int diag=0, mult=0; System.out.println("Matriz"); for(int i=0;i<n;i++){for(int j=0;j<n;j++){m[i][j]=r.nextInt(13); if(i==j)diag+=m[i][j]; if(j>i && m[i][j]%3==0)mult+=m[i][j]; System.out.print(m[i][j]+"	");}System.out.println();} System.out.println("Suma de la diagonal = "+diag); System.out.println("Suma de multiplos de 3 arriba de la diagonal = "+mult); } }
