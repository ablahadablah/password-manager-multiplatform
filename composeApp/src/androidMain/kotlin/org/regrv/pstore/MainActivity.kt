package org.regrv.pstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.regrv.pstore.domain.encryption.KeysManager
import org.regrv.pstore.ui.RootScreen
import org.regrv.pstore.ui.theme.AppTheme


class MainActivity : ComponentActivity() {
    lateinit var newKeysManager: KeysManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()


        setContent {
            AppTheme {
                RootScreen()
            }
        }
    }
}