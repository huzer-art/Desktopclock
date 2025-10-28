package net.micode.desktopclock.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import net.micode.desktopclock.data.model.FocusRecord
import net.micode.desktopclock.data.repository.FocusRepository
import net.micode.desktopclock.utils.TimeFormatter

/**
 * 专注模式ViewModel
 */
class FocusViewModel(private val focusRepository: FocusRepository) : ViewModel() {
    
    // 倒计时总时长（25分钟 = 1500秒）
    private val totalDuration = 25 * 60
    
    // 剩余时间（秒）
    var remainingTime by mutableStateOf(totalDuration)
        private set
    
    // 是否正在运行
    var isRunning by mutableStateOf(false)
        private set
    
    // 是否已完成
    var isCompleted by mutableStateOf(false)
        private set
    
    // 已经过的时间（用于记录）
    var elapsedTime by mutableStateOf(0)
        private set
    
    // 进度（0.0 - 1.0）
    val progress: Float
        get() = (totalDuration - remainingTime).toFloat() / totalDuration
    
    // 格式化的剩余时间
    val formattedTime: String
        get() = TimeFormatter.formatSeconds(remainingTime)
    
    private var timerJob: Job? = null
    
    /**
     * 开始计时
     */
    fun start() {
        if (!isRunning && !isCompleted) {
            isRunning = true
            timerJob = viewModelScope.launch {
                while (remainingTime > 0 && isRunning) {
                    delay(1000)
                    remainingTime--
                    elapsedTime++
                    
                    // 检查是否完成
                    if (remainingTime == 0) {
                        onComplete()
                    }
                }
            }
        }
    }
    
    /**
     * 暂停计时
     */
    fun pause() {
        isRunning = false
        timerJob?.cancel()
    }
    
    /**
     * 重置计时器
     */
    fun reset() {
        isRunning = false
        isCompleted = false
        remainingTime = totalDuration
        elapsedTime = 0
        timerJob?.cancel()
    }
    
    /**
     * 完成专注
     */
    private fun onComplete() {
        isRunning = false
        isCompleted = true
        // 保存记录
        focusRepository.addRecord(elapsedTime, true)
    }
    
    /**
     * 停止并保存（未完成）
     */
    fun stopAndSave() {
        if (elapsedTime > 0) {
            focusRepository.addRecord(elapsedTime, false)
        }
        reset()
    }
    
    /**
     * 今日专注时长
     */
    fun getTodayFocusTime(): String {
        val seconds = focusRepository.getTodayFocusTime()
        return TimeFormatter.formatDuration(seconds)
    }
    
    /**
     * 总专注时长
     */
    fun getTotalFocusTime(): String {
        val seconds = focusRepository.getTotalFocusTime()
        return TimeFormatter.formatDuration(seconds.toInt())
    }
    
    /**
     * 获取最近的记录
     */
    fun getRecentRecords(): List<FocusRecord> {
        return focusRepository.getRecentRecords(10)
    }
}

