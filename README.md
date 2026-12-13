🧠 Evaluacion 3 - Semana 8 – Desarrollo Orientado a Objetos I

👤 Autor del proyecto

Nombre completo: Kevin Chacón

Carrera: Analista Programador Computacional

Asignatura: Desarrollo Orientado a Objetos I

Institución: Duoc UC

📘 Descripción general del sistema

Llanquihue Tour App es un sistema desarrollado en Java para gestionar entidades relacionadas con una agencia de turismo.

Esta versión incorpora los contenidos de la Semana 8 de Desarrollo Orientado a Objetos I, aplicando interfaces, herencia, polimorfismo y estructuras dinámicas.

El sistema permite registrar y administrar distintos tipos de entidades de la agencia, tales como guías turísticos, vehículos y colaboradores externos. Para ello, utiliza una interfaz común que permite gestionar los distintos objetos mediante una misma colección, identificando sus tipos durante la ejecución.

Además, incorpora una interfaz gráfica basada en JOptionPane que facilita el ingreso, validación y visualización de los registros.

## 📦 Estructura general del proyecto

El proyecto está organizado mediante los siguientes paquetes y archivos:

```text
LlanquihueTourApp/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── cl/
│   │           └── llanquihuetour/
│   │               ├── model/
│   │               │   ├── Registrable.java
│   │               │   ├── RecursoAgencia.java
│   │               │   ├── GuiaTuristico.java
│   │               │   ├── Vehiculo.java
│   │               │   └── ColaboradorExterno.java
│   │               │
│   │               ├── data/
│   │               │   └── GestorEntidades.java
│   │               │
│   │               └── ui/
│   │                   └── Main.java
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

📦 Descripción de paquetes y clases

Paquete model:

Registrable: interfaz que establece el método común mostrarResumen() para las entidades registrables.

RecursoAgencia: clase abstracta que contiene atributos y validaciones comunes para las entidades.

GuiaTuristico: representa a los guías turísticos y registra su especialidad.

Vehiculo: representa los vehículos de la agencia, incluyendo patente y capacidad de pasajeros.

ColaboradorExterno: representa a los colaboradores externos, incluyendo el servicio prestado y la empresa asociada.

Paquete data:

GestorEntidades: administra los registros mediante una colección ArrayList<Registrable>. Permite incorporar diferentes tipos de objetos, recorrerlos e identificarlos mediante instanceof.

Paquete ui:

Main: contiene el método principal main() y permite interactuar con el sistema mediante ventanas de diálogo desarrolladas con JOptionPane.

⚙️ Funcionalidades principales

Registro de guías turísticos.

Registro de vehículos.

Registro de colaboradores externos.

Validación de los datos ingresados.

Almacenamiento de distintas entidades en una colección dinámica.

Aplicación de interfaces y polimorfismo.

Identificación de tipos de objetos mediante instanceof.

Visualización de los registros mediante ventanas de diálogo.

🚀 Instrucciones para clonar y ejecutar el proyecto

1. Clonar el repositorio

git clone [https://github.com/kevinchacon-dev/LlanquihuetourAppS7.git](https://github.com/kevinchacon-dev/Llanquihue-Tour-Evaluacion-DOO-sem-8-.git)

2. Abrir el proyecto

Abrir IntelliJ IDEA.

Seleccionar la opción Open.

Buscar y seleccionar la carpeta del proyecto clonado.

Esperar a que Maven sincronice la configuración del proyecto.

3. Ejecutar el programa

Navegar hasta el paquete cl.llanquihuetour.ui.

Abrir el archivo Main.java.

Ejecutar el método main() mediante la opción Run 'Main.main()'.

Al iniciar el programa, se desplegará un menú gráfico que permitirá registrar las distintas entidades, consultar los registros almacenados y salir de la aplicación.

🔗 Repositorio GitHub

[https://github.com/kevinchacon-dev/LlanquihuetourAppS7](https://github.com/kevinchacon-dev/Llanquihue-Tour-Evaluacion-DOO-sem-8-.git)

📅 Fecha de entrega

14/12/2026

© Duoc UC | Escuela de Informática y Telecomunicaciones