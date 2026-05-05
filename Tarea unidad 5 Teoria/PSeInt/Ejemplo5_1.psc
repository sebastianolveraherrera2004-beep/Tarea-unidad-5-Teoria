Proceso Ejemplo5_1
    Dimension calorias[7]
    suma <- 0
    Escribir "Captura las calorias consumidas cada dia"
    Para i <- 0 Hasta 6 Hacer
        Escribir Sin Saltar "Dia ", i+1, ": "
        Leer calorias[i]
        suma <- suma + calorias[i]
    FinPara
    Escribir "Informacion leida en orden inverso"
    Para i <- 6 Hasta 0 Con Paso -1 Hacer
        Escribir Sin Saltar calorias[i], " "
    FinPara
    Escribir ""
    Escribir "El promedio de calorias quemadas es = ", suma/7
FinProceso
