package com.kpgroup.hideandseek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

private val Navy = Color(0xFF050D1B)
private val NavyGlow = Color(0xFF092C49)
private val Cyan = Color(0xFF35C9F4)
private val White = Color(0xFFF4F8FF)
private val Muted = Color(0xFF9EADC1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HideAndSeekApp() }
    }
}

private enum class Screen { INTRO, HOME, INSTRUCTIONS, CREATE, JOIN, LOBBY }

@Composable
private fun HideAndSeekApp() {
    var screen by remember { mutableStateOf(Screen.INTRO) }
    var playerName by remember { mutableStateOf("") }
    var roomCode by remember { mutableStateOf("") }
    var createdCode by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf(10) }
    var radius by remember { mutableStateOf(10) }
    var notice by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        delay(2600)
        screen = Screen.HOME
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            background = Navy,
            surface = Color(0xFF101D30),
            onPrimary = Navy,
            onBackground = White,
            onSurface = White
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.radialGradient(
                    colors = listOf(NavyGlow, Navy, Color(0xFF020611)),
                    radius = 1050f
                ))
        ) {
            when (screen) {
                Screen.INTRO -> IntroScreen()
                Screen.HOME -> HomeScreen(
                    onPlay = { screen = Screen.CREATE },
                    onJoin = { screen = Screen.JOIN },
                    onInstructions = { screen = Screen.INSTRUCTIONS }
                )
                Screen.INSTRUCTIONS -> SimplePage("HOW TO PLAY", onBack = { screen = Screen.HOME }) {
                    InstructionContent()
                }
                Screen.CREATE -> SimplePage("CREATE ROOM", onBack = { screen = Screen.HOME }) {
                    CreateRoomContent(
                        name = playerName,
                        onName = { playerName = it },
                        duration = duration,
                        onDuration = { duration = it },
                        radius = radius,
                        onRadius = { radius = it },
                        onCreate = {
                            if (playerName.trim().isEmpty()) {
                                notice = "Enter your player name first."
                            } else {
                                createdCode = (100000..999999).random().toString()
                                notice = "Demo room code created on this phone only."
                                screen = Screen.LOBBY
                            }
                        },
                        notice = notice
                    )
                }
                Screen.JOIN -> SimplePage("JOIN ROOM", onBack = { screen = Screen.HOME }) {
                    JoinRoomContent(
                        name = playerName,
                        onName = { playerName = it },
                        code = roomCode,
                        onCode = { roomCode = it },
                        onJoin = {
                            notice = "Online room joining is not connected yet. Firebase setup is required."
                        },
                        notice = notice
                    )
                }
                Screen.LOBBY -> SimplePage("ROOM LOBBY", onBack = { screen = Screen.HOME }) {
                    LobbyContent(
                        code = createdCode,
                        name = playerName,
                        duration = duration,
                        radius = radius,
                        onBackHome = { screen = Screen.HOME }
                    )
                }
            }
        }
    }
}

@Composable
private fun IntroScreen() {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        AnimatedVisibility(visible, enter = fadeIn(tween(1300))) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier.width(210.dp).height(2.dp)
                        .background(Brush.horizontalGradient(listOf(Color.Transparent, Cyan, Color.Transparent)))
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    "KANAIYALAL RAVJI",
                    color = Cyan,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    "GROUP OF CODERS",
                    color = White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))
                Box(
                    Modifier.width(210.dp).height(2.dp)
                        .background(Brush.horizontalGradient(listOf(Color.Transparent, Cyan, Color.Transparent)))
                )
            }
        }
    }
}

@Composable
private fun HomeScreen(
    onPlay: () -> Unit,
    onJoin: () -> Unit,
    onInstructions: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("KANAIYALAL RAVJI GROUP OF CODERS", color = Cyan, fontSize = 11.sp,
            letterSpacing = 1.6.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(30.dp))
        Text("HIDE", color = White, fontSize = 58.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
        Text("& SEEK", color = Cyan, fontSize = 48.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
        Spacer(Modifier.height(12.dp))
        Text("A REAL-WORLD MULTIPLAYER GAME", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(48.dp))
        GameButton("CREATE ROOM", onPlay, Icons.Default.Groups)
        Spacer(Modifier.height(13.dp))
        GameButton("JOIN ROOM", onJoin, Icons.Default.PlayArrow, outlined = true)
        Spacer(Modifier.height(13.dp))
        GameButton("HOW TO PLAY", onInstructions, Icons.Default.Info, outlined = true)
        Spacer(Modifier.height(34.dp))
        Text("FIND • HIDE • SURVIVE", color = Muted, fontSize = 11.sp, letterSpacing = 3.sp)
    }
}

@Composable
private fun GameButton(
    label: String,
    onClick: () -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    outlined: Boolean = false
) {
    if (outlined) {
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Icon(icon, null, tint = Cyan)
            Spacer(Modifier.width(12.dp))
            Text(label, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
        }
    } else {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(icon, null)
            Spacer(Modifier.width(12.dp))
            Text(label, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
        }
    }
}

@Composable
private fun SimplePage(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        TextButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, null)
            Spacer(Modifier.width(6.dp))
            Text("BACK")
        }
        Spacer(Modifier.height(18.dp))
        Text(title, color = Cyan, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
        Spacer(Modifier.height(22.dp))
        content()
    }
}

