Proceso Problema5_16
 Escribir Sin Saltar "n: "; Leer n
 Escribir Sin Saltar "w: "; Leer w
 Escribir Sin Saltar "x: "; Leer x
 Dimension A[n], F[x-w+1]
 Para i<-0 Hasta x-w Hacer F[i]<-0 FinPara
 Para i<-0 Hasta n-1 Hacer A[i]<-Aleatorio(w,x); F[A[i]-w]<-F[A[i]-w]+1; Escribir Sin Saltar A[i], " " FinPara
 max<-0
 Para i<-0 Hasta x-w Hacer Si F[i]>max Entonces max<-F[i] FinSi FinPara
 Escribir ""; Escribir "Moda(s):"
 Para i<-0 Hasta x-w Hacer Si F[i]=max Entonces Escribir i+w, " se repite ", max, " veces" FinSi FinPara
FinProceso
