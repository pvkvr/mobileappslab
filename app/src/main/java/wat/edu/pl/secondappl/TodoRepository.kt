package wat.edu.pl.secondappl

import kotlinx.coroutines.flow.Flow

class TodoRepository(private val todoDao: TodoDao) {

    val todos: Flow<List<TodoEntity>> = todoDao.getAllTodos()

    suspend fun addTodo(title: String) {
        val todo = TodoEntity(
            title = title,
            createdAt = System.currentTimeMillis()
        )
        todoDao.insertTodo(todo)
    }

    suspend fun removeTodo(todo: TodoEntity) {
        todoDao.deleteTodo(todo)
    }
}
