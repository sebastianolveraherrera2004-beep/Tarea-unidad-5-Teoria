Proceso Problema5_13
 Escribir Sin Saltar "n: "; Leer n
 Dimension A[n]
 Escribir "Dame los ", n, " numeros:"
 Para i<-0 Hasta n-1 Hacer Leer A[i] FinPara
 mayor<- -1; pos<-0
 Escribir "Diferencia entre consecutivos"
 Para i<-0 Hasta n-2 Hacer
  d<-Abs(A[i+1]-A[i])
  Escribir d
  Si d>mayor Entonces mayor<-d; pos<-i FinSi
 FinPara
 Escribir "La diferencia mayor es ", mayor, " y esta entre el ", A[pos], " y ", A[pos+1]
FinProceso
