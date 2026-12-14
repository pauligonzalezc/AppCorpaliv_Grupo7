package cl.duoc.appcorpaliv.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.ArrowRight
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowRight
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.WorkOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentComposer
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import cl.duoc.appcorpaliv.R
import cl.duoc.appcorpaliv.navigation.Screen
import cl.duoc.appcorpaliv.ui.theme.Purple40
import cl.duoc.appcorpaliv.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProblemaScreen(
    navController : NavController,
    viewModel : MainViewModel = viewModel()
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Problema")},
                navigationIcon = {
                    IconButton(onClick = {viewModel.navigateBack()})
                    { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")}
                }
            )
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            //verticalArrangement = Arrangement.Center,
            //horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Imagen
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.problema),
                    contentDescription = "Educadora y estudiante en una actividad de la Escuela Jan Van Dijk",
                    contentScale = ContentScale.Crop,
                    alignment = BiasAlignment(0f, -0.6f), // encuadra las caras
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )
            }

            // Titulo
            Text(
                text = "En 3 ideas",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )

            // Lista 1
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Purple40),
                    contentAlignment = Alignment.Center
                ) {
                    Text (
                        text = "1",
                        color = Color.White,
                        //modifier = Modifier.size(32.dp)
                    )
                }

                Text(
                    text = "La discapacidad múltiple combina dos o más condiciones, como baja visión y discapacidad intelectual.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }


            // Divider
            HorizontalDivider(
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 16.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
            )


            // Lista 2
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Purple40),
                    contentAlignment = Alignment.Center
                ) {
                    Text (
                        text = "2",
                        color = Color.White,
                        //modifier = Modifier.size(32.dp)
                    )
                }

                Text(
                    text = "Pocas empresas saben cómo adaptar un puesto de trabajo.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }


            // Divider
            HorizontalDivider(
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 16.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
            )


            // Lista 3
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Purple40),
                    contentAlignment = Alignment.Center
                ) {
                    Text (
                        text = "3",
                        color = Color.White,
                        //modifier = Modifier.size(32.dp)
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(
                        text = "Sin apoyo, la formación termina al salir de la escuela",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }


            // Divider
            HorizontalDivider(
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 16.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
            )


            Button(
                onClick = {viewModel.navigateTo(Screen.Programas)},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Ver como ayudamos")
                Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Programas",
                    //modifier = Modifier.size(ButtonDefaults.IconSize)
                )
            }
        }
    }
}