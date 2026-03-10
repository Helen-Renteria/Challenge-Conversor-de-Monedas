#  Conversor de Moneda - Challenge ONE | Java Back End

Proyecto desarrollado como parte del **Challenge ONE** de Alura Latam.

## Descripción

Aplicación de consola en Java que permite realizar conversiones entre diferentes monedas utilizando tasas de cambio en tiempo real, obtenidas de la API [ExchangeRate-API](https://www.exchangerate-api.com/).

##  Funcionalidades

- Conversión entre 6 monedas (USD, ARS, BRL, COP, CLP, BOB)
- 10 pares de conversión disponibles en el menú
- Historial de conversiones con marca de tiempo
- Menú interactivo en consola con validación de entradas
- Manejo de errores de red y API

##  Tecnologías utilizadas

- **Java 17+**
- **Gson 2.10.1** — para parsear respuestas JSON
- **java.net.http.HttpClient** — para solicitudes HTTP (nativo desde Java 11)
- **ExchangeRate-API** — fuente de tasas de cambio

## Estructura del proyecto

```
conversor-moneda/
├── src/
│   └── lad/com/alura/conversormoneda/
│       ├── ConversorApp.java        # Punto de entrada
│       ├── Conversor.java           # Menú y lógica de interacción
│       ├── ConsultaApiMoneda.java   # Cliente HTTP para la API
│       ├── ConversionResult.java    # Record de respuesta JSON
│       └── HistorialConversion.java # Record para historial
├── lib/
│   └── gson-2.10.1.jar              # Dependencia Gson
└── README.md
```


##  Ejemplo de uso

```
========================================
   Sea bienvenido/a al Conversor de Moneda   
========================================
 1)  Dólar            => Peso Argentino
 2)  Peso Argentino   => Dólar
 3)  Dólar            => Real Brasileño
...
Elija una opción válida: 3

Ingrese el monto en USD a convertir: 100
 Consultando tasa de cambio...

 100.00 USD = 512.35 BRL
   (Tasa de cambio: 1 USD = 5.1235 BRL)
```

## Extras implementados

- Historial de conversiones (opción 11)
- Marca de tiempo en cada conversión (`java.time`)
- Soporte para 5 monedas latinoamericanas + USD

## Autor

Desarrollado como parte del programa **Oracle Next Education (ONE)** — Alura Latam.
