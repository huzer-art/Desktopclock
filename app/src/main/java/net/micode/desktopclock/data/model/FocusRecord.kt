package net.micode.desktopclock.data.model

/**
 * 专注记录数据类
 */
data class FocusRecord(
    val date: String,           // 日期 "yyyy-MM-dd"
    val startTime: String,      // 开始时间 "HH:mm:ss"
    val duration: Int,          // 时长（秒）
    val completed: Boolean      // 是否完成25分钟
) {
    /**
     * 格式化时长为可读字符串
     */
    fun formatDuration(): String {
        val minutes = duration / 60
        val seconds = duration % 60
        return "${minutes}分${seconds}秒"
    }
}

