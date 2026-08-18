package br.edu.ifsp.scl.sc3039412.trucoscoreboardcompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3039412.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrucoScoreBoardComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TrucoScoreBoardApp()
                }
            }
        }
    }
}

@Composable
fun TrucoScoreBoardApp() {
    var scoreTeamA by remember { mutableIntStateOf(0) }
    var scoreTeamB by remember { mutableIntStateOf(0) }

    var notified11TeamA by remember { mutableStateOf(false) }
    var notified11TeamB by remember { mutableStateOf(false) }

    val context = LocalContext.current

    val isGameOver = scoreTeamA >= 12 || scoreTeamB >= 12

    fun addPointsToTeam(isTeamA: Boolean, points: Int) {
        if (isTeamA) {
            scoreTeamA += points
            if (scoreTeamA > 12) scoreTeamA = 12

            if (scoreTeamA == 11 && !notified11TeamA) {
                Toast.makeText(context, "Equipe A entrou na mão de 11!", Toast.LENGTH_SHORT).show()
                notified11TeamA = true
            }
        } else {
            scoreTeamB += points
            if (scoreTeamB > 12) scoreTeamB = 12

            if (scoreTeamB == 11 && !notified11TeamB) {
                Toast.makeText(context, "Equipe B entrou na mão de 11!", Toast.LENGTH_SHORT).show()
                notified11TeamB = true
            }
        }
    }

    fun resetGame() {
        scoreTeamA = 0
        scoreTeamB = 0
        notified11TeamA = false
        notified11TeamB = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Placar de Truco",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            TeamScoreColumn(
                teamName = "Equipe A",
                score = scoreTeamA,
                isGameOver = isGameOver,
                onAddOnePoint = { addPointsToTeam(isTeamA = true, points = 1) },
                onAddThreePoints = { addPointsToTeam(isTeamA = true, points = 3) }
            )

            TeamScoreColumn(
                teamName = "Equipe B",
                score = scoreTeamB,
                isGameOver = isGameOver,
                onAddOnePoint = { addPointsToTeam(isTeamA = false, points = 1) },
                onAddThreePoints = { addPointsToTeam(isTeamA = false, points = 3) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (isGameOver) {
            val winnerText = if (scoreTeamA >= 12) "Equipe A Venceu!" else "Equipe B Venceu!"
            Text(
                text = winnerText,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { resetGame() }) {
            Text(text = "Reiniciar Partida", fontSize = 18.sp)
        }
    }
}

@Composable
fun TeamScoreColumn(
    teamName: String,
    score: Int,
    isGameOver: Boolean,
    onAddOnePoint: () -> Unit,
    onAddThreePoints: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = teamName, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)

        Text(
            text = score.toString(),
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(
            onClick = onAddOnePoint,
            enabled = !isGameOver,
            modifier = Modifier.fillMaxWidth(0.4f).padding(bottom = 8.dp)
        ) {
            Text("+ 1 Ponto")
        }

        Button(
            onClick = onAddThreePoints,
            enabled = !isGameOver,
            modifier = Modifier.fillMaxWidth(0.4f)
        ) {
            Text("+ 3 Pontos")
        }
    }
}