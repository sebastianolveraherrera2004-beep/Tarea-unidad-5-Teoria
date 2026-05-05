Proceso Problema5_19
 Escribir Sin Saltar "n: "; Leer n
 Escribir Sin Saltar "w: "; Leer w
 Escribir Sin Saltar "x: "; Leer x
 Dimension A[n]
 suma<-0
 Para i<-0 Hasta n-1 Hacer A[i]<-Aleatorio(w,x); suma<-suma+A[i]; Escribir Sin Saltar A[i], " " FinPara
 media<-suma/n; sumc<-0
 Para i<-0 Hasta n-1 Hacer c<-(A[i]-media)^2; sumc<-sumc+c; Escribir i+1, " ", A[i], " ", c FinPara
 S<-Raiz(sumc/(n-1))
 Escribir "xmed= ", media
 Escribir "S= ", S
FinProceso
