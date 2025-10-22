package com.example.tallerjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tallerjetpack.ui.theme.TallerJetPackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TallerJetPackTheme {
                Pantalla()
            }
        }
    }
}

@Composable
fun TextoBienvenida(){
    Text(text ="Bienvenido a Jetpack Compose")
}

@Composable
fun TextoExplorandoModificadores(){
    Text(text = "Explorando modificadores",
        modifier = Modifier
            .background(Color.LightGray)
            .padding(24.dp),
        style = TextStyle(fontSize = 20.sp))
}

@Composable
fun LayoutColumn(){
    Column{
        Text("Nombre", modifier = Modifier.padding(8.dp) )
        Text("Edad", modifier = Modifier.padding(8.dp) )
        Text("Ciudad", modifier = Modifier.padding(8.dp) )
    }
}

@Composable
fun LayoutRow(){
    Row{
        Text("Inicio")
        Spacer(modifier = Modifier.width(16.dp) )
        Text("Perfil")
        Spacer(modifier = Modifier.width(16.dp) )
        Text("Configuración")
    }
}

@Composable
fun RecuadroBorde(){
    Text(
        text = "Texto dentro de recuadro",
        modifier = Modifier
            .border(
                width = 2.dp,
                color = Color.Blue,
                shape = RoundedCornerShape(8.dp)
            )
    )
}
@Composable
fun TextoCursiva(){
    Text(
        text = "Texto en Cursiva",
        fontStyle = FontStyle.Italic,
        fontSize = 24.sp
    )
}
@Composable
fun Imagen(){
    Image(
        painter = painterResource(id = R.drawable.image),
        contentDescription = null,
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape)
            .border(4.dp, Color.White, CircleShape),
        contentScale = ContentScale.Crop
    )
}
@Composable
fun Pantalla(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        TextoBienvenida()
        TextoExplorandoModificadores()
        LayoutColumn()
        LayoutRow()
        RecuadroBorde()
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Imagen()
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Titulo Grande",
                style = TextStyle(fontSize = 25.sp,
                    fontStyle = FontStyle.Italic)
            )
        }
    }
}

@Preview
@Composable
fun VistaPantalla(){
    TallerJetPackTheme {
        Pantalla()
    }
}