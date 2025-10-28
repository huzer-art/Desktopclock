package net.micode.desktopclock.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import net.micode.desktopclock.data.model.BackgroundTheme
import net.micode.desktopclock.data.model.ClockStyle
import net.micode.desktopclock.data.repository.SettingsRepository

/**
 * 设置界面ViewModel
 */
class SettingsViewModel(private val settingsRepository: SettingsRepository) : ViewModel() {
    
    // 当前选中的时钟样式
    var selectedClockStyle by mutableStateOf(ClockStyle.CLASSIC)
        private set
    
    // 当前选中的背景主题
    var selectedBackgroundTheme by mutableStateOf(BackgroundTheme.DARK)
        private set
    
    // 背景图片URI
    var backgroundImageUri by mutableStateOf<String?>(null)
        private set
    
    // 背景明暗度
    var dimAmount by mutableStateOf(0.5f)
        private set
    
    init {
        loadSettings()
    }
    
    /**
     * 加载当前设置
     */
    private fun loadSettings() {
        selectedClockStyle = settingsRepository.getClockStyle()
        selectedBackgroundTheme = settingsRepository.getBackgroundTheme()
        backgroundImageUri = settingsRepository.getBackgroundImageUri()
        dimAmount = settingsRepository.getBackgroundDimAmount()
    }
    
    /**
     * 选择时钟样式
     */
    fun selectClockStyle(style: ClockStyle) {
        selectedClockStyle = style
        settingsRepository.saveClockStyle(style)
    }
    
    /**
     * 选择背景主题
     */
    fun selectBackgroundTheme(theme: BackgroundTheme) {
        selectedBackgroundTheme = theme
        settingsRepository.saveBackgroundTheme(theme)
    }
    
    /**
     * 设置背景图片
     */
    fun setBackgroundImage(uri: String?) {
        backgroundImageUri = uri
        settingsRepository.saveBackgroundImageUri(uri)
        if (uri != null) {
            // 自动切换到自定义图片主题
            selectBackgroundTheme(BackgroundTheme.CUSTOM)
        }
    }
    
    /**
     * 更新背景明暗度
     */
    fun updateDimAmount(newDimAmount: Float) {
        dimAmount = newDimAmount
        settingsRepository.saveBackgroundDimAmount(newDimAmount)
    }
}
