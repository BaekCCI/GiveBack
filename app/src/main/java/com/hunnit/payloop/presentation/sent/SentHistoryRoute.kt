package com.hunnit.payloop.presentation.sent

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

@Composable
fun SentHistoryRoute() {
    SentHistoryScreen()
}

@Composable
fun SentHistoryScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = "보낸 기록 화면")
    }
}

@Preview(showBackground = true)
@Composable
private fun SentHistoryScreenPreview() {
    PayLoopTheme {
        SentHistoryScreen()
    }
}
