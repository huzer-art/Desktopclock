package net.micode.desktopclock.utils

import java.text.SimpleDateFormat
import java.util.*

/**
 * 时间格式化工具类
 */
object TimeFormatter {
    
    /**
     * 格式化时间为 HH:mm:ss
     */
    fun formatTime(calendar: Calendar): String {
        val format = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return format.format(calendar.time)
    }
    
    /**
     * 格式化日期为 yyyy-MM-dd
     */
    fun formatDate(calendar: Calendar): String {
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return format.format(calendar.time)
    }
    
    /**
     * 格式化日期为中文 yyyy年MM月dd日
     */
    fun formatDateChinese(calendar: Calendar): String {
        val format = SimpleDateFormat("yyyy年MM月dd日", Locale.CHINA)
        return format.format(calendar.time)
    }
    
    /**
     * 获取星期几
     */
    fun getWeekday(calendar: Calendar): String {
        val weekdays = arrayOf("星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六")
        return weekdays[calendar.get(Calendar.DAY_OF_WEEK) - 1]
    }
    
    /**
     * 格式化秒数为 MM:SS
     */
    fun formatSeconds(seconds: Int): String {
        val minutes = seconds / 60
        val secs = seconds % 60
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, secs)
    }
    
    /**
     * 格式化时长为可读字符串（例如：1小时23分45秒）
     */
    fun formatDuration(seconds: Int): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60
        
        return when {
            hours > 0 -> "${hours}小时${minutes}分${secs}秒"
            minutes > 0 -> "${minutes}分${secs}秒"
            else -> "${secs}秒"
        }
    }
}

