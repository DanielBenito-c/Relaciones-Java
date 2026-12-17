# Relaciones en Java con UML

Apuntes prácticos sobre las relaciones entre clases en Java. Cada relación incluye una definición breve, sus ideas clave, un ejemplo mínimo en Java y su diagrama UML en PlantUML.

![Comparativa visual de relaciones en Java con UML](docs/relaciones-java.jpg)

## Comparativa rápida

| Relación | Idea clave | En Java | En UML | Ejemplo |
| --- | --- | --- | --- | --- |
| **Asociación** | Vínculo estructural entre objetos independientes. | Atributo con objetos creados fuera. | Línea o flecha dirigida con multiplicidades (`-->`). | `Estudiante` – `Curso` |
| **Agregación** | Relación "tiene-un" débil: las partes pueden existir sin el todo y compartirse. | Atributo (normalmente una lista) recibido desde fuera. | Rombo hueco en el lado del todo (`o-->`). | `Coche` – `Rueda` |
| **Composición** | Relación "tiene-un" fuerte: las partes comparten ciclo de vida con el todo y no existen sin él. | El todo crea internamente sus partes. | Rombo relleno en el lado del todo (`*-->`). | `Edificio` – `Habitacion` |
| **Uso** | Dependencia temporal: una clase utiliza a otra sin guardarla como atributo. | Parámetro, variable local, retorno o llamada a método. | Flecha discontinua (`..>`), opcionalmente `<<use>>`. | `Impresora` – `Documento` |

> [!NOTE]
> En Java, asociación, agregación y composición se parecen en la sintaxis: todas guardan una referencia en un atributo. La diferencia está en la semántica y en quién crea y controla el ciclo de vida de los objetos.

## Relaciones

### Asociación

`Estudiante` mantiene una lista de `Curso` creados fuera; ambos existen de forma independiente.

![Diagrama de asociación](docs/asociacion/diagrama-asociacion.png)

[Apuntes](src/main/java/relaciones/asociacion/README.md) · [Código](src/main/java/relaciones/asociacion/Curso.java) · [PlantUML](docs/asociacion/diagrama-asociacion.puml)

### Agregación

`Coche` recibe sus `Rueda` desde fuera: las ruedas pueden existir sin el coche.

![Diagrama de agregación](docs/agregacion/diagrama-agregación.png)

[Apuntes](src/main/java/relaciones/agregacion/README.md) · [Código](src/main/java/relaciones/agregacion/Rueda.java) · [PlantUML](docs/agregacion/diagrama-agregación.puml)

### Composición

`Edificio` crea internamente sus `Habitacion`; las habitaciones comparten su ciclo de vida y no existen sin él.

![Diagrama de composición](docs/composicion/diagrama-composicion.png)

[Apuntes](src/main/java/relaciones/composicion/README.md) · [Código](src/main/java/relaciones/composicion/Habitacion.java) · [PlantUML](docs/composicion/diagrama-composicion.puml)

### Uso

`Impresora` recibe un `Documento` por parámetro para imprimirlo, sin guardarlo como atributo.

![Diagrama de uso](docs/uso/diagrama-uso.png)

[Apuntes](src/main/java/relaciones/uso/README.md) · [Código](src/main/java/relaciones/uso/Documento.java) · [PlantUML](docs/uso/diagrama-uso.puml)

## Estructura del proyecto

```text
src/main/java/relaciones/
├── asociacion/    Curso.java · README.md
├── agregacion/    Rueda.java · README.md
├── composicion/   Habitacion.java · README.md
└── uso/           Documento.java · README.md

docs/
├── asociacion/    diagrama-asociacion.puml · .png
├── agregacion/    diagrama-agregación.puml · .png
├── composicion/   diagrama-composicion.puml · .png
└── uso/           diagrama-uso.puml · .png
```

Cada archivo Java agrupa las dos clases del ejemplo correspondiente.

## Compilación

Requiere JDK 25 y Maven, según `pom.xml`. El proyecto no tiene dependencias externas ni tests.

```bash
mvn compile
```
