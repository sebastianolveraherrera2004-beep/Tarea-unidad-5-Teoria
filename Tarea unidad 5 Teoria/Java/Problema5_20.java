import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_20 { static BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); static int val(char ch){ch=Character.toUpperCase(ch); return ch>='0'&&ch<='9'?ch-'0':ch-'A'+10;} static char dig(int v){return (char)(v<10?'0'+v:'A'+v-10);} public static void main(String[]args)throws Exception{System.out.print("Base: "); int base=Integer.parseInt(br.readLine()); System.out.print("Sumando A: "); String A=br.readLine().toUpperCase(); System.out.print("Sumando B: "); String B=br.readLine().toUpperCase(); int max=Math.max(A.length(),B.length()); A=String.format("%"+max+"s",A).replace(' ','0'); B=String.format("%"+max+"s",B).replace(' ','0'); StringBuilder res=new StringBuilder(); int acarreo=0; for(int i=max-1;i>=0;i--){int suma=val(A.charAt(i))+val(B.charAt(i))+acarreo; res.append(dig(suma%base)); acarreo=suma/base;} if(acarreo>0)res.append(dig(acarreo)); System.out.println("0"+A); System.out.println("0"+B); System.out.println(res.reverse().toString()); } }
