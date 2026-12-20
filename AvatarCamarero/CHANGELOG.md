# Changelog — AvatarCamarero

Todos los cambios notables de este componente se documentan en este archivo.

El formato de las versiones sigue el **versionado semántico**
[MAYOR.MENOR.PARCHE](https://semver.org/lang/es/):

- **MAYOR**: cambia algo que obliga a tocar el código de quien la usa
  (p. ej. renombrar `seleccionado` a `selected`) → `1.x.x` pasa a `2.0.0`.
- **MENOR**: se añade algo sin romper lo que había (p. ej. un parámetro
  opcional nuevo) → `1.0.x` pasa a `1.1.0`.
- **PARCHE**: se corrige un error sin cambiar nada más → `1.0.0` pasa a
  `1.0.1`.

Cada nueva publicación necesita una versión nueva: no se puede publicar dos
veces la misma versión.

## [1.0.0] — 2026-12-20

### Añadido

- Componente `AvatarCamarero`: avatar circular con foto o iniciales, nombre y
  turno para elegir quién atiende.
  - Parámetros: `nombre`, `turno`, `seleccionado`, `onClick`,
    `modifier`, `foto: Painter? = null`, `seleccionColor: Color`.
  - Estado `seleccionado` con borde y punto indicador en
    `MaterialTheme.colorScheme.primary` (override opcional con
    `seleccionColor`).
  - Fallback de imagen: si `foto == null` se muestran las iniciales del nombre
    sobre `primaryContainer`.
  - Accesibilidad: `semantics` con rol interactivo y estado seleccionado,
    descripción unificada (`"Camarero <nombre>, turno <turno>"`),
    `contentDescription` en la imagen y área táctil mínima de 48 dp.
  - `@Preview` con las variantes: iniciales (seleccionado y no seleccionado) y
    con foto (seleccionado y no seleccionado).
- Módulo librería KMP con publicaciones JVM (`-jvm`, `.jar`) y Android
  (`-android`, `.aar`) y repositorio `GitHubPackages` configurado con
  credenciales leídas de `gradle.properties` (`gpr.user` / `gpr.key`).
  Coordenadas de publicación en minúsculas
  (`es.fwirtz:avatarcamarero:1.0.0`) porque el registro Maven de GitHub
  Packages no acepta mayúsculas en el nombre del artefacto.

[1.0.0]: https://github.com/Ricardo-alpk/NodoVisualTPV
