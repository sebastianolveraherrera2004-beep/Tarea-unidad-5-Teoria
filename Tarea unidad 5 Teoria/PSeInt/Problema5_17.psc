Proceso Problema5_17
 Escribir Sin Saltar "No. de alumnos: "; Leer n
 Escribir Sin Saltar "No. de materias por alumno: "; Leer x
 Dimension nom[n], cal[n,x], prom[n]
 Para i<-0 Hasta n-1 Hacer
  Escribir Sin Saltar "Nombre: "; Leer nom[i]
  suma<-0
  Para j<-0 Hasta x-1 Hacer Escribir Sin Saltar "Calif ", j+1, ": "; Leer cal[i,j]; suma<-suma+cal[i,j] FinPara
  prom[i]<-Trunc(suma/x)
 FinPara
 Para i<-0 Hasta n-2 Hacer Para j<-0 Hasta n-2-i Hacer Si nom[j]>nom[j+1] Entonces aux<-nom[j]; nom[j]<-nom[j+1]; nom[j+1]<-aux FinSi FinPara FinPara
 Escribir "Tabla ordenada por nombre"
FinProceso
