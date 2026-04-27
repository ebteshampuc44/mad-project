package com.example.mad

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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

@Composable
fun SignupScreen(
    onSignupSuccess: () -> Unit,
    onNavigateLogin: () -> Unit
) {
    var firstName        by remember { mutableStateOf("") }
    var lastName         by remember { mutableStateOf("") }
    var email            by remember { mutableStateOf("") }
    var password         by remember { mutableStateOf("") }
    var confirmPassword  by remember { mutableStateOf("") }
    var passwordVisible  by remember { mutableStateOf(false) }
    var confirmVisible   by remember { mutableStateOf(false) }

    var firstNameError   by remember { mutableStateOf("") }
    var lastNameError    by remember { mutableStateOf("") }
    var emailError       by remember { mutableStateOf("") }
    var passwordError    by remember { mutableStateOf("") }
    var confirmError     by remember { mutableStateOf("") }

    fun validate(): Boolean {
        var ok = true
        firstNameError  = if (firstName.isBlank())  { ok = false; "First name is required" } else ""
        lastNameError   = if (lastName.isBlank())   { ok = false; "Last name is required"  } else ""
        emailError      = if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            ok = false; "Enter a valid email"
        } else ""
        passwordError   = if (password.length < 6)  { ok = false; "Min 6 characters" } else ""
        confirmError    = if (confirmPassword != password) { ok = false; "Passwords do not match" } else ""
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
                .height(240.dp)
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
            Spacer(Modifier.height(48.dp))

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(White),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "A",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BluePrimary
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Sign Up",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = White
            )
            Text(
                text = "Create your free account",
                fontSize = 13.sp,
                color = White.copy(alpha = 0.8f)
            )

            Spacer(Modifier.height(28.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 8.dp,
                color = White
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                value = firstName,
                                onValueChange = { firstName = it; firstNameError = "" },
                                label = "First Name",
                                placeholder = "John",
                                leadingIcon = {
                                    Icon(Icons.Default.Person, null, tint = BluePrimary, modifier = Modifier.size(20.dp))
                                },
                                error = firstNameError
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                value = lastName,
                                onValueChange = { lastName = it; lastNameError = "" },
                                label = "Last Name",
                                placeholder = "Doe",
                                leadingIcon = {
                                    Icon(Icons.Default.Person, null, tint = BluePrimary, modifier = Modifier.size(20.dp))
                                },
                                error = lastNameError
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    AuthTextField(
                        value = email,
                        onValueChange = { email = it; emailError = "" },
                        label = "Email",
                        placeholder = "info@example.com",
                        leadingIcon = { Icon(Icons.Default.Email, null, tint = BluePrimary) },
                        keyboardType = KeyboardType.Email,
                        error = emailError
                    )

                    Spacer(Modifier.height(14.dp))

                    AuthTextField(
                        value = password,
                        onValueChange = { password = it; passwordError = "" },
                        label = "Password",
                        placeholder = "••••••••",
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = BluePrimary) },
                        keyboardType = KeyboardType.Password,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = null,
                                    tint = TextSecondary
                                )
                            }
                        },
                        error = passwordError
                    )

                    Spacer(Modifier.height(14.dp))

                    AuthTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it; confirmError = "" },
                        label = "Confirm Password",
                        placeholder = "••••••••",
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = BluePrimary) },
                        keyboardType = KeyboardType.Password,
                        visualTransformation = if (confirmVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { confirmVisible = !confirmVisible }) {
                                Icon(
                                    imageVector = if (confirmVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = null,
                                    tint = TextSecondary
                                )
                            }
                        },
                        error = confirmError
                    )

                    Spacer(Modifier.height(24.dp))

                    Button(
                        onClick = { if (validate()) onSignupSuccess() },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                    ) {
                        Text(
                            text = "Confirm",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HorizontalDivider(modifier = Modifier.weight(1f), color = InputBorder)
                        Text("  or  ", fontSize = 12.sp, color = TextSecondary)
                        HorizontalDivider(modifier = Modifier.weight(1f), color = InputBorder)
                    }

                    Spacer(Modifier.height(20.dp))

                    val annotated = buildAnnotatedString {
                        append("Already have an account? ")
                        withStyle(SpanStyle(color = BluePrimary, fontWeight = FontWeight.Bold)) {
                            append("Login")
                        }
                    }

                    Text(
                        text = annotated,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.clickable { onNavigateLogin() }
                    )
                }
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SignupScreenPreview() {
    MadTheme {
        SignupScreen(onSignupSuccess = {}, onNavigateLogin = {})
    }
}