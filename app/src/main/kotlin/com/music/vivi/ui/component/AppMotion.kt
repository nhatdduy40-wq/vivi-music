/**
 * vivimusic Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.music.vivi.ui.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val SnappySpring: SpringSpec<Float> = spring(
    dampingRatio = 0.78f,
    stiffness = Spring.StiffnessMedium,
)

val FluidSpring: SpringSpec<Float> = spring(
    dampingRatio = 0.82f,
    stiffness = Spring.StiffnessMediumLow,
)

val FullPlayerSpring: SpringSpec<Dp> = spring(
    dampingRatio = 0.82f,
    stiffness = Spring.StiffnessMediumLow,
)

val FullPlayerSoftSpring: SpringSpec<Dp> = spring(
    dampingRatio = 0.86f,
    stiffness = Spring.StiffnessLow,
)

@Composable
fun Modifier.pressBounce(
    interactionSource: InteractionSource,
): Modifier {
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.965f else 1f,
        animationSpec = SnappySpring,
        label = "pressBounce",
    )

    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}
