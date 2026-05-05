import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.Arrays;

public class Problema5_6 { public static void main(String[]args){ int[][] arr={ {1,9,5,-2,-2,0}, {1,3,12,76}, {9,5,7,80,45,34,26,12,45,-1,-9}, {5,7,2} }; for(int r=0;r<arr.length;r++){ int uno=arr[r][0], dos=arr[r][0]; for(int c=1;c<arr[r].length;c++){ if(uno>arr[r][c]) uno=arr[r][c]; if(dos<arr[r][c]) dos=arr[r][c]; System.out.println(uno+" "+dos); } } } }
