Proceso Problema5_5
 Dimension A[4,7]
 Para f<-0 Hasta 3 Hacer
  Para c<-0 Hasta 6 Hacer A[f,c]<-Aleatorio(10,99) FinPara
 FinPara
 Escribir "Los numeros generados en el arreglo son:"
 Para f<-0 Hasta 3 Hacer
  Para c<-0 Hasta 6 Hacer Escribir Sin Saltar A[f,c], "	" FinPara
  Escribir ""
 FinPara
 Escribir Sin Saltar "Renglon inicial: "; Leer f
 Escribir Sin Saltar "Columna inicial: "; Leer c
 Escribir Sin Saltar "Cuantas veces hacer el recorrido: "; Leer n
 Escribir "Los numeros por los que se paso son:"
 Para i<-1 Hasta n Hacer
  Escribir Sin Saltar A[f,c], " "
  f <- (f+1) MOD 4
  c <- (c+1) MOD 7
 FinPara
FinProceso
