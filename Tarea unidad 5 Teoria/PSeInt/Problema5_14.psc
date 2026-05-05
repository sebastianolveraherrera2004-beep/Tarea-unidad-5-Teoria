Proceso Problema5_14
 Escribir Sin Saltar "Filas de A: "; Leer fa
 Escribir Sin Saltar "Columnas de A: "; Leer ca
 Escribir Sin Saltar "Filas de B: "; Leer fb
 Escribir Sin Saltar "Columnas de B: "; Leer cb
 Dimension A[fa,ca], B[fb,cb]
 Si ca <> fb Entonces
  Escribir "No es posible multiplicar las matrices"
 SiNo
  Dimension C[fa,cb]
  Para i<-0 Hasta fa-1 Hacer Para j<-0 Hasta ca-1 Hacer A[i,j]<-Aleatorio(-9,20) FinPara FinPara
  Para i<-0 Hasta fb-1 Hacer Para j<-0 Hasta cb-1 Hacer B[i,j]<-Aleatorio(-9,20) FinPara FinPara
  Para i<-0 Hasta fa-1 Hacer
   Para j<-0 Hasta cb-1 Hacer
    C[i,j]<-0
    Para k<-0 Hasta ca-1 Hacer C[i,j]<-C[i,j]+A[i,k]*B[k,j] FinPara
   FinPara
  FinPara
  Escribir "Matriz C calculada"
 FinSi
FinProceso
