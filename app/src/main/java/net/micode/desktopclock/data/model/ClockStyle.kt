package net.micode.desktopclock.data.model

/**
 * 时钟显示样式枚举
 */
enum class ClockStyle(val id: Int, val displayName: String) {
    CLASSIC(0, "经典大屏"),
    ELEGANT(1, "优雅分栏"),
    COMPACT(2, "紧凑模式");

    companion object {
        fun fromId(id: Int): ClockStyle {
            return values().find { it.id == id } ?: CLASSIC
        }
    }
}

