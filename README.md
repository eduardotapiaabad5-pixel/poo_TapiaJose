Proyecto POO – Unidad 2: Relación entre Clases

Autor: Jose Eduardo Tapia Abad
Carrera: Ingeniería en Software
Asignatura: Programación Orientada a Objetos
Ciclo: Segundo
Fecha: 28 de octubre de 2025

Descripción del Proyecto

Este proyecto aplica los conceptos avanzados de Programación Orientada a Objetos (POO), como la herencia, asociación, agregación y composición.
Se amplió el proyecto base de la Unidad 2 añadiendo nuevas clases y subclases, además de implementar relaciones entre objetos para simular un sistema audiovisual completo.

Clases Implementadas

Actor → Relacionada con Película (Asociación)

Temporada → Relacionada con SerieDeTV (Composición)

Investigador → Relacionada con Documental (Agregación)

Cortometraje y VideoYouTube → Subclases que heredan de ContenidoAudiovisual

Estructura del Proyecto

El proyecto contiene las siguientes clases principales:

ContenidoAudiovisual

Película

SerieDeTV

Documental

Actor, Temporada, Investigador

Cortometraje, VideoYouTube

PruebaAudioVisual (clase principal para pruebas)

Ejecución del Programa

Clona el repositorio:

git clone https://github.com/eduardotapiaabad5-pixel/poo_TapiaJose.git


Abre el proyecto en Eclipse IDE.

Ejecuta la clase PruebaAudioVisual.java.

Observa en la consola la creación y prueba de objetos de todas las clases.

Diagrama UML

El diagrama de clases fue diseñado en draw.io, mostrando las relaciones de herencia, asociación, agregación y composición entre las clases.

Resultado

El sistema se ejecuta correctamente, mostrando relaciones funcionales entre los objetos y aplicando los principios de POO.
