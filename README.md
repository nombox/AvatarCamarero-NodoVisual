# AvatarCamarero-NodoVisual

Repositorio de la librería **AvatarCamarero**, un componente reutilizable
Kotlin Multiplatform / Compose Multiplatform para elegir quién atiende:
un avatar circular con la foto del camarero (o sus iniciales), su nombre y
su turno.

Este repositorio contiene **solo el módulo del componente**, para poder
publicarlo en GitHub Packages y consumirlo desde cualquier proyecto KMP.

## Coordenadas

```
es.fwirtz:AvatarCamarero:1.0.0
```

## Cómo usarlo en otro proyecto

1. Añade el repositorio de paquetes en el `settings.gradle.kts` del otro
   proyecto (dentro de `dependencyResolutionManagement { repositories { … } }`):

   ```kotlin
   maven {
       url = uri("https://maven.pkg.github.com/nombox/AvatarCamarero-NodoVisual")
       credentials {
           username = providers.gradleProperty("gpr.user").orNull
           password = providers.gradleProperty("gpr.key").orNull
       }
   }
   ```

2. Crea tu propio token de GitHub con permiso `read:packages`
   (GitHub › Settings › Developer settings › Tokens (classic)) y guárdalo
   fuera del proyecto, en `~/.gradle/gradle.properties`:

   ```properties
   gpr.user=TU_USUARIO_DE_GITHUB
   gpr.key=ghp_xxxxxxxxxxxxxxxxxxxx
   ```

3. Añade la dependencia en `commonMain.dependencies`:

   ```kotlin
   implementation("es.fwirtz:AvatarCamarero:1.0.0")
   ```

4. Úsalo en la pantalla:

   ```kotlin
   import es.fwirtz.componente.AvatarCamarero

   AvatarCamarero(
       nombre = "Ana Gómez",
       turno = "Mañana",
       seleccionado = true,
       onClick = { /* elegir este camarero */ },
   )
   ```

Parámetros, capturas y detalles completos:
[`AvatarCamarero/README.md`](AvatarCamarero/README.md).

## Publicar una versión nueva

Con un token `write:packages` en `~/.gradle/gradle.properties`:

```bash
.\gradlew :AvatarCamarero:publishAllPublicationsToGitHubPackagesRepository
```

Cada publicación necesita una versión nueva (`1.0.1`, `1.1.0`, `2.0.0`…),
anotada en [`AvatarCamarero/CHANGELOG.md`](AvatarCamarero/CHANGELOG.md).
