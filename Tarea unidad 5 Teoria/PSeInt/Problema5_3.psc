Proceso Problema5_3
 Para f<-0 Hasta 6 Hacer
  Para e<-0 Hasta 6-f Hacer Escribir Sin Saltar "  " FinPara
  val<-1
  Para c<-0 Hasta f Hacer
   Escribir Sin Saltar val, "   "
   Si c < f Entonces val <- val * (f-c) / (c+1) FinSi
  FinPara
  Escribir ""
 FinPara
FinProceso
