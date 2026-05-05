import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_3 { public static void main(String[] args){
 for(int f=0;f<7;f++){ for(int e=0;e<6-f;e++) System.out.print("  "); int val=1; for(int c=0;c<=f;c++){ System.out.print(val+"   "); val=val*(f-c)/(c+1); } System.out.println(); }
} }
