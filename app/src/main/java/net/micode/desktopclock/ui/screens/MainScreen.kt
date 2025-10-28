package net.micode.desktopclock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.micode.desktopclock.ui.components.BackgroundContainer
import net.micode.desktopclock.ui.components.ClockDisplay
import net.micode.desktopclock.viewmodel.ClockViewModel

/**
 * 主界面 - 时钟显示
 */
@Composable
fun MainScreen(
    viewModel: ClockViewModel,
    onNavigateToSettings: () -> Unit,
    onNavigateToFocus: () -> Unit,
    onNavigateToStats: () -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = viewModel.backgroundTheme
    
    BackgroundContainer(
        theme = theme,
        imageUri = viewModel.backgroundImageUri,
        dimAmount = viewModel.backgroundDimAmount,
        modifier = modifier
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
        // 顶部设置按钮
        IconButton(
            onClick = onNavigateToSettings,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "设置",
                tint = theme.textColor,
                modifier = Modifier.size(32.dp)
            )
        }
        
        // 中央时钟显示
        ClockDisplay(
            time = viewModel.currentTime,
            date = viewModel.currentDate,
            weekday = viewModel.currentWeekday,
            style = viewModel.clockStyle,
            textColor = theme.textColor,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 48.dp)
        )
        
        // 底部按钮
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // 专注模式按钮
            Button(
                onClick = onNavigateToFocus,
                modifier = Modifier
                    .height(56.dp)
                    .width(180.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = theme.textColor.copy(alpha = 0.2f),
                    contentColor = theme.textColor
                )
            ) {
                Text(
                    text = "专注模式",
                    fontSize = 18.sp
                )
            }
            
            // 统计按钮
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(theme.textColor.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                TextButton(
                    onClick = onNavigateToStats,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = "统计",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = theme.textColor
                    )
                }
            }
        }
        }
    }
}


