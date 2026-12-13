package com.speakflow.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.engine.AppUpdateUiState
import com.speakflow.app.engine.UpdatePhase
import com.speakflow.app.engine.normalizeVersionName
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealPrimary

@Composable
fun AppUpdateDialog(
    state: AppUpdateUiState,
    onCheckAgain: () -> Unit,
    onDownload: () -> Unit,
    onInstall: () -> Unit,
    onDismiss: () -> Unit
) {
    val localLabel = "v${normalizeVersionName(state.localVersionName)} (build ${state.localVersionCode})"

    AlertDialog(
        onDismissRequest = {
            if (state.phase != UpdatePhase.DOWNLOADING) {
                onDismiss()
            }
        },
        icon = {
            Icon(
                imageVector = Icons.Rounded.SystemUpdate,
                contentDescription = null,
                tint = TealPrimary
            )
        },
        title = {
            Text("Cập nhật ứng dụng", fontWeight = FontWeight.Bold)
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Phiên bản hiện tại: $localLabel",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                when (state.phase) {
                    UpdatePhase.IDLE, UpdatePhase.CHECKING -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                            Text(
                                text = state.statusMessage ?: "Đang kiểm tra nhánh master...",
                                fontSize = 13.sp
                            )
                        }
                    }

                    UpdatePhase.UP_TO_DATE -> {
                        Surface(shape = RoundedCornerShape(10.dp), color = ScoreGreenBg) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ScoreGreen, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = state.statusMessage ?: "Bạn đang dùng bản mới nhất từ nhánh master.",
                                    fontSize = 13.sp,
                                    color = ScoreGreen
                                )
                            }
                        }
                    }

                    UpdatePhase.UPDATE_AVAILABLE -> {
                        val remote = state.remoteVersion
                        Surface(shape = RoundedCornerShape(10.dp), color = ScoreAmberBg) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (remote != null) {
                                        "Có bản mới: v${normalizeVersionName(remote.versionName)} (build ${remote.versionCode})"
                                    } else {
                                        state.statusMessage ?: "Có phiên bản mới trên nhánh master."
                                    },
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp,
                                    color = ScoreAmber
                                )
                                if (remote != null && remote.releaseNotesVi.isNotBlank()) {
                                    Text(
                                        text = remote.releaseNotesVi,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    UpdatePhase.DOWNLOADING -> {
                        LinearProgressIndicator(
                            progress = { state.downloadProgress },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = state.statusMessage ?: "Đang tải APK từ nhánh master...",
                            fontSize = 13.sp,
                            color = TealPrimary
                        )
                    }

                    UpdatePhase.READY_TO_INSTALL -> {
                        Surface(shape = RoundedCornerShape(10.dp), color = ScoreGreenBg) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Tải hoàn tất!",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = ScoreGreen
                                )
                                Text(
                                    text = state.statusMessage ?: "Bấm 'Cài đặt APK ngay' để nâng cấp.",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    UpdatePhase.ERROR -> {
                        Surface(shape = RoundedCornerShape(10.dp), color = ScoreRedBg) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = ScoreRed, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = state.statusMessage ?: "Không thể kiểm tra hoặc tải bản cập nhật.",
                                    fontSize = 12.sp,
                                    color = ScoreRed
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            when (state.phase) {
                UpdatePhase.UPDATE_AVAILABLE -> {
                    Button(onClick = onDownload) {
                        Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Tải cập nhật (master)")
                    }
                }
                UpdatePhase.READY_TO_INSTALL -> {
                    Button(onClick = onInstall) {
                        Text("Cài đặt APK ngay")
                    }
                }
                UpdatePhase.ERROR, UpdatePhase.UP_TO_DATE -> {
                    Button(onClick = onCheckAgain) {
                        Text("Kiểm tra lại")
                    }
                }
                else -> Unit
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (state.phase == UpdatePhase.DOWNLOADING) "Ẩn" else "Đóng")
            }
        }
    )
}
