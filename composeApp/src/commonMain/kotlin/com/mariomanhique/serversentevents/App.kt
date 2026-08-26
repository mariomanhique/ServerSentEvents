package com.mariomanhique.serversentevents

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import serversentevents.composeapp.generated.resources.Res
import serversentevents.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App(
    viewModel: MainViewModel = MainViewModel()
) {

    val uiState = viewModel.uiState.collectAsState().value

    MaterialTheme {

        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            LazyColumn(
            ) {
                items(
                    items = uiState,
                    key = { note -> note?.id ?: 0 }
                ){
                    if (it != null) {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = it.title
                        )
                    }
                }
            }
        }
    }
}