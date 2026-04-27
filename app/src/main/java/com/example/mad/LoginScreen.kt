package com.example.mad

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mad.ui.theme.MadTheme

val BluePrimary   = Color(0xFF1A56DB)
val TextPrimary   = Color(0xFF111827)
val TextSecondary = Color(0xFF6B7280)
val InputBorder   = Color(0xFFD1D5DB)
val White         = Color(0xFFFFFFFF)
val ErrorRed      = Color(0xFFEF4444)

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateSignup: () -> Unit
) {
    var email           by remember { mutableStateOf("") }
    var password        by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var emailError      by remember { mutableStateOf("") }
    var passwordError   by remember { mutableStateOf("") }

    fun validate(): Boolean {
        var ok = true
        emailError    = if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            ok = false; "Enter a valid email address"
        } else ""
        passwordError = if (password.length < 6) {
            ok = false; "Password must be at least 6 characters"
        } else ""
        return ok
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F5FF))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1A56DB), Color(0xFF3B82F6))
                    ),
                    shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(56.dp))

            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(White),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "A",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BluePrimary
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Arreglad",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = White
            )
            Text(
                text = "Your local service partner",
                fontSize = 13.sp,
                color = White.copy(alpha = 0.8f)
            )

            Spacer(Modifier.height(36.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 8.dp,
                color = White
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Welcome back!",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Sign in to continue",
                        fontSize = 13.sp,
                        color = TextSecondary
                    )

                    Spacer(Modifier.height(28.dp))

                    AuthTextField(
                        value = email,
                        onValueChange = { email = it; emailError = "" },
                        label = "Email address",
                        placeholder = "info@example.com",
                        leadingIcon = { Icon(Icons.Default.Email, null, tint = BluePrimary) },
                        keyboardType = KeyboardType.Email,
                        error = emailError
                    )

                    Spacer(Modifier.height(16.dp))

                    AuthTextField(
                        value = password,
                        onValueChange = { password = it; passwordError = "" },
                        label = "Password",
                        placeholder = "••••••••",
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = BluePrimary) },
                        keyboardType = KeyboardType.Password,
                        visualTransformation = if (passwordVisible) VisualTransformation.None
                        else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.VisibilityOff
                                    else Icons.Default.Visibility,
                                    contentDescription = "Toggle password",
                                    tint = TextSecondary
                                )
                            }
                        },
                        error = passwordError
                    )

                    Spacer(Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        Text(
                            text = "Forgot your password?",
                            fontSize = 12.sp,
                            color = BluePrimary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { }
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    Button(
                        onClick  = { if (validate()) onLoginSuccess() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape    = RoundedCornerShape(14.dp),
                        colors   = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                    ) {
                        Text(
                            text       = "Login",
                            fontSize   = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color      = White
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HorizontalDivider(modifier = Modifier.weight(1f), color = InputBorder)
                        Text(
                            text     = "  or  ",
                            fontSize = 12.sp,
                            color    = TextSecondary
                        )
                        HorizontalDivider(modifier = Modifier.weight(1f), color = InputBorder)
                    }

                    Spacer(Modifier.height(20.dp))

                    val annotated = buildAnnotatedString {
                        append("Don't have an account? ")
                        withStyle(SpanStyle(color = BluePrimary, fontWeight = FontWeight.Bold)) {
                            append("Register here")
                        }
                    }
                    Text(
                        text = annotated,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.clickable { onNavigateSignup() }
                    )
                }
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    error: String = ""
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(label, fontSize = 13.sp) },
            placeholder = { Text(placeholder, color = TextSecondary) },
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            singleLine = true,
            isError = error.isNotEmpty(),
            visualTransformation = visualTransformation,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BluePrimary,
                unfocusedBorderColor = InputBorder,
                focusedLabelColor = BluePrimary,
                cursorColor = BluePrimary
            )
        )
        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = ErrorRed,
                fontSize = 11.sp,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    MadTheme {
        LoginScreen(onLoginSuccess = {}, onNavigateSignup = {})
    }
}