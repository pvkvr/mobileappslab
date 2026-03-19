package wat.edu.pl.secondappl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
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

                    NameTextField()
                }
            }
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
fun UserList(modifier: Modifier = Modifier, viewModel : MainViewModel = viewModel()){
    Button(viewModel.addItem())

}
