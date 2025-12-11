package com.example.firstapps

//You can automatically clean up and alphabetize all your imports by going to Help --> Type in Optimize --> Optimize Imports
import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstapps.ui.theme.FirstAppsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstAppsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Da Boss",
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

//Every composable should have an optional parameter of Modifier. This should be the first optional parameter
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    //The "Box" container will surround whatever text is in it with a "Surface". A surface is a container that represents a section of UI where you can alter the appearance, such as the background color or border
    //Surface (with some imports) will let you change the background color of your text
    Surface(color = Color.Cyan) {
        Text(
            text = "Hello, my name is $name!",
            //Adding ".padding()" to modifier (modifier = modifier was already there), and then passing "24.dp" as an argument to padding(), padded the area arond the "Hello, my name is"
            modifier = modifier.padding(24.dp)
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
        Greeting("Da Boss")
    }
}