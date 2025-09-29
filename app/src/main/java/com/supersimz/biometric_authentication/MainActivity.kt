package com.supersimz.biometric_authentication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.supersimz.biometric_authentication.auth.BiometricAuth
import com.supersimz.biometric_authentication.ui.theme.BiometricauthenticationTheme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
class MainActivity : FragmentActivity() {
    @SuppressLint("ContextCastToActivity")

    override fun onCreate(savedInstanceState: Bundle?) {
        val biometricAuth = BiometricAuth(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiometricauthenticationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var message by remember { mutableStateOf("") }
                    val activity = LocalContext.current as FragmentActivity
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        TextButton(onClick = {
                            biometricAuth.promptBiometricAuthentication(
                                title = "Biometric Authentication",
                                subtitle = "Authenticate to continue",
                                negativeButtonText = "Cancel",
                                fragmentActivity = activity,
                                onSuccess = {
                                    message = "Authentication successful"
                                },
                                onFailure = {
                                    message = "Authentication failed"
                                },
                                onError = { statusCode, errorMessage ->
                                    message = "Error: $errorMessage"
                                },
                            )
                        }) {
                            Text(text = "Login with FaceID or Fingerprint")
                        }
                        Spacer(modifier = Modifier.padding(16.dp))
                        Text(text = message)
                    }
                }
            }
        }
    }
}
