package net.micode.desktopclock.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import net.micode.desktopclock.data.model.BackgroundTheme
import java.io.File

/**
 * 背景容器组件 - 支持纯色和图片背景
 */
@Composable
fun BackgroundContainer(
    theme: BackgroundTheme,
    imageUri: String?,
    dimAmount: Float,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    
    Box(modifier = modifier.fillMaxSize()) {
        // 背景层
        if (theme == BackgroundTheme.CUSTOM && !imageUri.isNullOrEmpty()) {
            // 显示背景图片
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(File(imageUri))
                    .crossfade(true)
                    .build(),
                contentDescription = "背景图片",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // 暗化遮罩层
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = dimAmount))
            )
        } else {
            // 显示纯色背景
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(theme.backgroundColor)
            )
        }
        
        // 内容层
        content()
    }
}

