package net.micode.desktopclock

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.compose.rememberNavController
import net.micode.desktopclock.data.repository.FocusRepository
import net.micode.desktopclock.data.repository.SettingsRepository
import net.micode.desktopclock.ui.navigation.NavGraph
import net.micode.desktopclock.ui.theme.DesktopclockTheme
import net.micode.desktopclock.utils.PreferencesManager
import net.micode.desktopclock.viewmodel.ClockViewModel
import net.micode.desktopclock.viewmodel.FocusViewModel
import net.micode.desktopclock.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    
    private lateinit var clockViewModel: ClockViewModel
    private lateinit var settingsViewModel: SettingsViewModel
    private lateinit var focusViewModel: FocusViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 保持屏幕常亮
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        
        // 隐藏状态栏和导航栏（沉浸式全屏）
        enableEdgeToEdge()
        hideSystemUI()
        
        // 初始化依赖
        initializeDependencies()
        
        setContent {
            DesktopclockTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    
                    NavGraph(
                        navController = navController,
                        clockViewModel = clockViewModel,
                        settingsViewModel = settingsViewModel,
                        focusViewModel = focusViewModel
                    )
                }
            }
        }
    }
    
    /**
     * 初始化依赖注入
     */
    private fun initializeDependencies() {
        val preferencesManager = PreferencesManager(this)
        val settingsRepository = SettingsRepository(preferencesManager)
        val focusRepository = FocusRepository(preferencesManager)
        
        clockViewModel = ClockViewModel(settingsRepository)
        settingsViewModel = SettingsViewModel(settingsRepository)
        focusViewModel = FocusViewModel(focusRepository)
    }
    
    /**
     * 隐藏系统UI（状态栏和导航栏）
     */
    private fun hideSystemUI() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}