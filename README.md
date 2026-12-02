# PSP 7a - Significancia e intervalo de prediccion

Programa 7 del curso PSP. Con n pares (x, y) calcula la correlacion r y r2,
la significancia de la correlacion (tail area), la regresion lineal b0 y b1,
la prediccion yk y el intervalo de prediccion del 70 % (Range, UPI, LPI).
Reutiliza la lista enlazada del programa 3 y la integracion de Simpson y la
busqueda de x de los programas 5 y 6.

## Requisitos

- Java 17 o mas
- Maven

## Como correrlo

```bat
mvn verify
java -cp target/classes App      (las 4 pruebas)
java -cp target/classes App 2    (solo la prueba 2)
```

## Pruebas

```bat
mvn test
```
