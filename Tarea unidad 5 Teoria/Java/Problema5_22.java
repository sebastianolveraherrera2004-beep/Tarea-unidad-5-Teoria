import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_22 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); public static void main(String[]args)throws Exception{System.out.print("Para cuantos numeros deseas obtener su serie de Ulam: "); int n=Integer.parseInt(br.readLine()); int[] valores=new int[n]; int[][] series=new int[n][]; for(int i=0;i<n;i++){do{System.out.print("Ingresa valor (mayor que cero): "); valores[i]=Integer.parseInt(br.readLine());}while(valores[i]<=0); series[i]=ulam(valores[i]);} for(int i=0;i<n;i++){System.out.println("La serie Ulam de "+valores[i]+" es"); for(int v:series[i])System.out.print(v+" "); System.out.println();} } static int[] ulam(int x){int[] temp=new int[1000]; int c=0; while(true){temp[c++]=x; if(x==1)break; x=(x%2==0)?x/2:x*3+1;} return Arrays.copyOf(temp,c);} }
