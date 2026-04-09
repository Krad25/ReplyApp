package com.example.replyapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PermanentDrawer() {
    Surface(
        modifier = Modifier
            .width(200.dp)
            .fillMaxHeight(),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Navigation Drawer",
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = "Home", modifier = Modifier.padding(top = 16.dp))
            Text(text = "Updates", modifier = Modifier.padding(top = 12.dp))
            Text(text = "Messages", modifier = Modifier.padding(top = 12.dp))
            Text(text = "Info", modifier = Modifier.padding(top = 12.dp))
        }
    }
}