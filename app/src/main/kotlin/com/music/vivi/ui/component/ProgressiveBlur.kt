/**
 * vivimusic Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.music.vivi.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur

@Composable
fun ProgressiveBlurScrim(
    hazeState: HazeState?,
    tint: Color,
    modifier: Modifier = Modifier,
    reverseGradient: Boolean = false,
) {
    val blurStyle = remember(tint) {
        HazeBlurStyle {
            blurRadius(24.dp)
            backgroundColor(tint.copy(alpha = 0.12f))
            colorEffects(listOf(HazeColorEffect.tint(tint.copy(alpha = 0.18f))))
        }
    }
    val gradient = if (reverseGradient) {
        Brush.verticalGradient(
            0f to tint.copy(alpha = 0.86f),
            0.38f to tint.copy(alpha = 0.24f),
            1f to Color.Transparent,
        )
    } else {
        Brush.verticalGradient(
            0f to Color.Transparent,
            0.38f to tint.copy(alpha = 0.24f),
            1f to tint.copy(alpha = 0.86f),
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(196.dp)
            .then(
                if (hazeState != null) {
                    Modifier.hazeBlur(input = HazeInput.Sources(hazeState), style = blurStyle)
                } else {
                    Modifier
                }
            )
            .background(gradient)
    )
}
