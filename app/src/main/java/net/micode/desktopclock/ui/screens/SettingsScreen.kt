package net.micode.desktopclock.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.micode.desktopclock.ui.components.BackgroundContainer
import net.micode.desktopclock.ui.components.DimAmountSlider
import net.micode.desktopclock.ui.components.ImagePickerButton
import net.micode.desktopclock.ui.components.StyleSelector
import net.micode.desktopclock.ui.components.ThemeSelector
import net.micode.desktopclock.viewmodel.SettingsViewModel

/**
 * 设置界面
 */
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = viewModel.selectedBackgroundTheme
    val scrollState = rememberScrollState()
    
    BackgroundContainer(
        theme = theme,
        imageUri = viewModel.backgroundImageUri,
        dimAmount = viewModel.dimAmount,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(48.dp)
                .verticalScroll(scrollState)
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
                        tint = theme.textColor,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Text(
                    text = "设置",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.textColor
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // 样式选择器
            StyleSelector(
                selectedStyle = viewModel.selectedClockStyle,
                textColor = theme.textColor,
                onStyleSelected = { viewModel.selectClockStyle(it) }
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // 主题选择器
            ThemeSelector(
                selectedTheme = viewModel.selectedBackgroundTheme,
                textColor = theme.textColor,
                onThemeSelected = { viewModel.selectBackgroundTheme(it) }
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // 背景图片选择器
            ImagePickerButton(
                currentImageUri = viewModel.backgroundImageUri,
                textColor = theme.textColor,
                onImageSelected = { viewModel.setBackgroundImage(it) }
            )
            
            // 明暗度滑块（仅在有背景图片时显示）
            if (!viewModel.backgroundImageUri.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(32.dp))
                
                DimAmountSlider(
                    dimAmount = viewModel.dimAmount,
                    textColor = theme.textColor,
                    onDimAmountChange = { viewModel.updateDimAmount(it) }
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

