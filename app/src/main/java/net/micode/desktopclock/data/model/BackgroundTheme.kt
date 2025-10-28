package net.micode.desktopclock.data.model

import androidx.compose.ui.graphics.Color

/**
 * 背景主题枚举
 */
enum class BackgroundTheme(val id: Int, val displayName: String, val backgroundColor: Color, val textColor: Color) {
    DARK(0, "深色", Color(0xFF1a1a1a), Color.White),
    LIGHT(1, "浅色", Color(0xFFf5f5f5), Color(0xFF1a1a1a)),
    BLUE(2, "蓝色", Color(0xFF1e3a5f), Color.White),
    GREEN(3, "绿色", Color(0xFF1a3a2e), Color.White),
    PURPLE(4, "紫色", Color(0xFF2d1b3d), Color.White),
    CUSTOM(5, "自定义图片", Color(0xFF1a1a1a), Color.White);

    companion object {
        fun fromId(id: Int): BackgroundTheme {
            return values().find { it.id == id } ?: DARK
        }
    }
}

