package com.example.replyapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.replyapp.model.Sport

private const val TAB_HOME = 0
private const val TAB_UPDATES = 1
private const val TAB_MESSAGES = 2
private const val TAB_INFO = 3

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportsListScreen(
    sports: List<Sport>,
    onSportCardClicked: (Sport) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedNavIndex by remember { mutableIntStateOf(TAB_HOME) }
    var isShowingProfile by remember { mutableStateOf(false) }

    val topTitle = when {
        isShowingProfile -> "PROFILE"
        selectedNavIndex == TAB_HOME -> "SPORTS"
        selectedNavIndex == TAB_UPDATES -> "UPDATES"
        selectedNavIndex == TAB_MESSAGES -> "MESSAGES"
        else -> "INFO"
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = topTitle,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {
                    IconButton(
                        onClick = { isShowingProfile = true }
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Profile",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = !isShowingProfile && selectedNavIndex == TAB_HOME,
                    onClick = {
                        isShowingProfile = false
                        selectedNavIndex = TAB_HOME
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    }
                )
                NavigationBarItem(
                    selected = !isShowingProfile && selectedNavIndex == TAB_UPDATES,
                    onClick = {
                        isShowingProfile = false
                        selectedNavIndex = TAB_UPDATES
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Updates"
                        )
                    }
                )
                NavigationBarItem(
                    selected = !isShowingProfile && selectedNavIndex == TAB_MESSAGES,
                    onClick = {
                        isShowingProfile = false
                        selectedNavIndex = TAB_MESSAGES
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Messages"
                        )
                    }
                )
                NavigationBarItem(
                    selected = !isShowingProfile && selectedNavIndex == TAB_INFO,
                    onClick = {
                        isShowingProfile = false
                        selectedNavIndex = TAB_INFO
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Info"
                        )
                    }
                )
            }
        }
    ) { innerPadding ->
        when {
            isShowingProfile -> {
                SimpleSectionScreen(
                    title = "Profile",
                    body = "User profile, account settings, and preferences will appear here.",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            selectedNavIndex == TAB_HOME -> {
                SportsList(
                    sports = sports,
                    onSportCardClicked = onSportCardClicked,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            selectedNavIndex == TAB_UPDATES -> {
                SimpleSectionScreen(
                    title = "Latest Updates",
                    body = "Check scores, rankings, and current sports news here.",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            selectedNavIndex == TAB_MESSAGES -> {
                SimpleSectionScreen(
                    title = "Messages",
                    body = "Your sports messages and notifications will appear here.",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            else -> {
                SimpleSectionScreen(
                    title = "Info",
                    body = "Profile, settings, and app information will appear here.",
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun SportsList(
    sports: List<Sport>,
    onSportCardClicked: (Sport) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(
            items = sports,
            key = { sport -> sport.id }
        ) { sport ->
            SportCard(
                sport = sport,
                onClick = { onSportCardClicked(sport) }
            )
        }
    }
}

@Composable
fun SportCard(
    sport: Sport,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFDCEFF6)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            SportAvatar(imageRes = sport.imageRes)

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = sport.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = sport.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = sport.description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun SportAvatar(imageRes: Int) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun BoxAvatar() {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0xFFB7D7E8))
    )
}

@Composable
private fun SimpleSectionScreen(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}