package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.entity.VisitorEntity
import com.example.myapplication.domain.model.MainViewModel
import com.example.myapplication.ui.add.AddVisitorScreen
import com.example.myapplication.ui.list.ListingScreen
import com.example.myapplication.ui.login.LoginScreen
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    lateinit var viewModel: MainViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   val context= LocalContext.current
                        val db = AppDatabase.getInstance(context)
                        viewModel = MainViewModel(db)
                    Greeting(viewModel)
                }
            }
        }
    }
}

@Composable
fun Greeting(vm: MainViewModel) {

    var screen by rememberSaveable { mutableStateOf("login") }
    var selectedVisitor by remember { mutableStateOf<VisitorEntity?>(null) }

    when (screen) {

        "login" -> LoginScreen(vm) {
            screen = "list"
        }

        "list" -> ListingScreen(vm,
            onAdd = {
                selectedVisitor = null
                screen = "add"
            },
            onItemClick = {
                selectedVisitor = it
                screen = "add"
            }
        )

        "add" -> AddVisitorScreen(
            vm = vm,
            visitorEntity = selectedVisitor, // 🔥 pass data
            onSave = { screen = "list" }
        )
    }
}
