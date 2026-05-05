Proceso Problema5_12
 Escribir Sin Saltar "n: "; Leer n
 Dimension M[n,n]
 diag<-0; mult<-0
 Escribir "Matriz"
 Para i<-0 Hasta n-1 Hacer
  Para j<-0 Hasta n-1 Hacer
   M[i,j]<-Aleatorio(0,12)
   Si i=j Entonces diag<-diag+M[i,j] FinSi
   Si j>i Y M[i,j] MOD 3=0 Entonces mult<-mult+M[i,j] FinSi
   Escribir Sin Saltar M[i,j], "	"
  FinPara
  Escribir ""
 FinPara
 Escribir "Suma de la diagonal = ", diag
 Escribir "Suma de multiplos de 3 arriba de la diagonal = ", mult
FinProceso
