package com.gikoo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.R
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SplashAccentDot
import com.gikoo.app.ui.theme.SplashBlack
import com.gikoo.app.ui.theme.SplashMutedText
import com.gikoo.app.ui.theme.WarmAlabaster
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val wordmark = stringResource(R.string.splash_wordmark)
    val letters = remember(wordmark) { wordmark.toList() }
    val letterProgress = remember(wordmark) { List(letters.size) { Animatable(0f) } }
    val dotProgress = remember(wordmark) { Animatable(0f) }
    var showFooter by remember(wordmark) { mutableStateOf(false) }

    val slideDistancePx = with(LocalDensity.current) { 28.dp.toPx() }

    LaunchedEffect(wordmark) {
        delay(200)
        val staggerMs = 165L
        val letterDurationMs = 360
        letters.indices.forEach { index ->
            launch {
                letterProgress[index].animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = letterDurationMs,
                        easing = FastOutSlowInEasing,
                    ),
                )
            }
            if (index < letters.lastIndex) {
                delay(staggerMs)
            }
        }
        // Wait for the final letter to finish settling before revealing the accent dot.
        delay(letterDurationMs.toLong() + 60L)
        dotProgress.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium,
            ),
        )
        // Let the completed logo rest visibly before displaying the button.
        delay(680)
        showFooter = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SplashBlack)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 28.dp),
    ) {
        // Centered animated "gikoo." wordmark + quiet tagline
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .semantics(mergeDescendants = true) {
                        contentDescription = wordmark
                    }
                    .testTag("splash_wordmark"),
            ) {
                letters.forEachIndexed { index, char ->
                    val progress = letterProgress[index].value
                    Text(
                        text = char.toString(),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 62.sp,
                            lineHeight = 66.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-2.2).sp,
                            color = WarmAlabaster,
                        ),
                        modifier = Modifier
                            .clearAndSetSemantics {}
                            .graphicsLayer {
                                alpha = progress
                                translationY = (1f - progress) * slideDistancePx
                                val scale = 0.86f + (0.14f * progress)
                                scaleX = scale
                                scaleY = scale
                            },
                    )
                }

                val dotScale = dotProgress.value
                Box(
                    modifier = Modifier
                        .padding(start = 3.dp, bottom = 14.dp)
                        .size(11.dp)
                        .graphicsLayer {
                            alpha = dotScale.coerceIn(0f, 1f)
                            scaleX = dotScale
                            scaleY = dotScale
                        }
                        .clip(CircleShape)
                        .background(SplashAccentDot),
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Fixed-height slot keeps the logo resting rock-steady when the tagline fades in.
            Box(
                modifier = Modifier.height(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                androidx.compose.animation.AnimatedVisibility(
                    visible = showFooter,
                    enter = fadeIn(animationSpec = tween(durationMillis = 480)),
                ) {
                    Text(
                        text = stringResource(R.string.splash_tagline),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = SplashMutedText,
                            letterSpacing = 0.2.sp,
                        ),
                    )
                }
            }
        }

        // Bottom CTA revealed after the resting pause
        AnimatedVisibility(
            visible = showFooter,
            enter = fadeIn(animationSpec = tween(durationMillis = 460)) +
                slideInVertically(
                    animationSpec = tween(durationMillis = 460, easing = FastOutSlowInEasing),
                    initialOffsetY = { it / 2 },
                ),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .widthIn(max = 420.dp),
        ) {
            Button(
                onClick = onGetStarted,
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PureWhite,
                    contentColor = SplashBlack,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("splash_get_started_button"),
            ) {
                Text(
                    text = stringResource(R.string.splash_get_started),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-0.2).sp,
                        color = SplashBlack,
                    ),
                )
                Spacer(modifier = Modifier.width(10.dp))
                BoldForwardArrow(modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun BoldForwardArrow(modifier: Modifier = Modifier) {
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    Canvas(
        modifier = modifier.graphicsLayer {
            scaleX = if (isRtl) -1f else 1f
        },
    ) {
        val stroke = 2.8.dp.toPx()
        val midY = size.height / 2f
        val startX = size.width * 0.14f
        val tipX = size.width * 0.86f
        val headX = size.width * 0.54f
        val headOffsetY = size.height * 0.30f

        drawLine(
            color = SplashBlack,
            start = Offset(startX, midY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = SplashBlack,
            start = Offset(headX, midY - headOffsetY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = SplashBlack,
            start = Offset(headX, midY + headOffsetY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}
