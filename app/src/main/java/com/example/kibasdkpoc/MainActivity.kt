package com.example.kibasdkpoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.kibasdkpoc.theme.KibaSdkPocTheme
import com.greencopper.leapmobile.sdk.LeapMobileSDK
import com.greencopper.leapmobile.sdk.ui.Content

enum class ScreenState {
    MAIN, SDK
}

class MainActivity : ComponentActivity() {

    companion object {
        val state = mutableStateOf(ScreenState.MAIN)
        val deeplink = mutableStateOf<String?>(null)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        intent.data?.let {
            deeplink.value = it.toString()
            state.value = ScreenState.SDK
        }
        setContent {
            KibaSdkPocTheme {
                Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        when (state.value) {
                            ScreenState.MAIN -> MainScreen()
                            ScreenState.SDK -> LeapMobileSDK.Content(
                                onBack = {
                                    state.value = ScreenState.MAIN
                                    deeplink.value = null
                                },
                                showBackButton = true,
                                deeplink = deeplink.value
                                    ?.replace(
                                        getString(R.string.demo_deeplink_scheme),
                                        getString(R.string.deeplink_scheme)
                                    )
                                    ?.toUri(),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        val deeplinkScheme = stringResource(R.string.demo_deeplink_scheme)
        SimpleButton(buttonText = "Start Compose SDK with deeplink") {
            MainActivity.deeplink.value = "$deeplinkScheme://activityImageList"
            MainActivity.state.value = ScreenState.SDK
        }

        SimpleButton(buttonText = "Start Compose SDK") {
            MainActivity.state.value = ScreenState.SDK
        }
    }
}

@Composable
private fun SimpleButton(
    modifier: Modifier = Modifier,
    buttonText: String,
    onClick: () -> Unit,
) {
    Button(
        modifier = modifier
            .padding(horizontal = 4.dp)
            .fillMaxWidth(),
        onClick = onClick
    ) {
        Text(
            text = buttonText
        )
    }
}
