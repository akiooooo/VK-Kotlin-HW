package com.akio.hw3

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.content.edit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        val preferences = getSharedPreferences("pledge", MODE_PRIVATE)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize().background(Plum).statusBarsPadding(),
                    color = Color(0xFFFCFAFF),
                    contentColor = Plum
                ) {
                    PledgeApp(preferences)
                }
            }
        }
    }
}

@Composable
fun PledgeApp(preferences: SharedPreferences) {
    var selectedName by rememberSaveable { mutableStateOf<String?>(null) }
    var favorites by remember {
        mutableStateOf(preferences.getStringSet("favorites", emptySet()).orEmpty())
    }
    var supported by rememberSaveable { mutableStateOf(emptyList<String>()) }
    val listState = rememberSaveableStateHolder()
    val selected = projects.find { it.name == selectedName }

    fun toggleFavorite(name: String) {
        favorites = if (name in favorites) favorites - name else favorites + name
        preferences.edit { putStringSet("favorites", favorites) }
    }

    Box(Modifier.navigationBarsPadding().imePadding()) {
        if (selected == null) {
            listState.SaveableStateProvider("projects") {
                ProjectsScreen(
                    favorites = favorites,
                    supported = supported,
                    onOpen = { selectedName = it },
                    onFavorite = ::toggleFavorite
                )
            }
        } else {
            BackHandler { selectedName = null }
            ProjectScreen(
                project = selected,
                favorite = selected.name in favorites,
                supported = selected.name in supported,
                onFavorite = { toggleFavorite(selected.name) },
                onSupport = { supported = supported + selected.name },
                onBack = { selectedName = null }
            )
        }
    }
}