@Composable
private fun InstructionContent() {
    val steps = listOf(
        "1. Meet in a safe, clearly marked outdoor playing area.",
        "2. One player creates a room and shares its code.",
        "3. Friends join with their names before the host starts.",
        "4. The game randomly selects one secret seeker.",
        "5. Only the seeker is told their role. Other players see everyone as hiders.",
        "6. The seeker approaches hiders. A confirmed, sufficiently accurate GPS distance of 10 metres or less eliminates a hider.",
        "7. The game ends when all hiders are out or the timer expires."
    )
    steps.forEach {
        Text(it, color = White, fontSize = 15.sp, lineHeight = 23.sp)
        Spacer(Modifier.height(13.dp))
    }
    Text(
        "Safety: play only in a permitted, supervised area away from roads, water and traffic. Walk; do not run. GPS can be inaccurate, so distance checks need accuracy validation.",
        color = Color(0xFFFFC66D), fontSize = 13.sp, lineHeight = 20.sp
    )
}

@Composable
private fun CreateRoomContent(
    name: String, onName: (String) -> Unit,
    duration: Int, onDuration: (Int) -> Unit,
    radius: Int, onRadius: (Int) -> Unit,
    onCreate: () -> Unit, notice: String
) {
    Text("PLAYER NAME", color = Muted, fontSize = 12.sp, letterSpacing = 1.sp)
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(value = name, onValueChange = onName, modifier = Modifier.fillMaxWidth(),
        singleLine = true, placeholder = { Text("Enter your name") })
    Spacer(Modifier.height(22.dp))
    Text("GAME DURATION", color = Muted, fontSize = 12.sp, letterSpacing = 1.sp)
    Text("$duration minutes", color = Cyan, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    Slider(value = duration.toFloat(), onValueChange = { onDuration(it.toInt().coerceIn(5, 30)) },
        valueRange = 5f..30f, steps = 4)
    Spacer(Modifier.height(14.dp))
    Text("ELIMINATION DISTANCE", color = Muted, fontSize = 12.sp, letterSpacing = 1.sp)
    Text("$radius metres", color = Cyan, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    Slider(value = radius.toFloat(), onValueChange = { onRadius(it.toInt().coerceIn(5, 20)) },
        valueRange = 5f..20f, steps = 2)
    Spacer(Modifier.height(24.dp))
    GameButton("CREATE DEMO ROOM", onCreate, Icons.Default.Groups)
    if (notice.isNotBlank()) {
        Spacer(Modifier.height(14.dp))
        Text(notice, color = Color(0xFFFFC66D), fontSize = 13.sp)
    }
}

@Composable
private fun JoinRoomContent(
    name: String, onName: (String) -> Unit,
    code: String, onCode: (String) -> Unit,
    onJoin: () -> Unit, notice: String
) {
    Text("PLAYER NAME", color = Muted, fontSize = 12.sp)
    OutlinedTextField(value = name, onValueChange = onName, modifier = Modifier.fillMaxWidth(),
        singleLine = true, placeholder = { Text("Enter your name") })
    Spacer(Modifier.height(18.dp))
    Text("ROOM CODE", color = Muted, fontSize = 12.sp)
    OutlinedTextField(value = code, onValueChange = { onCode(it.filter(Char::isDigit).take(6)) },
        modifier = Modifier.fillMaxWidth(), singleLine = true, placeholder = { Text("6-digit code") })
    Spacer(Modifier.height(24.dp))
    GameButton("JOIN ROOM", onJoin, Icons.Default.PlayArrow)
    if (notice.isNotBlank()) {
        Spacer(Modifier.height(14.dp))
        Text(notice, color = Color(0xFFFFC66D), fontSize = 13.sp)
    }
}

@Composable
private fun LobbyContent(code: String, name: String, duration: Int, radius: Int, onBackHome: () -> Unit) {
    Text("ROOM CODE", color = Muted, fontSize = 12.sp, letterSpacing = 1.sp)
    Text(code, color = Cyan, fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 5.sp)
    Spacer(Modifier.height(14.dp))
    Text("Host: $name", color = White, fontSize = 16.sp)
    Text("Duration: $duration minutes", color = White, fontSize = 16.sp)
    Text("Elimination distance: $radius metres", color = White, fontSize = 16.sp)
    Spacer(Modifier.height(20.dp))
    Text(
        "This is the first UI prototype. The room code is generated locally and is not visible to other phones yet. Firebase multiplayer, secure secret roles, GPS map and automatic elimination will be added in the next development stage.",
        color = Color(0xFFFFC66D), fontSize = 14.sp, lineHeight = 21.sp
    )
    Spacer(Modifier.height(24.dp))
    GameButton("BACK TO HOME", onBackHome, Icons.Default.ArrowBack, outlined = true)
}
