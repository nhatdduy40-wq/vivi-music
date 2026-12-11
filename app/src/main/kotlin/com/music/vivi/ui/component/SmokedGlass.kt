/**
 * vivimusic Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.music.vivi.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur

@Composable
fun Modifier.thinSmokedGlass(
    hazeState: HazeState?,
    tint: Color,
    outline: Color,
    shape: Shape = RoundedCornerShape(28.dp),
): Modifier {
    val blurStyle = remember(tint) {
        HazeBlurStyle {
            blurRadius(20.dp)
            backgroundColor(tint.copy(alpha = 0.68f))
            colorEffects(listOf(HazeColorEffect.tint(tint.copy(alpha = 0.2f))))
        }
    }

    return clip(shape)
        .then(
            if (hazeState != null) {
                Modifier.hazeBlur(input = HazeInput.Sources(hazeState), style = blurStyle)
            } else {
                Modifier.background(tint.copy(alpha = 0.9f), shape)
            }
        )
        .background(tint.copy(alpha = 0.2f), shape)
        .border(0.75.dp, outline.copy(alpha = 0.5f), shape)
}
