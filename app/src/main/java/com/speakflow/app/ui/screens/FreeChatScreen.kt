package com.speakflow.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.ui.components.MicControlPanel
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel

@Composable
fun FreeChatScreen(viewModel: SpeakFlowViewModel) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val isListening by viewModel.speechEngine.isListening.collectAsState()
    val isProcessing by viewModel.speechEngine.isProcessing.collectAsState()
    val amplitude by viewModel.speechEngine.amplitude.collectAsState()
    val partialText by viewModel.speechEngine.partialText.collectAsState()
    val speechError by viewModel.speechEngine.errorMessage.collectAsState()
    val activeEngine by viewModel.roleplayEngine.activeModeLabel.collectAsState()

    var hasMicPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasMicPermission = granted
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(color = Color.White, shadowElevation = 2.dp) {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Hội thoại tự do không giới hạn", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "Engine: $activeEngine",
                            fontSize = 11.sp,
                            color = TealPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    IconButton(onClick = { viewModel.resetFreeChat() }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Bắt đầu lại")
                    }
                }

                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.freeChatPersonas, key = { it.id }) { persona ->
                        FilterChip(
                            selected = uiState.selectedPersona.id == persona.id,
                            onClick = { viewModel.selectFreeChatPersona(persona) },
                            label = {
                                Text("${persona.domainLabelVi} · ${persona.name.substringBefore(" (")}", fontSize = 12.sp)
                            }
                        )
                    }
                }
            }
        }

        if (speechError != null) {
            Surface(
                color = ScoreRedBg,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = speechError.orEmpty(),
                    color = ScoreRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(uiState.freeChatMessages, key = { it.id }) { msg ->
                FreeChatBubble(
                    message = msg,
                    onSpeak = { viewModel.speakText(it, slow = false) }
                )
            }
            if (uiState.isFreeChatThinking) {
                item {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    Text("AI Partner đang phản hồi & gợi ý cách nói tự nhiên...", fontSize = 12.sp, color = TealPrimary)
                }
            }
        }

        Surface(shadowElevation = 8.dp, color = Color.White) {
            MicControlPanel(
                isListening = isListening,
                isProcessing = isProcessing,
                amplitude = amplitude,
                partialText = partialText,
                hintLabel = "Nhấn micro để nói tự do với ${uiState.selectedPersona.name}",
                onToggleMic = {
                    if (hasMicPermission) viewModel.toggleFreeChatMic()
                    else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                },
                modifier = Modifier.padding(vertical = 14.dp, horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun FreeChatBubble(
    message: RoleplayMessage,
    onSpeak: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            color = if (message.isUser) TealPrimary else Color.White,
            border = if (message.isUser) null else BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = message.text,
                        color = if (message.isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    if (!message.isUser) {
                        IconButton(onClick = { onSpeak(message.text) }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe lại", tint = TealPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
                if (!message.translationVi.isNullOrBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(message.translationVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        if (message.isUser && (!message.naturalRewrite.isNullOrBlank() || !message.coachingNoteVi.isNullOrBlank())) {
            Spacer(Modifier.height(6.dp))
            Card(
                modifier = Modifier.fillMaxWidth(0.92f),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    if (message.pronunciationScore != null) {
                        Text(
                            text = "Độ trôi chảy & rõ ràng: ${message.pronunciationScore}/100",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary
                        )
                    }
                    if (!message.naturalRewrite.isNullOrBlank()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✨ Cách nói bản xứ: \"${message.naturalRewrite}\"",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { onSpeak(message.naturalRewrite) }, modifier = Modifier.size(26.dp)) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe mẫu", tint = TealPrimary, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    if (!message.coachingNoteVi.isNullOrBlank()) {
                        Text(
                            text = "📝 ${message.coachingNoteVi}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
