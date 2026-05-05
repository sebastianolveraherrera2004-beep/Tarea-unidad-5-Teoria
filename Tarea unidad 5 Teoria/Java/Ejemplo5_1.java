import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Ejemplo5_1 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static int leerEntero(String m) throws Exception { System.out.print(m); return Integer.parseInt(br.readLine()); }
    public static void main(String[] args) throws Exception {
        int[] calorias = new int[7]; int suma=0;
        System.out.println("Captura las calorias consumidas cada dia");
        for(int i=0;i<calorias.length;i++){ calorias[i]=leerEntero("Dia "+(i+1)+": "); suma+=calorias[i]; }
        System.out.println("Informacion leida en orden inverso");
        for(int i=calorias.length-1;i>=0;i--) System.out.print(calorias[i]+" ");
        System.out.println("\nEl promedio de calorias quemadas es = "+((float)suma/calorias.length));
    }
}
