package wat.edu.pl.secondappl

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var counter by mutableIntStateOf(0)

    fun incrementCounter() {
        counter++
    }

    var getname by mutableStateOf("")

    fun setName(value: String) {
        getname = value
    }

    var newItemText by mutableStateOf("")

    fun setNewItemText(value: String) {
        newItemText = value
    }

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
}