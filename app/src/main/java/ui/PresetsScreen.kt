package sbgplay.binaural.`in`.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import sbgplay.binaural.`in`.MainUiState
import sbgplay.binaural.`in`.R
import sbgplay.binaural.`in`.RecentFile

@Composable
fun PresetsScreen(
    uiState: MainUiState,
    onOpenFile: () -> Unit,
    onRecentFileClicked: (RecentFile) -> Unit,
    onToggleRecentExpanded: () -> Unit,
    onToggleSelectRecent: (String) -> Unit,
    onSelectAllRecents: () -> Unit,
    onSelectNoneRecents: () -> Unit,
    onDeleteSelectedRecents: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. TOP: Import Button
        item {
            OutlinedButton(
                onClick = onOpenFile,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📂 Import .sbg / .txt File")
            }
        }

        // 2. TOP SUB-SECTION: Recent Files Toggle & Quick Access List
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onToggleRecentExpanded() }
                    ) {
                        Text(
                            text = "🕒 Recent Files (${uiState.recentFiles.size})",
                            style = MaterialTheme.typography.titleMedium
                        )
                        IconButton(onClick = onToggleRecentExpanded) {
                            Icon(
                                imageVector = if (uiState.isRecentFilesExpanded)
                                    Icons.Default.KeyboardArrowUp
                                else
                                    Icons.Default.KeyboardArrowDown,
                                contentDescription = "Toggle Recent Files"
                            )
                        }
                    }

                    if (uiState.isRecentFilesExpanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        if (uiState.recentFiles.isEmpty()) {
                            Text(
                                text = "No recent files opened yet.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            // Toolbar for Select All / Select None / Delete Selected
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    TextButton(onClick = onSelectAllRecents) {
                                        Text("All")
                                    }
                                    TextButton(onClick = onSelectNoneRecents) {
                                        Text("None")
                                    }
                                }
                                val selectedCount = uiState.selectedRecentUris.size
                                Button(
                                    onClick = onDeleteSelectedRecents,
                                    enabled = selectedCount > 0,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.error,
                                        contentColor = MaterialTheme.colorScheme.onError
                                    )
                                ) {
                                    Text(if (selectedCount > 0) "Delete ($selectedCount)" else "Delete")
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                uiState.recentFiles.forEach { recent ->
                                    val isSelected = uiState.selectedRecentUris.contains(recent.uriString)
                                    Card(
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.surface
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Checkbox(
                                                checked = isSelected,
                                                onCheckedChange = { onToggleSelectRecent(recent.uriString) }
                                            )
                                            Text(
                                                text = "🎵 ${recent.title}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .clickable { onRecentFileClicked(recent) }
                                                    .padding(vertical = 8.dp, horizontal = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. MIDDLE/BOTTOM: Brief About Info Card
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.mipmap.ic_launcher),
                            contentDescription = "App Icon",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "About Binaural Player",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "• Real-time DSP synthesis engine by SBaGen (Jim Peters)\n" +
                               "• Modernized Android & AudioTrack integration (Nicolas George)\n" +
                               "• Clean Jetpack Compose Material 3 UI by Johnson Dcunha & AI Assistant\n" +
                               "• Released under GNU GPL v2",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}
