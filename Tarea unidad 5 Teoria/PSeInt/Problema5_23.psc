Proceso Problema5_23
 Dimension A[6]
 A[0]<-'1'; A[1]<-'5'; A[2]<-'3'; A[3]<-'8'; A[4]<-'6'; A[5]<-'2'
 cadena<-""
 Para i<-0 Hasta 5 Hacer cadena<-Concatenar(cadena,A[i]) FinPara
 numero<-ConvertirANumero(cadena)
 Escribir "La cadena es ", cadena
 Escribir "Convertido a numero y multiplicado por 2 es ", numero*2
FinProceso
