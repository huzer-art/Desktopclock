package net.micode.desktopclock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.micode.desktopclock.data.model.BackgroundTheme
import net.micode.desktopclock.data.model.FocusRecord
import net.micode.desktopclock.ui.components.BackgroundContainer
import net.micode.desktopclock.viewmodel.ClockViewModel
import net.micode.desktopclock.viewmodel.FocusViewModel

/**
 * 统计界面
 */
@Composable
fun StatsScreen(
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
            modifier = Modifier
                .fillMaxSize()
                .padding(48.dp)
        ) {
            // 顶部栏
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "返回",
                        tint = backgroundTheme.textColor,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Text(
                    text = "专注统计",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = backgroundTheme.textColor
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 统计卡片
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 今日专注时长
                StatCard(
                    title = "今日专注",
                    value = viewModel.getTodayFocusTime(),
                    textColor = backgroundTheme.textColor,
                    modifier = Modifier.weight(1f)
                )
                
                // 总专注时长
                StatCard(
                    title = "总计专注",
                    value = viewModel.getTotalFocusTime(),
                    textColor = backgroundTheme.textColor,
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 历史记录标题
            Text(
                text = "最近记录",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = backgroundTheme.textColor,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            // 历史记录列表
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.getRecentRecords()) { record ->
                    RecordItem(
                        record = record,
                        textColor = backgroundTheme.textColor
                    )
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    textColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = textColor.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                color = textColor.copy(alpha = 0.7f)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Composable
private fun RecordItem(
    record: FocusRecord,
    textColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = textColor.copy(alpha = 0.08f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 完成状态图标
            if (record.completed) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "已完成",
                    tint = textColor,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                // 未完成 - 空心圆
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .border(
                            width = 2.dp,
                            color = textColor.copy(alpha = 0.5f),
                            shape = CircleShape
                        )
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // 日期和时间
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = record.date,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor
                )
                
                Text(
                    text = record.startTime,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = textColor.copy(alpha = 0.7f)
                )
            }
            
            // 时长
            Text(
                text = record.formatDuration(),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

