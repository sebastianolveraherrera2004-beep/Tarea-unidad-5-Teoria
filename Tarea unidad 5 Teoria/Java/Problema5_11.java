import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_11 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); public static void main(String[]args)throws Exception{ System.out.print("n: "); int n=Integer.parseInt(br.readLine()); String[] nombres=new String[n]; System.out.println("Dame los "+n+" nombres:"); for(int i=0;i<n;i++) nombres[i]=br.readLine().toUpperCase(); for(int i=0;i<n-1;i++) for(int j=0;j<n-1-i;j++) if(nombres[j].compareTo(nombres[j+1])>0){String aux=nombres[j]; nombres[j]=nombres[j+1]; nombres[j+1]=aux;} System.out.println("Ordenados"); for(String s:nombres) System.out.println(s); } }
