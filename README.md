# U3-ejercicio32
# 📱 Sistema de Gestión de Cuentas en Redes Sociales

Ejercicio de **Programación Orientada a Objetos en Java** que modela las cuentas de una red social aplicando **herencia**, **sobrescritura de métodos** y **polimorfismo**. La clase base `CuentaSocial` reúne lo que comparten todos los perfiles (usuario, correo, seguidores, publicaciones), mientras que `CuentaCreador` y `CuentaCorporativa` añaden sus propios atributos y calculan su alcance con reglas diferentes.

## 🎯 Objetivo

Estructurar una cuenta de usuario base y sus variantes especializadas, reutilizando el comportamiento común y adaptando las métricas y restricciones propias de cada tipo de perfil.

## ✨ Características

- Clase base `CuentaSocial` con atributos privados: `username`, `email`, `seguidores` y publicaciones.
- Métodos comunes: `publicarContenido()` y `seguir()`, con validaciones (sin duplicados ni auto-seguimiento).
- `CuentaCreador`: visualizaciones e ingresos por publicidad calculados a partir de ellas.
- `CuentaCorporativa`: límite de administradores y enlace al sitio web oficial.
- Sobrescritura de `calcularAlcance()` con una regla distinta en cada tipo de cuenta.
- Regla de publicación propia de la cuenta corporativa (requiere al menos un administrador) mediante `validarPublicacion()`.
- `obtenerMetricas()` sobrescrito en cada hija reutilizando la versión de la base con `super`.
- Validación de todos los datos en los constructores.

## 📚 Conceptos aplicados

Herencia · Sobrescritura de métodos · Polimorfismo · Uso de `super` · Encapsulamiento · Colecciones (`Set`, `List`) · Validación de datos


![U3 ejercicio32](U3%20ejercicio32.png)
