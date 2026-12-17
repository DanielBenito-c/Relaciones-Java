# Composición

**Definición:** La relación de composición ocurre cuando una clase mantiene una referencia hacia otra guardándola como atributo de instancia, una clase es parte de la otra y tienen el mismo ciclo de vida.

**Ideas clave:**
- Es una relación "tiene-un" fuerte: las partes pertenecen a un único todo y no existen sin él.
- El todo crea sus partes y controla su ciclo de vida; se crean y destruyen juntas.
- En UML se representa con un rombo relleno en el lado del todo.
- En Java se ve cuando el todo crea internamente sus partes y no las recibe desde fuera.
