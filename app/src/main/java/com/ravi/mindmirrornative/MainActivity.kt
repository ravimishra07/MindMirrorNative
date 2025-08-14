package com.ravi.mindmirrornative

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MindMirrorNativeTheme {
                RootBottomNav()
            }
        }
    }
}
