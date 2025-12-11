package com.example.firstapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firstapps.ui.theme.FirstAppsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstAppsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Billiam",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//The @Composable annotation tells the JetPack Composer to generate the UI
//All functions annotated with @composable can be called from setContent(), or other Composable functions
//@Composable function names are capitalized
//@Composable functions can't return anything
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Box {
        Text(
            text = "Hello, my name is $name!",
            modifier = modifier
        )
    }
}

//This lets you preview what your composable looks like without having to build your entire app.
//If you comment it out, you lose the preview at the bottom (or left, if you left the Split view as default)
//You'll want to annotate it with "@Preview" and "@Composable"

//If showBackground is true, it will automatically add a background to what you're previewing
//Changing this actually changes nothing in the actual code
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstAppsTheme {
        Greeting("Android")
    }
}