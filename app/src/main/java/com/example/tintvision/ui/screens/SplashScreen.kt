package com.example.tintvision.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tintvision.R
import com.example.tintvision.ui.theme.Background
import com.example.tintvision.ui.theme.Cyan
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3500L)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Image(
            painter = painterResource(R.drawable.splash_full),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // voile sombre خفيف لعدم حجب الشعار والصورة
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.15f))
        )

        // Roue أسفل الصفحة بحجم أصغر ومناسب جداً
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WheelLoader()
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Loading...",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic
            )
        }
    }
}

/** عجلة صغيرة جداً وتفاعلية تدور في أسفل الشاشة */
@Composable
private fun WheelLoader() {
    val transition = rememberInfiniteTransition(label = "wheel")

    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(700, easing = LinearEasing), RepeatMode.Restart),
        label = "rotation"
    )
    val dust by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1300, easing = LinearEasing), RepeatMode.Restart),
        label = "dust"
    )

    Canvas(modifier = Modifier.fillMaxWidth().height(64.dp)) {
        val r = 24.dp.toPx()
        val center = Offset(size.width / 2f, size.height / 2f)

        // --- Poussière derrière la roue ---
        val particles = 18
        for (i in 0 until particles) {
            val phase = (dust + i.toFloat() / particles) % 1f
            val startX = center.x - r * 0.8f
            val endX = center.x - 70.dp.toPx()
            val x = startX - phase * (startX - endX)
            val wave = sin(i * 1.9f + phase * 5f)
            val y = center.y + r * 0.4f + wave * r * 0.4f - phase * r * 0.3f
            val radius = (1.dp.toPx() + phase * 6.dp.toPx()) * (0.7f + (i % 3) * 0.25f)
            val alpha = (1f - phase) * 0.5f
            drawCircle(Color(0xFF7FE9FF).copy(alpha = alpha * 0.4f), radius * 1.8f, Offset(x, y))
            drawCircle(Color(0xFFBFF4FF).copy(alpha = alpha), radius, Offset(x, y))
        }

        // --- Lueur derrière la roue ---
        drawCircle(Cyan.copy(alpha = 0.18f), r * 1.3f, center)

        // --- Roue ---
        rotate(degrees = rotation, pivot = center) {
            // pneu
            drawCircle(Color(0xFF07131C), r, center)
            drawCircle(Cyan, r, center, style = Stroke(width = 2.dp.toPx()))

            // crampons du pneu
            val ticks = 18
            for (i in 0 until ticks) {
                val a = (2 * PI * i / ticks).toFloat()
                drawLine(
                    color = Cyan.copy(alpha = 0.7f),
                    start = Offset(center.x + cos(a) * r * 0.84f, center.y + sin(a) * r * 0.84f),
                    end = Offset(center.x + cos(a) * r * 0.97f, center.y + sin(a) * r * 0.97f),
                    strokeWidth = 1.2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }

            // jante
            drawCircle(Cyan, r * 0.66f, center, style = Stroke(width = 1.5.dp.toPx()))

            // rayons
            val spokes = 5
            for (i in 0 until spokes) {
                val a = (2 * PI * i / spokes).toFloat()
                val end = Offset(center.x + cos(a) * r * 0.66f, center.y + sin(a) * r * 0.66f)
                drawLine(Cyan.copy(alpha = 0.3f), center, end, strokeWidth = 4.5.dp.toPx(), cap = StrokeCap.Round)
                drawLine(Cyan, center, end, strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
            }

            // moyeu
            drawCircle(Cyan, r * 0.16f, center)
            drawCircle(Color(0xFF07131C), r * 0.07f, center)
        }
    }
}