Proceso Ejemplo5_2
    Dimension bases[7], resultados[7]
    bases[0]<-12; bases[1]<-0; bases[2]<-2; bases[3]<-5; bases[4]<-6; bases[5]<-7; bases[6]<-10
    i <- 0
    Mientras i < 7 Hacer
        Si bases[i] MOD 2 = 0 Entonces
            resultados[i] <- bases[i]^2
        SiNo
            resultados[i] <- bases[i]^3
        FinSi
        i <- i + 1
    FinMientras
    Escribir "El arreglo resultados queda con los valores"
    Para i <- 0 Hasta 6 Hacer
        Escribir resultados[i]
    FinPara
FinProceso
