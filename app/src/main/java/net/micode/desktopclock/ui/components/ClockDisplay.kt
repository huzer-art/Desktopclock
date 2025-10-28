package net.micode.desktopclock.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.micode.desktopclock.data.model.ClockStyle

/**
 * 时钟显示组件
 */
@Composable
fun ClockDisplay(
    time: String,
    date: String,
    weekday: String,
    style: ClockStyle,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    when (style) {
        ClockStyle.CLASSIC -> ClassicClockDisplay(time, date, weekday, textColor, modifier)
        ClockStyle.ELEGANT -> ElegantClockDisplay(time, date, weekday, textColor, modifier)
        ClockStyle.COMPACT -> CompactClockDisplay(time, date, weekday, textColor, modifier)
    }
}

/**
 * 样式1：经典大屏
 */
@Composable
private fun ClassicClockDisplay(
    time: String,
    date: String,
    weekday: String,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 时间 - 超大字体
        Text(
            text = time,
            fontSize = 120.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            letterSpacing = 8.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // 日期
        Text(
            text = date,
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium,
            color = textColor.copy(alpha = 0.9f)
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // 星期
        Text(
            text = weekday,
            fontSize = 28.sp,
            fontWeight = FontWeight.Normal,
            color = textColor.copy(alpha = 0.8f)
        )
    }
}

/**
 * 样式2：优雅分栏
 */
@Composable
private fun ElegantClockDisplay(
    time: String,
    date: String,
    weekday: String,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // 左侧：时间（60%）
        Box(
            modifier = Modifier
                .weight(0.6f)
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = time,
                fontSize = 100.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                letterSpacing = 6.sp
            )
        }
        
        // 分隔线
        Box(
            modifier = Modifier
                .width(2.dp)
                .height(200.dp)
                .padding(horizontal = 32.dp)
        )
        
        // 右侧：日期和星期（40%）
        Column(
            modifier = Modifier
                .weight(0.4f)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = date,
                fontSize = 28.sp,
                fontWeight = FontWeight.Medium,
                color = textColor.copy(alpha = 0.9f)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = weekday,
                fontSize = 24.sp,
                fontWeight = FontWeight.Normal,
                color = textColor.copy(alpha = 0.8f)
            )
        }
    }
}

/**
 * 样式3：紧凑模式
 */
@Composable
private fun CompactClockDisplay(
    time: String,
    date: String,
    weekday: String,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 所有信息在一行
        Text(
            text = "$time  |  $date  |  $weekday",
            fontSize = 48.sp,
            fontWeight = FontWeight.Medium,
            color = textColor,
            letterSpacing = 2.sp
        )
    }
}

