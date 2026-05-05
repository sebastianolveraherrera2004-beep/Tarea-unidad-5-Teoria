Proceso Problema5_22
 Escribir Sin Saltar "Para cuantos numeros deseas obtener su serie de Ulam: "; Leer n
 Para i<-1 Hasta n Hacer
  Repetir Escribir Sin Saltar "Ingresa valor (mayor que cero): "; Leer x Hasta Que x>0
  Escribir "La serie Ulam de ", x, " es"
  Mientras x<>1 Hacer
   Escribir Sin Saltar x, " "
   Si x MOD 2=0 Entonces x<-x/2 SiNo x<-x*3+1 FinSi
  FinMientras
  Escribir 1
 FinPara
FinProceso
