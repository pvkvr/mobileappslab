package wat.edu.pl.secondappl

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TodoRepository

    val todos: Flow<List<TodoEntity>>

    init {
        val dao = AppDatabase.getDatabase(application).todoDao()
        repository = TodoRepository(dao)
        todos = repository.todos
    }

    fun add(title: String) {
        viewModelScope.launch {
            repository.addTodo(title)
        }
    }

    fun delete(todo: TodoEntity) {
        viewModelScope.launch {
            repository.removeTodo(todo)
        }
    }
}
