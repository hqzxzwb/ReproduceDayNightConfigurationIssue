package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView

const val TAG = "TestConfigurationChange"

class MainActivity : AppCompatActivity() {
    private var nightMode by mutableIntStateOf(AppCompatDelegate.getDefaultNightMode())
    private var configurationChangeLog by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        configurationChangeLog += "Initializing with configuration ${resources.configuration.string()}\n"

        setContentView(R.layout.main)
        val view = findViewById<ComposeView>(R.id.container)
        view.setContent {
            MaterialTheme {
                Content(Modifier.background(MaterialTheme.colorScheme.background).systemBarsPadding())
            }
        }
    }

    @Composable
    fun Content(modifier: Modifier = Modifier) {
        Column(modifier) {
            Text("Current mode: ${textForMode(nightMode)}")
            listOf(
                AppCompatDelegate.MODE_NIGHT_YES,
                AppCompatDelegate.MODE_NIGHT_NO,
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM,
            ).forEach { mode ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                        .clickable {
                            AppCompatDelegate.setDefaultNightMode(mode)
                            nightMode = mode
                        },
                ) {
                    RadioButton(
                        selected = nightMode == mode,
                        onClick = null,
                    )
                    Text(textForMode(mode))
                }
            }
            Text(text = configurationChangeLog, modifier = Modifier.verticalScroll(rememberScrollState()))
        }
    }

    private fun textForMode(mode: Int): String {
        return when (mode) {
            AppCompatDelegate.MODE_NIGHT_UNSPECIFIED -> "NIGHT_UNSPECIFIED"
            AppCompatDelegate.MODE_NIGHT_YES -> "NIGHT_YES"
            AppCompatDelegate.MODE_NIGHT_NO -> "NIGHT_NO"
            AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM -> "NIGHT_FOLLOW_SYSTEM"
            else -> "UNKNOWN"
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        configurationChangeLog += "onConfigurationChanged: ${newConfig.string()}\n"
    }
}

private fun Configuration.string() =
    "Configuration(${System.identityHashCode(this).toHexString()}, " +
        "night=${(uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES}" +
        ")"
