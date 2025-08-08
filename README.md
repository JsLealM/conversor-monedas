# 💱 Conversor de Monedas en Java

Este es un proyecto de consola en Java que permite convertir montos entre diferentes monedas utilizando la API de [ExchangeRate-API](https://www.exchangerate-api.com/). Es una aplicación sencilla pero bien estructurada con paquetes organizados y uso de programación orientada a objetos.

---

## 📌 Funcionalidades

- Conversión entre pares de monedas (USD, ARS, BRL, COP)
- Consumo de una API REST usando `HttpClient`
- Análisis y visualización del resultado en consola
- Manejo básico de errores y entradas del usuario
- Uso de `Gson` para parsear JSON

---

## 📁 Estructura del proyecto

```
conversor-monedas/
├── lib/
│   └── gson-2.13.1.jar
├── src/
│   ├── calculos/
│   │   └── Conversion.java
│   ├── http/
│   │   └── ConsultaConversion.java
│   ├── modelos/
│   │   ├── Moneda.java
│   │   └── MonedApi.java
│   └── principal/
│       └── Principal.java
└── README.md
```

---

## 🛠️ Requisitos

- Java JDK 11 o superior
- Conexión a Internet (para hacer las consultas)
- [ExchangeRate-API](https://www.exchangerate-api.com/) key gratuita
- IDE recomendado: IntelliJ IDEA o VS Code

---

## 🚀 Instrucciones de ejecución

1. **Clona este repositorio:**

```bash
git clone https://github.com/JsLealM/conversor-monedas.git
cd conversor-monedas
```

2. **Agrega la librería Gson al proyecto**  
   Si usas línea de comandos, asegúrate de incluirla en el classpath:

```bash
javac -cp "lib/gson-2.13.1.jar" -d out src/**/*.java
java -cp "lib/gson-2.13.1.jar;out" principal.Principal
```

> 📝 Si usas IntelliJ, ve a `File > Project Structure > Libraries` y agrega el archivo `gson-2.13.1.jar`.

---

## 🔐 API KEY

Este proyecto usa una API key de [ExchangeRate-API](https://www.exchangerate-api.com/).  
**Debes obtener tu propia key gratuita** y reemplazarla en el archivo:

📄 `ConsultaConversion.java` (línea aproximada 10):

```java
URI direccion = URI.create("https://v6.exchangerate-api.com/v6/YOUR-API-KEY/pair/" + monedaPrincipal + "/" + monedaConvertir + "/");
```

⚠️ **Reemplaza `YOUR-API-KEY` con tu clave personal.**

---

## 📚 Créditos

Proyecto desarrollado por **JsLealM**, basado en ejercicios de Alura Latam y extendido con funcionalidades extra.

---

## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Puedes usarlo, modificarlo y distribuirlo libremente.