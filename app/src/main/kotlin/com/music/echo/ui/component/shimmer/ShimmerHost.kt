

package echo.music.iad1tya.ui.component.shimmer

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.valentinilk.shimmer.defaultShimmerTheme
import com.valentinilk.shimmer.shimmer

@Composable
fun ShimmerHost(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = verticalArrangement,
        modifier =
        modifier
            .shimmer(),
        content = content,
    )
}

@Composable
fun getShimmerTheme(): com.valentinilk.shimmer.ShimmerTheme {
    val surfaceVariant = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
    // Cache the theme: it is re-read on every MainActivity recomposition, and
    // allocating a fresh instance each time would invalidate every ShimmerHost
    // consumer. Keyed on the color it derives from so theme changes still propagate.
    return remember(surfaceVariant) {
        defaultShimmerTheme.copy(
            animationSpec =
            infiniteRepeatable(
                animation =
                tween(
                    durationMillis = 800,
                    easing = LinearEasing,
                    delayMillis = 250,
                ),
                repeatMode = RepeatMode.Restart,
            ),
            shaderColors =
            listOf(
                surfaceVariant.copy(alpha = 0.25f),
                surfaceVariant.copy(alpha = 0.50f),
                surfaceVariant.copy(alpha = 0.25f),
            ),
        )
    }
}
