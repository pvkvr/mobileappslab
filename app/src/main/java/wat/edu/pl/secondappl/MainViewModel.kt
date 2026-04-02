package wat.edu.pl.secondappl

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

val Context.dataStore by preferencesDataStore(name = "settings")

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val context = application.applicationContext

    var counter by mutableIntStateOf(0)

    fun incrementCounter() {
        counter++
    }

    var getname by mutableStateOf("")

    var newItemText by mutableStateOf("")

    val itemsList = mutableStateListOf<String>()

    fun addItem() {
        if (newItemText.trim().isNotEmpty()) {
            itemsList.add(newItemText)
            newItemText = ""
        }
    }

    fun removeItem(item: String) {
        itemsList.remove(item)
    }

    private val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")

    val darkMode: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[DARK_MODE_KEY] ?: false
        }

    fun toggleDarkMode(value: Boolean) {
        viewModelScope.launch {
            context.dataStore.edit { settings ->
                settings[DARK_MODE_KEY] = value
            }
        }
    }
}