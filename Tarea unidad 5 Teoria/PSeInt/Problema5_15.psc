Proceso Problema5_15
 Escribir Sin Saltar "Filas: "; Leer filas
 Escribir Sin Saltar "Columnas: "; Leer cols
 Dimension M[filas,cols]
 Para i<-0 Hasta filas-1 Hacer Para j<-0 Hasta cols-1 Hacer M[i,j]<-Aleatorio(-9,20) FinPara FinPara
 Escribir "Transpuesta:"
 Para c<-0 Hasta cols-1 Hacer
  Para f<-0 Hasta filas-1 Hacer Escribir Sin Saltar M[f,c], "	" FinPara
  Escribir ""
 FinPara
 Si filas=cols Entonces
  s<-0
  Para i<-0 Hasta filas-1 Hacer Si M[i,i] MOD 2 <> 0 Entonces s<-s+M[i,i] FinSi FinPara
  Escribir "Es cuadrada. Suma de impares de diagonal = ", s
 SiNo
  s<-0
  Para i<-0 Hasta filas-1 Hacer Para j<-0 Hasta cols-1 Hacer Si (i=0 O i=filas-1 O j=0 O j=cols-1) Y M[i,j] MOD 7=0 Entonces s<-s+M[i,j] FinSi FinPara FinPara
  Escribir "No es cuadrada. Suma de multiplos de 7 de periferia = ", s
 FinSi
FinProceso
