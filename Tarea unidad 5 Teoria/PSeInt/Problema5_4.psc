Proceso Problema5_4
 Escribir Sin Saltar "Cuantas filas tiene el arreglo: "; Leer n
 Dimension decimal[n]
 Escribir "Bits generados aleatoriamente para cada fila son:"
 Para f<-0 Hasta n-1 Hacer
  cols <- Aleatorio(1,10)
  valor <- 0
  cadena <- ""
  Para c<-1 Hasta cols Hacer
   bit <- Aleatorio(0,1)
   cadena <- Concatenar(cadena, ConvertirATexto(bit))
   valor <- valor*2 + bit
  FinPara
  decimal[f] <- valor
  Escribir cadena, " equivale a ", decimal[f], " decimal"
 FinPara
FinProceso
