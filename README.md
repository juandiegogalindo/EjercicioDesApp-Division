# DesarrolloAplicaciones - División Interactiva
 
## 1. Nombre del Proyecto
 
**DesarrolloAplicaciones - División Interactiva**
 
Este proyecto consiste en la implementación de una aplicación de escritorio en **Java** con interfaz gráfica (Swing), desarrollada en **NetBeans**, que permite realizar operaciones de división entre dos números ingresados por el usuario, como parte de un ejercicio introductorio de desarrollo de aplicaciones con interfaces gráficas.
 
## 2. Características
 
- Aplicación de escritorio en **Java Swing** con interfaz gráfica interactiva.
- Arquitectura organizada bajo el patrón **MVC** (Modelo - Vista - Controlador).
- Permite ingresar dividendo y divisor mediante campos de texto (`JTextField`).
- Selección del tipo de operación mediante botones de radio (`JRadioButton` agrupados en un `ButtonGroup`): División Real, Módulo y Cociente.
- Validación básica para evitar la división entre cero.
- Interfaz dividida en paneles independientes (Operandos, Operadores, Resultado) para facilitar la lectura del código y el diseño visual.
- Aplicación de conceptos de programación orientada a objetos y manejo de eventos (`ActionListener`).


## 3. Instalación
 
### Requisitos Previos
 
1. **Java JDK 8 o superior** instalado y configurado en el sistema.
2. **Git** para clonar el repositorio.
3. IDE recomendado: **NetBeans** (el proyecto fue creado y estructurado en este IDE).

### Pasos de Instalación 
1. Clonar el repositorio en tu máquina local:
```bash
git clone https://github.com/juandiegogalindo/DesarrolloAplicaciones-DivisionInteractiva.git
```
2. Abrir el proyecto en NetBeans (u otro IDE compatible con proyectos Java).
3. Ejecutar la clase principal `InterfazApp.java`, ubicada en el paquete `interfaz`, ya sea desde el IDE o por consola:
```bash
javac -d bin src/mundo/*.java src/controlador/*.java src/interfaz/*.java
java -cp bin interfaz.InterfazApp
```
 
## 4. Tecnologías Utilizadas
 
1. **Java** — Lenguaje de programación principal.
2. **Java Swing** — Librería para la construcción de la interfaz gráfica.
3. **NetBeans** — IDE utilizado para el diseño y desarrollo del proyecto.
4. **Git / GitHub** — Control de versiones y alojamiento de código.
## 5. Teoría del Juego en Base a la Programación
 
El ejercicio se basa en la ejecución de operaciones aritméticas elementales entre dos números, específicamente la división, integrada dentro de una interfaz gráfica interactiva.
Desde el punto de vista programático:
 
1. **Entrada de datos:**
El usuario ingresa dos valores numéricos a través de campos de texto, correspondientes al dividendo y al divisor, gestionados por el panel `PanelDatos`.
2. **Selección de la operación:**
Mediante botones de radio agrupados (`PanelDatos2`), el usuario elige entre tres variantes de la operación: división real (con decimales), módulo (resto de la división) y cociente (parte entera).
3. **Operación aritmética:**
Al presionar el botón "Ejecutar" (`PanelDatos3`), se capturan los valores ingresados y, según la opción seleccionada, se aplica el operador correspondiente (`/`, `%`, o conversión a `double` para obtener decimales).
4. **Salida de resultados:**
El resultado se muestra directamente en la interfaz gráfica, en un campo de texto no editable, sin necesidad de consola.
5. **Validación:**
Se valida que el divisor sea distinto de cero antes de ejecutar la operación, mostrando un mensaje de error en la propia interfaz en caso contrario. Esta práctica corresponde a un principio básico de programación defensiva.
Este ejercicio fortalece los fundamentos de lógica, manejo de eventos, comunicación entre componentes (Modelo-Vista-Controlador) y diseño de interfaces gráficas en Java.

## 5. 👤 Autor
 
**Juan Diego Galindo**
Estudiante de Ingeniería de Sistemas - Quinto Semestre
 
- GitHub: [Juan Diego Galindo ](https://github.com/juandiegogalindo)
- LinkedIn: [Juan Diego Galindo Montenegro](https://linkedin.com/in/jdgalindo6)
