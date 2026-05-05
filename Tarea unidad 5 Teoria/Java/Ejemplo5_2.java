import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Ejemplo5_2 {
    public static void main(String[] args) {
        int[] bases={12,0,2,5,6,7,10}; int[] resultados=new int[bases.length]; int i=0;
        while(i<bases.length){ resultados[i]=(int)Math.pow(bases[i], bases[i]%2==0?2:3); i++; }
        System.out.println("El arreglo resultados queda con los valores");
        i=0; while(i<resultados.length){ System.out.println(resultados[i]); i++; }
    }
}
