package com.example.notestaker.ui.theme.screen.Authentication

import android.app.Application
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notestaker.R

@Composable
fun Signup(
    onSignInClicked: () -> Unit,
    onSignUpSuccess: () -> Unit,
    signupViewModel: SignupViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(
            LocalContext.current.applicationContext as Application
        )
    )
){
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val context = LocalContext.current
    val uiState = signupViewModel.signupUiState

    LaunchedEffect(key1 = uiState){
        when(uiState){
            is SignupState.Success -> {
                Toast.makeText(context,"Account created successfully",Toast.LENGTH_SHORT).show()
                onSignUpSuccess()
            }
            is SignupState.Error -> {
                Toast.makeText(context,uiState.message, Toast.LENGTH_LONG).show()
                signupViewModel.resetState()
            }
            else -> Unit
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Lets Register",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            ),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "Create your account and start your journey",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
            ),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(30.dp))


        BottomLineTextField(placeholder = "Name", value = name, onValueChange = {name = it})
        BottomLineTextField(placeholder = "Email", value = email, onValueChange = {email = it})
        BottomLineTextField(placeholder = "Password", value = password, onValueChange = {password = it})

        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = { signupViewModel.signup(email, password, name) },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            enabled = uiState !is SignupState.Loading
        ) {
            if(uiState is SignupState.Loading){
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }else {
                Text("Sign Up", color = Color.White, fontSize = 16.sp)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Already have an account?", color = Color.Gray)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Login",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onSignInClicked() },
                textAlign = TextAlign.Center

            )
        }
    }
}