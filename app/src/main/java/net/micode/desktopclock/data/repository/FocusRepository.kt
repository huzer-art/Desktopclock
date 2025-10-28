package net.micode.desktopclock.data.repository

import net.micode.desktopclock.data.model.FocusRecord
import net.micode.desktopclock.utils.PreferencesManager
import net.micode.desktopclock.utils.TimeFormatter
import java.util.*

/**
 * 专注数据仓库
 */
class FocusRepository(private val preferencesManager: PreferencesManager) {
    
    /**
     * 获取所有专注记录
     */
    fun getAllRecords(): List<FocusRecord> {
        return preferencesManager.getFocusRecords()
    }
    
    /**
     * 添加专注记录
     */
    fun addRecord(duration: Int, completed: Boolean) {
        val calendar = Calendar.getInstance()
        val record = FocusRecord(
            date = TimeFormatter.formatDate(calendar),
            startTime = TimeFormatter.formatTime(calendar),
            duration = duration,
            completed = completed
        )
        preferencesManager.addFocusRecord(record)
        preferencesManager.addFocusTime(duration)
    }
    
    /**
     * 获取今日专注时长（秒）
     */
    fun getTodayFocusTime(): Int {
        val today = TimeFormatter.formatDate(Calendar.getInstance())
        val records = getAllRecords()
        return records
            .filter { it.date == today }
            .sumOf { it.duration }
    }
    
    /**
     * 获取总专注时长（秒）
     */
    fun getTotalFocusTime(): Long {
        return preferencesManager.getTotalFocusTime()
    }
    
    /**
     * 获取最近的记录（限制数量）
     */
    fun getRecentRecords(limit: Int = 10): List<FocusRecord> {
        return getAllRecords().takeLast(limit).reversed()
    }
}

