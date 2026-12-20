# AvatarCamarero

Librería Kotlin Multiplatform (Compose Multiplatform) con el componente
**`AvatarCamarero`**: un avatar circular con la foto del camarero (o sus
iniciales si no tiene foto), su nombre y su turno debajo, pensado para elegir
quién atiende con un solo toque.

- 100 % multiplataforma: todo el código está en `commonMain`.
- **Independiente de la marca**: colores, tipografía y formas salen de
  `MaterialTheme` (colorScheme / typography) de la app que lo use.
- **Stateless**: no guarda estado ni depende de ViewModels o repositorios;
  recibe datos y avisa con una lambda.
- **Accesible**: descripción unificada para lectores de pantalla, rol
  interactivo con estado seleccionado y área táctil mínima de 48 dp.
- API explícita (`explicitApi()`): solo se publica lo necesario.

## Coordenadas

```
es.fwirtz:avatarcamarero:1.0.0
```

> Nota: el nombre del artefacto va en minúsculas porque el registro Maven de
> GitHub Packages no acepta mayúsculas en el nombre del artefacto (devuelve
> 422). El módulo/carpeta sigue llamándose `AvatarCamarero`.

## Parámetros

| Parámetro         | Tipo        | Obligatorio | Por defecto                          | Descripción                                                                 |
|-------------------|-------------|-------------|--------------------------------------|-----------------------------------------------------------------------------|
| `nombre`          | `String`    | Sí          | —                                    | Nombre del camarero; de él salen las iniciales si no hay foto.              |
| `turno`           | `String`    | Sí          | —                                    | Turno asignado, mostrado bajo el nombre (p. ej. `"Mañana"`).                |
| `seleccionado`    | `Boolean`   | Sí          | —                                    | `true` para resaltar este camarero como el que atiende.                     |
| `onClick`         | `() -> Unit`| Sí          | —                                    | Lambda llamada al pulsar el componente.                                    |
| `modifier`        | `Modifier`  | No          | `Modifier`                           | Base de la cadena de modificadores del contenedor raíz.                     |
| `foto`            | `Painter?`  | No          | `null`                               | Foto del camarero; si es `null` se muestran las iniciales de `nombre`.      |
| `seleccionColor`  | `Color`     | No          | `MaterialTheme.colorScheme.primary`  | Color del borde y del indicador de selección (override opcional del tema).  |

## Aspecto

Captura del componente funcionando en la app de escritorio (NodoVisualTPV),
con las variantes con foto, con iniciales y el estado `seleccionado`
(borde y punto indicador en el color primario del tema):

![Demo del componente con los cuatro estados](docs/captura-componente.png)

Vista del `@Preview` del IDE (variante con foto de placeholder, seleccionado y
no seleccionado):

![Preview en IntelliJ](docs/preview-con-foto.png)

Las fotos de ejemplo usadas en la demo están en `docs/`
(`camarero-marta.jpeg`, `camarero-lucas.jpeg`).

## Uso en la app (NodoVisualTPV)

1. La dependencia ya está añadida en `shared/build.gradle.kts`:

   ```kotlin
   sourceSets.commonMain.dependencies {
       implementation(project(":AvatarCamarero"))
   }
   ```

2. En la pantalla:

   ```kotlin
   import es.fwirtz.componente.AvatarCamarero

   AvatarCamarero(
       nombre = "Ana Gómez",
       turno = "Mañana",
       seleccionado = camareroSeleccionado == ana.id,
       onClick = { camareroSeleccionado = ana.id },
   )
   ```

## Importarlo desde otro proyecto KMP

```kotlin
// settings.gradle.kts del otro proyecto (dependencyResolutionManagement)

// A) El componente ya está publicado en GitHub Packages:
maven {
    url = uri("https://maven.pkg.github.com/nombox/AvatarCamarero-NodoVisual")
    credentials {
        username = providers.gradleProperty("gpr.user").orNull
        password = providers.gradleProperty("gpr.key").orNull
    }
}

// B) Alternativa sin GitHub: si publicaste la librería en tu PC
//    (.\gradlew :AvatarCamarero:publishToMavenLocal):
mavenLocal()
```

// build.gradle.kts del otro proyecto (commonMain.dependencies)
implementation("es.fwirtz:avatarcamarero:1.0.0")
```

Con `includeBuild("../NodoVisualTPV")` en el `settings.gradle.kts` del otro
proyecto también se puede consumir sin publicar (los cambios se ven al momento).

## Compilación y publicación

```bash
# Compilar (JVM + Android)
.\gradlew :AvatarCamarero:build

# Publicar en el repositorio local (~/.m2/repository)
.\gradlew :AvatarCamarero:publishToMavenLocal

# Publicar en GitHub Packages (requiere gpr.user y gpr.key en ~/.gradle/gradle.properties)
.\gradlew :AvatarCamarero:publishAllPublicationsToGitHubPackagesRepository
```
