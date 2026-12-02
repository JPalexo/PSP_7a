# Program 7 - EJECUCION

En la ruta `PSP\Program7`.


## Compilar

```bat
mvn -q clean compile
```

## Una prueba a la vez (1, 2, 3 o 4)

```bat
java -cp target/classes App 1
```

Resultado:

```
Test 1
r = 0.954496574
r2 = 0.911063710
tail area = 1.775192E-05
b0 = -22.552533
b1 = 1.727932
yk = 644.429384
Range = 230.001776
UPI = 874.431159
LPI = 414.427608
```

Sin numero corre las cuatro: `java -cp target/classes App`.
Cada prueba deja su resultado en `data/out_testN.txt`.

## Todas las pruebas JUnit

```bat
mvn test
```

Debe decir `Tests run: 63, Failures: 0, Errors: 0`.

Los mensajes "Ocurrio un error al leer el archivo" y "Ocurrio un error al
escribir el archivo" que salen en medio NO son fallas: son pruebas que
provocan el error a proposito para probar los `catch` de `Input` y `Output`.

## Cobertura al 100 %

```bat
mvn verify
```

Resultado esperado: `All coverage checks have been met` y `BUILD SUCCESS`.
El reporte se guarda en: `target/site/jacoco/index.html`.

## Clases

| Clase | Que hace |
|---|---|
| `App` | `main`: corre la prueba 1, 2, 3 o 4, o las cuatro |
| `Logic` | Lee los archivos de cada prueba, llama a todo y escribe el resultado; integra con Simpson |
| `EstimacionCorLineal` | b0, b1, r, r2 y yk (del 3a) |
| `Nodo`, `ListaEnlazada` | Lista enlazada de pares (x, y) (del 3a) |
| `Input`, `Data` | Leen un archivo y lo separan por renglon (del 3a) |
| `Significance` | x de significancia y tail area = 1 - 2p |
| `PredictionInterval` | sigma, Range (con t(0.35) del 6a), UPI y LPI |
| `SearchX` | Busca el x para un p dado (del 6a) |
| `SimpsonIntegration` | Una pasada de Simpson (del 5a) |
| `GammaFunction` | Gamma para enteros y para mitades |
| `Output` | Escribe el resultado en un archivo |

## Datos (`data/`)

| Prueba | x | y | xk |
|---|---|---|---|
| 1 | `proxy_estimado.txt` | `real_modificado.txt` | `xk.txt` (386) |
| 2 | `proxy_estimado.txt` | `horas_reales.txt` | `xk.txt` (386) |
| 3 | `mis_proxy.txt` | `mis_loc.txt` | `mi_xk.txt` (400) |
| 4 | `mis_proxy.txt` | `mis_horas.txt` | `mi_xk.txt` (400) |

## Los tests 1 y 2 (Tabla 2 del 7a)

| Parametro | Test 1 PDF | Test 1 programa | Test 2 PDF | Test 2 programa |
|---|---|---|---|---|
| r | 0.954496574 | 0.954496574 | 0.933306898 | 0.933306898 |
| r2 | 0.91106371 | 0.911063710 | 0.871061766 | 0.871061766 |
| tail area | 1.77517E-05 | 1.775192E-05 | 7.98203E-05 | 7.982103E-05 |
| b0 | -22.55253275 | -22.552533 | -4.038881575 | -4.038882 |
| b1 | 1.727932426 | 1.727932 | 0.16812665 | 0.168127 |
| yk | 644.4293838 | 644.429384 | 60.85800528 | 60.858005 |
| Range | 230.0017197 | 230.001776 | 27.55764748 | 27.557654 |
| UPI | 874.4311035 | 874.431159 | 88.41565276 | 88.415659 |
| LPI | 414.427664 | 414.427608 | 33.3003578 | 33.300351 |

Range, UPI y LPI cambian en el cuarto decimal por la precision de t(0.35).

## Jenkins

El pipeline (`Jenkinsfile`) tiene tres etapas: Build compila, Test corre
`mvn verify` y Deliver corre el programa. Se ve en `http://localhost:8080`.
