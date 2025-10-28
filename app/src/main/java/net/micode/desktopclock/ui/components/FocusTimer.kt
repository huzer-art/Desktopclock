package net.micode.desktopclock.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 专注计时器组件（带圆形进度条）
 */
@Composable
fun FocusTimer(
    formattedTime: String,
    progress: Float,
    textColor: Color,
    modifier: Modifier = Modifier,
    size: Dp = 300.dp,
    strokeWidth: Dp = 12.dp
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        label = "progress"
    )
    
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        // 圆形进度条
        Canvas(modifier = Modifier.size(size)) {
            // 背景圆环
            drawCircle(
                color = textColor.copy(alpha = 0.2f),
                radius = size.toPx() / 2,
                style = Stroke(width = strokeWidth.toPx())
            )
            
            // 进度圆环
            val sweepAngle = 360 * animatedProgress
            drawArc(
                color = textColor,
                startAngle = -90f,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }
        
        // 中央时间显示
        Text(
            text = formattedTime,
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            letterSpacing = 4.sp
        )
    }
}

