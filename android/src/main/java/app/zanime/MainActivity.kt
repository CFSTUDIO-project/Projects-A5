package app.zanime

import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

private val Ink = Color(0xFF09090D)
private val Violet = Color(0xFFA18AFF)
private val Muted = Color(0xFFAAA6B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ZanimeApp(::hasValidatedInternet) }
    }
    private fun hasValidatedInternet(): Boolean {
        val cm = getSystemService(ConnectivityManager::class.java)
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}

private enum class State { INTRO, CHECKING, READY, OFFLINE, NOT_CONFIGURED, TIMEOUT, SERVER, AUTH, FORBIDDEN, MISSING, ERROR }

@Composable
private fun ZanimeApp(hasInternet: () -> Boolean) {
    var state by remember { mutableStateOf(State.INTRO) }
    var message by remember { mutableStateOf("") }
    var retry by remember { mutableIntStateOf(0) }

    suspend fun checkBackend() {
        state = State.CHECKING
        if (!hasInternet()) { state = State.OFFLINE; message = "Your device has no validated internet connection."; return }
        val endpoint = BuildConfig.BACKEND_HEALTH_URL
        if (endpoint.isBlank()) { state = State.NOT_CONFIGURED; message = "This build has no configured Zanime backend endpoint."; return }
        val result = withContext(Dispatchers.IO) {
            try {
                val c = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"; connectTimeout = 7000; readTimeout = 7000
                    setRequestProperty("Accept", "application/json")
                }
                val code = c.responseCode
                c.disconnect()
                when (code) {
                    in 200..299 -> State.READY
                    401 -> State.AUTH
                    403 -> State.FORBIDDEN
                    404 -> State.MISSING
                    503 -> State.SERVER
                    in 500..599 -> State.SERVER
                    else -> State.ERROR
                }
            } catch (_: java.net.SocketTimeoutException) { State.TIMEOUT }
              catch (_: java.net.UnknownHostException) { State.OFFLINE }
              catch (_: Exception) { State.ERROR }
        }
        state = result
        message = when (result) {
            State.READY -> "Zanime backend health check passed."
            State.AUTH -> "The configured health endpoint requires authentication."
            State.FORBIDDEN -> "The service denied this request."
            State.MISSING -> "The configured endpoint genuinely returned HTTP 404."
            State.SERVER -> "Zanime's backend is temporarily unavailable."
            State.TIMEOUT -> "The server did not respond within 7 seconds."
            State.OFFLINE -> "Could not reach the internet. Check Wi-Fi or mobile data."
            else -> "An unexpected response occurred. Please retry."
        }
    }

    LaunchedEffect(Unit) { delay(180); checkBackend() }
    LaunchedEffect(retry) { if (retry > 0) checkBackend() }

    MaterialTheme(colorScheme = darkColorScheme(background = Ink, surface = Color(0xFF171620), primary = Violet)) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            AnimatedContent(state, label = "startup") { current ->
                when (current) {
                    State.INTRO, State.CHECKING -> Intro(current == State.CHECKING)
                    State.READY -> Column(Modifier.fillMaxSize().padding(28.dp), verticalArrangement = Arrangement.Center) {
                        Text("Zanime", color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold)
                        Text("Your world. One place.", color = Muted)
                        Spacer(Modifier.height(24.dp))
                        Text("SERVICE CONNECTED", color = Violet, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("The backend probe passed. Account and discovery features are not enabled in this foundation build.", color = Muted)
                    }
                    else -> ErrorState(current, message) { retry++ }
                }
            }
        }
    }
}

@Composable
private fun Intro(checking: Boolean) {
    var show by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { show = true }
    val scale by animateFloatAsState(if (show) 1f else .72f, tween(760), label = "logo-scale")
    val fade by animateFloatAsState(if (show) 1f else 0f, tween(620), label = "logo-fade")
    Column(Modifier.fillMaxSize().background(Ink), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Z", color = Violet, fontSize = 96.sp, fontWeight = FontWeight.Black, modifier = Modifier.scale(scale).alpha(fade))
        Text("anime", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 5.sp)
        Spacer(Modifier.height(28.dp))
        Text(if (checking) "CONNECTING TO ZANIME" else "YOUR WORLD OF ANIME", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
    }
}

@Composable
private fun ErrorState(state: State, message: String, onRetry: () -> Unit) {
    val title = when (state) {
        State.OFFLINE -> "NO INTERNET CONNECTION"
        State.NOT_CONFIGURED -> "BACKEND NOT CONFIGURED"
        State.TIMEOUT -> "CONNECTION TIMED OUT"
        State.SERVER -> "SERVICE UNAVAILABLE"
        State.AUTH -> "AUTHENTICATION REQUIRED"
        State.FORBIDDEN -> "ACCESS FORBIDDEN"
        State.MISSING -> "ENDPOINT NOT FOUND"
        else -> "NETWORK ERROR"
    }
    Column(Modifier.fillMaxSize().padding(horizontal = 28.dp), verticalArrangement = Arrangement.Center) {
        Text("Z", color = Violet, fontSize = 38.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(40.dp))
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(Modifier.height(12.dp))
        Text(message, color = Muted, fontSize = 14.sp, lineHeight = 22.sp)
        Spacer(Modifier.height(28.dp))
        Button(onClick = onRetry, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(14.dp)) { Text("Retry connection") }
        Spacer(Modifier.height(14.dp))
        Text("STATUS  •  " + state.name.replace('_', ' '), color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
    }
}
