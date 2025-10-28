package net.micode.desktopclock.ui.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 图片选择按钮组件
 */
@Composable
fun ImagePickerButton(
    currentImageUri: String?,
    textColor: Color,
    onImageSelected: (String?) -> Unit,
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
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 选择图片按钮
            Button(
                onClick = { imagePickerLauncher.launch("image/*") },
                modifier = Modifier.height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = textColor.copy(alpha = 0.2f),
                    contentColor = textColor
                )
            ) {
                Text(
                    text = if (currentImageUri.isNullOrEmpty()) "选择图片" else "更换图片",
                    fontSize = 16.sp
                )
            }
            
            // 清除图片按钮
            if (!currentImageUri.isNullOrEmpty()) {
                OutlinedButton(
                    onClick = { 
                        // 删除本地图片文件
                        net.micode.desktopclock.utils.ImageUtils.deleteBackgroundImage(context)
                        onImageSelected(null)
                    },
                    modifier = Modifier.height(56.dp),
                    border = BorderStroke(1.dp, textColor.copy(alpha = 0.5f)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = textColor
                    )
                ) {
                    Text(
                        text = "清除图片",
                        fontSize = 16.sp
                    )
                }
            }
        }
        
        // 提示文字
        if (!currentImageUri.isNullOrEmpty()) {
            Text(
                text = "已选择图片",
                fontSize = 14.sp,
                color = textColor.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}


