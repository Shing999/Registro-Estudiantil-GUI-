# 📋 Formulario de Estudiantes

## 📖 Descripción

Este proyecto consiste en una aplicación de escritorio desarrollada en **Java** utilizando **Java Swing**, cuyo objetivo es capturar y presentar la información de un estudiante mediante una interfaz gráfica amigable.

La aplicación permite ingresar los datos personales de un estudiante y almacenarlos temporalmente utilizando una clase llamada `ProcesarDatos`. Posteriormente, los datos pueden visualizarse mediante un cuadro de diálogo.

---

## ✨ Características

- Registro de información de estudiantes.
- Interfaz gráfica desarrollada con Java Swing.
- Almacenamiento temporal de datos.
- Presentación de la información mediante `JOptionPane`.
- Diseño realizado con NetBeans GUI Builder.

---

## 📝 Datos capturados

El formulario permite ingresar la siguiente información:

- Nombre
- Apellido
- Matrícula
- Cuatrimestre

---

## 🖥️ Tecnologías utilizadas

- Java
- Java Swing
- NetBeans IDE

---

## 📂 Estructura del proyecto

```
FormularioGrafico
│
├── Formulario_GUI.java       // Interfaz gráfica
├── ProcesarDatos.java        // Lógica para almacenar y presentar los datos
└── Imagenes/
    └── Adobe Express - file (2).png
```

---

## 🚀 Funcionamiento

### Botón **Guardar**

Al presionar este botón:

- Captura los datos ingresados en los campos del formulario.
- Envía la información a la clase `ProcesarDatos`.
- Muestra un mensaje indicando que los datos fueron guardados correctamente.

### Botón **Presentar**

Al presionar este botón:

- Recupera la información almacenada.
- Presenta los datos del estudiante mediante una ventana emergente (`JOptionPane`).

---

## 📸 Interfaz

La interfaz está compuesta por:

- Campo para Nombre
- Campo para Apellido
- Campo para Matrícula
- Campo para Cuatrimestre
- Botón **Guardar**
- Botón **Presentar**

Además, incluye un encabezado con el título **"Formulario de Estudiantes"** y una imagen decorativa.

---

## ▶️ Cómo ejecutar el proyecto

1. Abrir el proyecto en NetBeans.
2. Compilar el proyecto.
3. Ejecutar la clase:

```
Formulario_GUI.java
```

También puede ejecutarse desde el método `main()`.

---

## 📌 Requisitos

- Java JDK 8 o superior
- NetBeans IDE (recomendado)

---

## 📚 Autor

**Shing Cruz**

Proyecto desarrollado como práctica de Programación Orientada a Objetos utilizando Java Swing.
