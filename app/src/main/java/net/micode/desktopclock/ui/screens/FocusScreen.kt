package net.micode.desktopclock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.micode.desktopclock.data.model.BackgroundTheme
import net.micode.desktopclock.ui.components.BackgroundContainer
import net.micode.desktopclock.ui.components.FocusTimer
import net.micode.desktopclock.viewmodel.ClockViewModel
import net.micode.desktopclock.viewmodel.FocusViewModel

/**
 * 专注模式界面
 */
@Composable
fun FocusScreen(
    viewModel: FocusViewModel,
    clockViewModel: ClockViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundTheme = clockViewModel.backgroundTheme
    
    BackgroundContainer(
        theme = backgroundTheme,
        imageUri = clockViewModel.backgroundImageUri,
        dimAmount = clockViewModel.backgroundDimAmount,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 顶部返回按钮
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (viewModel.isRunning) {
                        viewModel.stopAndSave()
                    }
                    onNavigateBack()
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "返回",
                        tint = backgroundTheme.textColor,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Text(
                    text = "专注模式",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = backgroundTheme.textColor
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 提示文本
            Text(
                text = if (viewModel.isCompleted) "恭喜完成！" else "25分钟专注时间",
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = backgroundTheme.textColor.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // 计时器
            FocusTimer(
                formattedTime = viewModel.formattedTime,
                progress = viewModel.progress,
                textColor = backgroundTheme.textColor,
                size = 320.dp
            )
            
            Spacer(modifier = Modifier.height(64.dp))
            
            // 控制按钮
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 开始/暂停按钮
                if (!viewModel.isCompleted) {
                    FloatingActionButton(
                        onClick = {
                            if (viewModel.isRunning) {
                                viewModel.pause()
                            } else {
                                viewModel.start()
                            }
                        },
                        containerColor = backgroundTheme.textColor.copy(alpha = 0.9f),
                        contentColor = backgroundTheme.backgroundColor,
                        modifier = Modifier.size(72.dp)
                    ) {
                        if (viewModel.isRunning) {
                            // 暂停图标 - 两个竖条
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(8.dp)
                                        .height(28.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(backgroundTheme.backgroundColor)
                                )
                                Box(
                                    modifier = Modifier
                                        .width(8.dp)
                                        .height(28.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(backgroundTheme.backgroundColor)
                                )
                            }
                        } else {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = "开始",
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }
                }
                
                // 重置按钮
                FloatingActionButton(
                    onClick = { viewModel.reset() },
                    containerColor = backgroundTheme.textColor.copy(alpha = 0.3f),
                    contentColor = backgroundTheme.textColor,
                    modifier = Modifier.size(72.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "重置",
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }
    }
}

