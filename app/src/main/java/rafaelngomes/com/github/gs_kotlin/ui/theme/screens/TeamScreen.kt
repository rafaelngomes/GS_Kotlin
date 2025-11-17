package rafaelngomes.com.github.gs_kotlin.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TeamScreen(onBack: () -> Unit) {

    val membros = listOf(
        "Rafael Nascimento Gomes",
        "Rafael Arcoverde Melo"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("EQUIPE", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        membros.forEach {
            Text(it, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar")
        }
    }
}
