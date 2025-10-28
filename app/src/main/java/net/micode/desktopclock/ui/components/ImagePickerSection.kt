package net.micode.desktopclock.ui.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

/**
 * 图片选择区域组件
 */
@Composable
fun ImagePickerSection(
    currentImageUri: String?,
    dimAmount: Float,
    textColor: Color,
    onImageSelected: (String?) -> Unit,
    onDimAmountChanged: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            // 将图片复制到应用私有目录
            val imagePath = net.micode.desktopclock.utils.ImageUtils.copyImageToPrivateStorage(context, uri)
            onImageSelected(imagePath)
        } else {
            onImageSelected(null)
        }
    }
    
    Column(modifier = modifier) {
        Text(
            text = "自定义背景图片",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 图片预览
            Card(
                modifier = Modifier
                    .width(160.dp)
                    .height(120.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Transparent
                ),
                border = BorderStroke(1.dp, textColor.copy(alpha = 0.3f))
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (!currentImageUri.isNullOrEmpty()) {
                        AsyncImage(
                            model = currentImageUri,
                            contentDescription = "背景图片预览",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        // 暗化遮罩
                        if (dimAmount > 0) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = dimAmount))
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "未选择图片",
                                color = textColor.copy(alpha = 0.5f),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
            
            // 按钮组
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { imagePickerLauncher.launch("image/*") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = textColor.copy(alpha = 0.2f),
                        contentColor = textColor
                    )
                ) {
                    Text("选择图片")
                }
                
                if (!currentImageUri.isNullOrEmpty()) {
                    OutlinedButton(
                        onClick = { 
                            // 删除本地图片文件
                            net.micode.desktopclock.utils.ImageUtils.deleteBackgroundImage(context)
                            onImageSelected(null)
                        },
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = textColor
                        ),
                        border = BorderStroke(1.dp, textColor.copy(alpha = 0.5f))
                    ) {
                        Text("清除图片")
                    }
                }
            }
        }
        
        // 明暗度调整滑块
        if (!currentImageUri.isNullOrEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            
            DimAmountSlider(
                dimAmount = dimAmount,
                onDimAmountChanged = onDimAmountChanged,
                textColor = textColor
            )
        }
    }
}

/**
 * 明暗度调整滑块组件
 */
@Composable
fun DimAmountSlider(
    dimAmount: Float,
    onDimAmountChanged: (Float) -> Unit,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "暗化程度",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = textColor
            )
            Text(
                text = "${(dimAmount * 100).toInt()}%",
                fontSize = 16.sp,
                color = textColor.copy(alpha = 0.8f)
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Slider(
            value = dimAmount,
            onValueChange = onDimAmountChanged,
            valueRange = 0f..0.8f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = textColor,
                activeTrackColor = textColor.copy(alpha = 0.6f),
                inactiveTrackColor = textColor.copy(alpha = 0.2f)
            )
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "明亮",
                fontSize = 12.sp,
                color = textColor.copy(alpha = 0.6f)
            )
            Text(
                text = "较暗",
                fontSize = 12.sp,
                color = textColor.copy(alpha = 0.6f)
            )
        }
    }
}

