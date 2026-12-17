# Uso

**Definición:** La relación de uso ocurre cuando una clase utiliza temporalmente a otra dentro de un método (como parámetro o variable local) sin guardarla como atributo permanente.

**Ideas clave:**
- Es una dependencia temporal: una clase utiliza a otra sin mantener una relación estructural.
- La clase usada no es atributo de la que la usa y no comparte su ciclo de vida.
- En UML se representa con una flecha discontinua y puede llevar el estereotipo `<<use>>`.
- En Java se ve cuando la otra clase aparece como parámetro, variable local, tipo de retorno o llamada a método.
