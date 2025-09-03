# Taller de Aplicaciones Móviles – Semana 3 (Starter)

Este repositorio contiene un paquete base para tu actividad formativa de la **Semana 3**.
Incluye:
- `src/NombreEdad.java`: programa básico que solicita **nombre** y **edad**.
- `src/VehiculoApp.java`: programa que solicita **marca**, **modelo**, **cilindrada**, **tipo de combustible** y **capacidad en pasajeros**.

---

## 1) Requisitos previos

- **JDK 8** (Java SE Development Kit 8). Descárgalo e instálalo.
- Configura la variable de entorno **PATH** para que incluya la carpeta `bin` del JDK.
- Verifica instalación:
  ```
  java -version
  javac -version
  ```

## 2) Compilación y ejecución (Windows/macOS/Linux)

Opción A (entrar a la carpeta `src` y compilar ahí):
```bash
cd src
javac NombreEdad.java
java NombreEdad

javac VehiculoApp.java
java VehiculoApp
```

Opción B (compilar desde el directorio raíz usando ruta a `src` y classpath):
```bash
javac src/NombreEdad.java
javac src/VehiculoApp.java
java -cp src NombreEdad
java -cp src VehiculoApp
```

## 3) Caso de estudio (tarifa de despacho)

**Reglas:**  
- Compra ≥ 50.000 CLP ⇒ despacho **gratis**.  
- 25.000–49.999 CLP ⇒ **$150/km**.  
- < 25.000 CLP ⇒ **$300/km**.  
- Registro con cuenta Gmail (puedes simularlo con un campo de email y validar que contenga `@gmail.com`).

### Requisitos funcionales
1. Calcular el costo de despacho según el monto y los km.
2. Permitir ingreso de datos de compra y distancia.
3. (Simulado) Registro de usuario con email Gmail.
4. Mostrar cotización final en pantalla.

### Requisitos no funcionales
- **Usabilidad:** mensajes claros en consola.
- **Rendimiento:** respuesta en < 1s para entradas típicas.
- **Confiabilidad:** validaciones básicas (montos y km positivos).
- **Compatibilidad:** JDK 8, ejecución por línea de comandos.

### Historias de usuario
- **HU1**: Como cliente, quiero ingresar mi **monto de compra** y **kms** para conocer el costo de despacho.  
  **Criterios de aceptación:** si monto ≥ 50.000, costo = 0; si está entre 25.000–49.999, costo = 150*km; si < 25.000, costo = 300*km.
- **HU2**: Como cliente, quiero registrar mi **email Gmail** para continuar con la compra.  
  **Criterios:** el correo debe contener `@gmail.com`.
- **HU3**: Como cliente, quiero ver un **resumen** de mi cotización para confirmar.

## 4) Estructura sugerida del repositorio

```
semana3_proyecto/
├─ src/
│  ├─ NombreEdad.java
│  └─ VehiculoApp.java
├─ docs/
│  └─ Informe_base.md
├─ .gitignore
└─ README.md
```

## 5) .gitignore (Java)
```
# Compilados
*.class
# Sistemas
.DS_Store
Thumbs.db
```

## 6) Cronograma inicial (GitHub Projects)
Crea un **Project (table/board)** con columnas: _To do_, _In progress_, _Done_.  
Tareas ejemplo:
- Instalar JDK 8 y configurar PATH.
- Crear repositorio y subir base.
- Implementar y probar NombreEdad.
- Implementar y probar VehiculoApp.
- Documentación: README, historias de usuario, requisitos.
- Armar informe en `docs/Informe_base.md` con capturas.

## 7) Entrega del informe
Usa el archivo `docs/Informe_base.md` como plantilla y llénalo con tus pasos (texto y capturas de pantalla). Convierte a Word/PDF si lo necesitas.
