package net.micode.desktopclock.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

/**
 * 图片处理工具类
 */
object ImageUtils {
    
    private const val BACKGROUND_IMAGE_NAME = "background_image.jpg"
    
    /**
     * 将选择的图片复制到应用私有目录
     * 返回本地文件路径
     */
    fun copyImageToPrivateStorage(context: Context, uri: Uri): String? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val file = File(context.filesDir, BACKGROUND_IMAGE_NAME)
            
            FileOutputStream(file).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
            
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    
    /**
     * 删除保存的背景图片
     */
    fun deleteBackgroundImage(context: Context) {
        try {
            val file = File(context.filesDir, BACKGROUND_IMAGE_NAME)
            if (file.exists()) {
                file.delete()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    /**
     * 检查背景图片是否存在
     */
    fun backgroundImageExists(context: Context): Boolean {
        val file = File(context.filesDir, BACKGROUND_IMAGE_NAME)
        return file.exists()
    }
    
    /**
     * 获取背景图片路径
     */
    fun getBackgroundImagePath(context: Context): String? {
        val file = File(context.filesDir, BACKGROUND_IMAGE_NAME)
        return if (file.exists()) file.absolutePath else null
    }
}

