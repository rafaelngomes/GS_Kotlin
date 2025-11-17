package rafaelngomes.com.github.gs_kotlin.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuScreen(onImc: () -> Unit, onTeam: () -> Unit, onLogout: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("MENU", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        Button(onClick = onImc, modifier = Modifier.fillMaxWidth()) {
            Text("Cálculo de IMC")
        }

        Spacer(Modifier.height(12.dp))

        Button(onClick = onTeam, modifier = Modifier.fillMaxWidth()) {
            Text("Equipe")
        }

        Spacer(Modifier.height(12.dp))

        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
            Text("Voltar (Logout)")
        }
    }
}
