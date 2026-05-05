Proceso Problema5_21
 N<-4
 Para f<-0 Hasta N-1 Hacer
  columnas<-N+2*f
  Para c<-1 Hasta columnas Hacer
   v<-Aleatorio(50,99)
   Si f MOD 2=0 Entonces Si v MOD 2<>0 Entonces v<-v+1 FinSi SiNo Si v MOD 2=0 Entonces v<-v+1 FinSi FinSi
   Si v>99 Entonces v<-v-2 FinSi
   Escribir Sin Saltar v, " "
  FinPara
  Escribir ""
 FinPara
FinProceso
