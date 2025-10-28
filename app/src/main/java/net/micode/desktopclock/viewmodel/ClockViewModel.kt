package net.micode.desktopclock.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import net.micode.desktopclock.data.model.BackgroundTheme
import net.micode.desktopclock.data.model.ClockStyle
import net.micode.desktopclock.data.repository.SettingsRepository
import net.micode.desktopclock.utils.TimeFormatter
import java.util.*

/**
 * 时钟主界面ViewModel
 */
class ClockViewModel(private val settingsRepository: SettingsRepository) : ViewModel() {
    
    // 当前时间
    var currentTime by mutableStateOf("")
        private set
    
    // 当前日期
    var currentDate by mutableStateOf("")
        private set
    
    // 当前星期
    var currentWeekday by mutableStateOf("")
        private set
    
    // 时钟样式
    var clockStyle by mutableStateOf(ClockStyle.CLASSIC)
        private set
    
    // 背景主题
    var backgroundTheme by mutableStateOf(BackgroundTheme.DARK)
        private set
    
    // 背景图片URI
    var backgroundImageUri by mutableStateOf<String?>(null)
        private set
    
    // 背景明暗度
    var backgroundDimAmount by mutableStateOf(0.5f)
        private set
    
    init {
        // 加载设置
        loadSettings()
        // 启动时钟更新
        startClockUpdate()
    }
    
    /**
     * 加载设置
     */
    private fun loadSettings() {
        clockStyle = settingsRepository.getClockStyle()
        backgroundTheme = settingsRepository.getBackgroundTheme()
        backgroundImageUri = settingsRepository.getBackgroundImageUri()
        backgroundDimAmount = settingsRepository.getBackgroundDimAmount()
    }
    
    /**
     * 启动时钟更新（每秒更新）
     */
    private fun startClockUpdate() {
        viewModelScope.launch {
            while (true) {
                updateTime()
                delay(1000) // 每秒更新一次
            }
        }
    }
    
    /**
     * 更新时间
     */
    private fun updateTime() {
        val calendar = Calendar.getInstance()
        currentTime = TimeFormatter.formatTime(calendar)
        currentDate = TimeFormatter.formatDateChinese(calendar)
        currentWeekday = TimeFormatter.getWeekday(calendar)
    }
    
    /**
     * 刷新设置（从设置界面返回时调用）
     */
    fun refreshSettings() {
        loadSettings()
    }
}

