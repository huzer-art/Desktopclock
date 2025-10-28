package net.micode.desktopclock.data.repository

import net.micode.desktopclock.data.model.BackgroundTheme
import net.micode.desktopclock.data.model.ClockStyle
import net.micode.desktopclock.utils.PreferencesManager

/**
 * 设置数据仓库
 */
class SettingsRepository(private val preferencesManager: PreferencesManager) {
    
    /**
     * 获取当前时钟样式
     */
    fun getClockStyle(): ClockStyle {
        val styleId = preferencesManager.getClockStyle()
        return ClockStyle.fromId(styleId)
    }
    
    /**
     * 保存时钟样式
     */
    fun saveClockStyle(style: ClockStyle) {
        preferencesManager.saveClockStyle(style.id)
    }
    
    /**
     * 获取当前背景主题
     */
    fun getBackgroundTheme(): BackgroundTheme {
        val themeId = preferencesManager.getBackgroundTheme()
        return BackgroundTheme.fromId(themeId)
    }
    
    /**
     * 保存背景主题
     */
    fun saveBackgroundTheme(theme: BackgroundTheme) {
        preferencesManager.saveBackgroundTheme(theme.id)
    }
    
    /**
     * 保存背景图片URI
     */
    fun saveBackgroundImageUri(uri: String?) {
        preferencesManager.saveBackgroundImageUri(uri)
    }
    
    /**
     * 获取背景图片URI
     */
    fun getBackgroundImageUri(): String? {
        return preferencesManager.getBackgroundImageUri()
    }
    
    /**
     * 保存背景明暗度
     */
    fun saveBackgroundDimAmount(dimAmount: Float) {
        preferencesManager.saveBackgroundDimAmount(dimAmount)
    }
    
    /**
     * 获取背景明暗度
     */
    fun getBackgroundDimAmount(): Float {
        return preferencesManager.getBackgroundDimAmount()
    }
}

