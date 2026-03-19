package wat.edu.pl.secondappl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import wat.edu.pl.secondappl.ui.theme.SecondApplTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SecondApplTheme {
                Column(
                    Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    horizontalAlignment = Alignment.Start,
                ) {
                    CounterButton()
                    NameTextField()
                    UserList()
                }
            }
        }
    }

    @Composable
    fun CounterButton(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
        Column() {
            Button(onClick = { viewModel.incrementCounter() }) {
                Text("Zwiększ")
            }
            Text("Licznik = ${viewModel.counter}")

        }
    }

    @Composable
    fun NameTextField(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
        Column {
            OutlinedTextField(
                value = viewModel.getname,
                onValueChange = { newText -> viewModel.getname = newText },
                label = { Text("Podaj imię") }
            )
            Text(
                text = if (viewModel.getname.isBlank()) "Witaj!" else "Witaj, ${viewModel.getname}!",
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun UserList(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = viewModel.newItemText,
            onValueChange = { viewModel.newItemText = it },
            label = { Text("Dodaj element") }
        )
        Button(onClick = { viewModel.addItem() }) {
            Text("Dodaj")
        }
        LazyColumn {
            items(viewModel.itemsList) { item ->
                Row()
                {
                    Text(text = item)
                    Button(onClick = { viewModel.itemsList.remove(item) }) {
                        Text("Usuń")
                    }
                }
            }
        }
    }
}
