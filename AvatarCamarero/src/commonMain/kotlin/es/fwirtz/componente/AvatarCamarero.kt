package es.fwirtz.componente

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

/**
 * Avatar de camarero para elegir quién atiende: un círculo con la foto del
 * camarero (o sus iniciales si no tiene foto), su nombre y su turno debajo.
 *
 * Es un componente de librería: toma colores y tipografía del tema Material 3
 * de la app que lo use, no guarda estado propio (recibe datos y comunica el
 * clic con una lambda) y funciona en cualquier plataforma Kotlin Multiplatform.
 *
 * @param nombre nombre del camarero; de él se calculan las iniciales cuando
 *   [foto] es `null`.
 * @param turno turno asignado, mostrado bajo el nombre (p. ej. "Mañana").
 * @param seleccionado `true` para resaltar este camarero como el que atiende:
 *   borde y punto indicador en [seleccionColor] y texto en ese mismo color.
 * @param onClick se llama al pulsar el componente para elegir a este camarero.
 * @param modifier base de la cadena de modificadores del contenedor raíz.
 * @param foto foto del camarero como [Painter]; si es `null` se muestran las
 *   iniciales de [nombre] sobre un fondo del tema.
 * @param seleccionColor color del borde y del indicador de selección; por
 *   defecto, el color primario del tema de la app.
 */
@Composable
public fun AvatarCamarero(
    nombre: String,
    turno: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    foto: Painter? = null,
    seleccionColor: Color = MaterialTheme.colorScheme.primary,
) {
    Column(
        modifier = modifier
            .widthIn(min = 72.dp)
            .heightIn(min = 48.dp)
            .padding(4.dp)
            .clickable(onClick = onClick, onClickLabel = "Elegir camarero")
            .semantics {
                role = Role.Button
                selected = seleccionado
                contentDescription = descripcionAccesible(nombre, turno)
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Avatar(
            nombre = nombre,
            foto = foto,
            seleccionado = seleccionado,
            seleccionColor = seleccionColor,
        )
        Text(
            text = nombre,
            style = MaterialTheme.typography.titleSmall,
            color = if (seleccionado) seleccionColor else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = turno,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Círculo con la foto del camarero o, si no hay foto, sus iniciales sobre un
 * fondo `primaryContainer` del tema. Cuando está seleccionado dibuja un borde
 * en [seleccionColor] y un punto indicador en la esquina inferior derecha.
 */
@Composable
private fun Avatar(
    nombre: String,
    foto: Painter?,
    seleccionado: Boolean,
    seleccionColor: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.size(TamanoAvatar),
        contentAlignment = Alignment.Center,
    ) {
        // Capa con la imagen (recortada en círculo) o el fondo con las iniciales
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .background(contenedorAvatar(foto)),
            contentAlignment = Alignment.Center,
        ) {
            if (foto != null) {
                Image(
                    painter = foto,
                    contentDescription = "Foto de $nombre",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize(),
                )
            } else {
                Text(
                    text = iniciales(nombre),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
        }
        // Borde de estado: fino y neutro, o grueso y primario al seleccionar
        Box(
            modifier = Modifier
                .matchParentSize()
                .border(
                    width = if (seleccionado) BordeSeleccionado else BordeNeutro,
                    color = if (seleccionado) {
                        seleccionColor
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    },
                    shape = CircleShape,
                ),
        )
        // Punto indicador sutil de selección
        if (seleccionado) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(2.dp)
                    .size(TamanoIndicador)
                    .clip(CircleShape)
                    .background(seleccionColor),
            )
        }
    }
}

/** Fondo del círculo: transparente con foto, `primaryContainer` con iniciales. */
@Composable
private fun contenedorAvatar(foto: Painter?): Color =
    if (foto != null) Color.Transparent else MaterialTheme.colorScheme.primaryContainer

/** Descripción unificada que anuncian los lectores de pantalla. */
private fun descripcionAccesible(nombre: String, turno: String): String =
    "Camarero $nombre, turno $turno"

/** Primeras letras (hasta dos) de las palabras del nombre, en mayúscula. */
private fun iniciales(nombre: String): String =
    nombre
        .trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .take(2)
        .map { it.first().uppercaseChar() }
        .joinToString("")

private val TamanoAvatar = 64.dp
private val TamanoIndicador = 14.dp
private val BordeNeutro = 1.dp
private val BordeSeleccionado = 3.dp

/** Previsualizaciones con las variantes principales del componente. */

@Preview
@Composable
private fun AvatarCamareroPreviewIniciales() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AvatarCamarero(nombre = "Ana Gómez", turno = "Mañana", seleccionado = false, onClick = {})
            AvatarCamarero(nombre = "Luis Pérez", turno = "Tarde", seleccionado = true, onClick = {})
        }
    }
}

@Preview
@Composable
private fun AvatarCamareroPreviewConFoto() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // ColorPainter sustituye a una foto real solo en la vista previa
            AvatarCamarero(
                nombre = "Marta Ruiz",
                turno = "Noche",
                seleccionado = false,
                onClick = {},
                foto = ColorPainter(Color(0xFF7FA6B8)),
            )
            AvatarCamarero(
                nombre = "Marta Ruiz",
                turno = "Noche",
                seleccionado = true,
                onClick = {},
                foto = ColorPainter(Color(0xFF7FA6B8)),
            )
        }
    }
}
