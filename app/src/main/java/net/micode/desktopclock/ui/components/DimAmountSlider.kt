package net.micode.desktopclock.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 明暗度调整滑块组件
 */
@Composable
fun DimAmountSlider(
    dimAmount: Float,
    textColor: Color,
    onDimAmountChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "图片明暗度",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            
            Text(
                text = "${(dimAmount * 100).toInt()}%",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = textColor.copy(alpha = 0.8f)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Slider(
            value = dimAmount,
            onValueChange = onDimAmountChange,
            valueRange = 0f..0.8f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = textColor,
                activeTrackColor = textColor.copy(alpha = 0.8f),
                inactiveTrackColor = textColor.copy(alpha = 0.3f)
            )
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "明亮",
                fontSize = 14.sp,
                color = textColor.copy(alpha = 0.6f)
            )
            
            Text(
                text = "较暗",
                fontSize = 14.sp,
                color = textColor.copy(alpha = 0.6f)
            )
        }
        
        Text(
            text = "提示：调整明暗度可以让时间更清晰",
            fontSize = 12.sp,
            color = textColor.copy(alpha = 0.5f),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}


