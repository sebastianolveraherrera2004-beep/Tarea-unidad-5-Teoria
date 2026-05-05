Proceso Problema5_18
 Escribir Sin Saltar "n: "; Leer n
 Dimension A[n]
 may<- -1; men<-51
 Para i<-0 Hasta n-1 Hacer A[i]<-Aleatorio(0,50); Si A[i]>may Entonces may<-A[i] FinSi; Si A[i]<men Entonces men<-A[i] FinSi; Escribir Sin Saltar A[i], " " FinPara
 Escribir ""
 Escribir Sin Saltar "Mayor = ", may, " en posicion: "
 Para i<-0 Hasta n-1 Hacer Si A[i]=may Entonces Escribir Sin Saltar i+1, " " FinSi FinPara
 Escribir ""
 Escribir Sin Saltar "Menor = ", men, " en posicion: "
 Para i<-0 Hasta n-1 Hacer Si A[i]=men Entonces Escribir Sin Saltar i+1, " " FinSi FinPara
FinProceso
