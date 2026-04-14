package com.example.fooddeliveryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.lifecycleScope
import com.example.fooddeliveryapp.ui.components.layout.FoodDashScaffold
import com.example.fooddeliveryapp.ui.theme.FoodDashTheme
import com.example.fooddeliveryapp.ui.theme.ThemeMode
import com.example.fooddeliveryapp.util.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var dataStore: DataStore<Preferences>

    private var themeMode by mutableStateOf(ThemeMode.SYSTEM)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycleScope.launch {
            val themeModeKey = stringPreferencesKey(Constants.THEME_MODE_KEY)
            val stored = dataStore.data.map { it[themeModeKey] }.first()
            if (stored != null) {
                themeMode = try { ThemeMode.valueOf(stored) } catch (_: Exception) { ThemeMode.SYSTEM }
            }
        }

        setContent {
            FoodDashTheme(themeMode = themeMode) {
                FoodDashScaffold(
                    onThemeChanged = { mode -> themeMode = mode }
                )
            }
        }
    }
}