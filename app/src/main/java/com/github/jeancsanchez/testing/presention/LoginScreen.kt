package com.github.jeancsanchez.testing.presention

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun LoginScreen(
    paddingValues: PaddingValues,
    viewModel: LoginViewModel,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .padding(top = 16.dp)
            .padding(paddingValues)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        var loginValue by remember {
            mutableStateOf("")
        }
        var passwordValue by remember {
            mutableStateOf("")
        }

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = loginValue,
            label = { Text("Username") },
            keyboardActions = KeyboardActions(
                onDone = {
                    loginValue = loginValue.trim()
                }
            ),
            onValueChange = { newText ->
                loginValue = newText
            },
        )

        TextField(
            modifier = Modifier
                .padding(top = 8.dp)
                .fillMaxWidth(),
            value = passwordValue,
            label = { Text("Password") },
            keyboardActions = KeyboardActions(
                onDone = {
                    passwordValue = passwordValue.trim()
                }
            ),
            onValueChange = { newText ->
                passwordValue = newText
            },
        )

        Button(
            modifier = Modifier.padding(top = 24.dp),
            onClick = {
                if (viewModel.validateLogin(loginValue, passwordValue)) {
                    navController.navigate("welcome")
                }
            }
        ) {
            Text("Login")
        }
    }
}

@Preview
@Composable
private fun LoginScreenPreview() {
    LoginScreen(
        paddingValues = PaddingValues(24.dp),
        viewModel = viewModel<LoginViewModel>(),
        navController = rememberNavController()
    )
}