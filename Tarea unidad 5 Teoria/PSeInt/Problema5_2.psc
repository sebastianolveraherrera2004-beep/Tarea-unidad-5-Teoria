Proceso Problema5_2
 Dimension P[7,13]
 Para f<-0 Hasta 6 Hacer
  Para c<-0 Hasta 12 Hacer
   P[f,c]<-0
  FinPara
 FinPara
 P[0,6]<-1
 Para f<-1 Hasta 6 Hacer
  Para c<-0 Hasta 12 Hacer
   izq<-0; der<-0
   Si c>0 Entonces izq<-P[f-1,c-1] FinSi
   Si c<12 Entonces der<-P[f-1,c+1] FinSi
   P[f,c]<-izq+der
  FinPara
 FinPara
 Para f<-0 Hasta 6 Hacer
  Para c<-0 Hasta 12 Hacer
   Escribir Sin Saltar P[f,c], "	"
  FinPara
  Escribir ""
 FinPara
FinProceso
