import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_9 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); public static void main(String[]args)throws Exception{ System.out.print("De cuantos renglones quieres la figura de triangulo? "); int n=Integer.parseInt(br.readLine()); char[][] t=new char[n][]; for(int i=0;i<n;i++){ t[i]=new char[i+1]; Arrays.fill(t[i],'*'); } for(char[] fila:t){ for(char ch:fila) System.out.print(ch+" "); System.out.println(); } } }
