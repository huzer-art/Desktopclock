package net.micode.desktopclock.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import net.micode.desktopclock.data.model.FocusRecord

/**
 * SharedPreferences 管理类
 */
class PreferencesManager(context: Context) {
    
    private val settingsPrefs: SharedPreferences =
        context.getSharedPreferences("settings_prefs", Context.MODE_PRIVATE)
    
    private val focusPrefs: SharedPreferences =
        context.getSharedPreferences("focus_prefs", Context.MODE_PRIVATE)
    
    private val gson = Gson()
    
    // ========== 设置相关 ==========
    
    /**
     * 保存时钟样式
     */
    fun saveClockStyle(styleId: Int) {
        settingsPrefs.edit().putInt(KEY_CLOCK_STYLE, styleId).apply()
    }
    
    /**
     * 获取时钟样式
     */
    fun getClockStyle(): Int {
        return settingsPrefs.getInt(KEY_CLOCK_STYLE, 0)
    }
    
    /**
     * 保存背景主题
     */
    fun saveBackgroundTheme(themeId: Int) {
        settingsPrefs.edit().putInt(KEY_BACKGROUND_THEME, themeId).apply()
    }
    
    /**
     * 获取背景主题
     */
    fun getBackgroundTheme(): Int {
        return settingsPrefs.getInt(KEY_BACKGROUND_THEME, 0)
    }
    
    /**
     * 保存背景图片URI
     */
    fun saveBackgroundImageUri(uri: String?) {
        settingsPrefs.edit().putString(KEY_BACKGROUND_IMAGE_URI, uri).apply()
    }
    
    /**
     * 获取背景图片URI
     */
    fun getBackgroundImageUri(): String? {
        return settingsPrefs.getString(KEY_BACKGROUND_IMAGE_URI, null)
    }
    
    /**
     * 保存背景图片明暗度 (0.0 - 1.0)
     */
    fun saveBackgroundDimAmount(dimAmount: Float) {
        settingsPrefs.edit().putFloat(KEY_BACKGROUND_DIM_AMOUNT, dimAmount).apply()
    }
    
    /**
     * 获取背景图片明暗度
     */
    fun getBackgroundDimAmount(): Float {
        return settingsPrefs.getFloat(KEY_BACKGROUND_DIM_AMOUNT, 0.5f)
    }
    
    // ========== 专注模式相关 ==========
    
    /**
     * 保存专注记录列表
     */
    fun saveFocusRecords(records: List<FocusRecord>) {
        val json = gson.toJson(records)
        focusPrefs.edit().putString(KEY_FOCUS_RECORDS, json).apply()
    }
    
    /**
     * 获取专注记录列表
     */
    fun getFocusRecords(): List<FocusRecord> {
        val json = focusPrefs.getString(KEY_FOCUS_RECORDS, null) ?: return emptyList()
        val type = object : TypeToken<List<FocusRecord>>() {}.type
        return try {
            gson.fromJson(json, type)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * 添加专注记录
     */
    fun addFocusRecord(record: FocusRecord) {
        val records = getFocusRecords().toMutableList()
        records.add(record)
        saveFocusRecords(records)
    }
    
    /**
     * 保存总专注时长
     */
    fun saveTotalFocusTime(totalSeconds: Long) {
        focusPrefs.edit().putLong(KEY_TOTAL_FOCUS_TIME, totalSeconds).apply()
    }
    
    /**
     * 获取总专注时长
     */
    fun getTotalFocusTime(): Long {
        return focusPrefs.getLong(KEY_TOTAL_FOCUS_TIME, 0L)
    }
    
    /**
     * 增加专注时长
     */
    fun addFocusTime(seconds: Int) {
        val total = getTotalFocusTime() + seconds
        saveTotalFocusTime(total)
    }
    
    companion object {
        private const val KEY_CLOCK_STYLE = "clock_style"
        private const val KEY_BACKGROUND_THEME = "background_theme"
        private const val KEY_BACKGROUND_IMAGE_URI = "background_image_uri"
        private const val KEY_BACKGROUND_DIM_AMOUNT = "background_dim_amount"
        private const val KEY_FOCUS_RECORDS = "focus_records"
        private const val KEY_TOTAL_FOCUS_TIME = "total_focus_time"
    }
}

