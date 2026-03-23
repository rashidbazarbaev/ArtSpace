package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ArtSpaceApp() {
    ImageAndAuthor(modifier = Modifier.fillMaxSize())
}

@Composable
fun ImageAndAuthor(

    modifier: Modifier = Modifier
) {
    var page by remember { mutableIntStateOf(1) }
    val imagePainter: Painter
    val imageDesc: String
    val artworkTitle: String
    val artworkArtist: String

    when (page) {
        1 -> {
            imagePainter = painterResource(R.drawable.mishki)
            imageDesc = stringResource(R.string.desc_shishkin)
            artworkTitle = stringResource(R.string.shishkin_picture)
            artworkArtist = stringResource(R.string.shishkin)
        }

        2 -> {
            imagePainter = painterResource(R.drawable.italy)
            imageDesc = stringResource(R.string.desc_brylov)
            artworkTitle = stringResource(R.string.brylov_picture)
            artworkArtist = stringResource(R.string.brylov)
        }

        3 -> {
            imagePainter = painterResource(R.drawable.time)
            imageDesc = stringResource(R.string.desc_dali)
            artworkTitle = stringResource(R.string.dali_picture)
            artworkArtist = stringResource(R.string.dali)
        }

        else -> {
            imagePainter = painterResource(R.drawable.portret)
            imageDesc = stringResource(R.string.desc_borov)
            artworkTitle = stringResource(R.string.borov_picture)
            artworkArtist = stringResource(R.string.borov)
        }

    }

    Box {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize()
            ) {
                Surface(shadowElevation = 4.dp, color = Color.White) {
                    Image(
                        painter = imagePainter,
                        contentDescription = imageDesc,
                        modifier = Modifier
                            .padding(24.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Column(modifier = Modifier
                    .background(color = Color(0xFFebe1f0))
                    .padding(16.dp)) {

                    Text(
                        text = artworkTitle,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Start
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = artworkArtist, textAlign = TextAlign.Start
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 32.dp)
        ) {
            Button(
                onClick = { if (page > 1) page-- },
                modifier = Modifier.size(width = 120.dp, height = 40.dp)
            ) {
                Text("Previous")
            }
            Button(
                onClick = { if (page < 4) page++ },
                modifier = Modifier.size(width = 120.dp, height = 40.dp)
            ) {
                Text("Next")
            }
        }
    }
}
