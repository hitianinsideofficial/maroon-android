package com.hitianinside.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.hitianinside.app.R
import com.hitianinside.app.data.model.ClubDomain
import com.hitianinside.app.data.model.HierarchyLevel
import com.hitianinside.app.ui.AuthUiState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    authState: AuthUiState,
    onSignIn: (String, String, Boolean) -> Unit,
    onRegister: (String, String, String, ClubDomain, HierarchyLevel) -> Unit,
    onGoogleSignInToken: (String, Boolean) -> Unit,
    onGoogleError: (String) -> Unit,
    onClearError: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isRegisterMode by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberDevice by remember { mutableStateOf(true) }
    var selectedDomain by remember { mutableStateOf(ClubDomain.PHOTOGRAPHY) }
    var selectedHierarchy by remember { mutableStateOf(HierarchyLevel.MEMBER) }
    var domainExpanded by remember { mutableStateOf(false) }
    var hierarchyExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.club_logo),
                contentDescription = "Maroon Club Logo",
                modifier = Modifier.size(72.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Maroon",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Somewhere between Better and the Best!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (isRegisterMode) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it; onClearError() },
                label = { Text("Full Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; onClearError() },
            label = { Text("Club Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it; onClearError() },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (isRegisterMode) {
            Spacer(modifier = Modifier.height(12.dp))
            ExposedDropdownMenuBox(
                expanded = domainExpanded,
                onExpandedChange = { domainExpanded = !domainExpanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedDomain.displayName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Domain / Team") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = domainExpanded) },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = domainExpanded,
                    onDismissRequest = { domainExpanded = false }
                ) {
                    ClubDomain.entries.forEach { domain ->
                        DropdownMenuItem(
                            text = { Text(domain.displayName) },
                            onClick = {
                                selectedDomain = domain
                                domainExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            ExposedDropdownMenuBox(
                expanded = hierarchyExpanded,
                onExpandedChange = { hierarchyExpanded = !hierarchyExpanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedHierarchy.displayName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Hierarchy Level") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = hierarchyExpanded) },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = hierarchyExpanded,
                    onDismissRequest = { hierarchyExpanded = false }
                ) {
                    HierarchyLevel.entries.forEach { level ->
                        DropdownMenuItem(
                            text = { Text(level.displayName) },
                            onClick = {
                                selectedHierarchy = level
                                hierarchyExpanded = false
                            }
                        )
                    }
                }
            }
        }

        if (!isRegisterMode) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = rememberDevice,
                    onCheckedChange = { rememberDevice = it }
                )
                Text(
                    text = "Remember this device",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (authState.errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = authState.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (authState.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    if (isRegisterMode) {
                        onRegister(name, email, password, selectedDomain, selectedHierarchy)
                    } else {
                        onSignIn(email, password, rememberDevice)
                    }
                },
                enabled = email.isNotBlank() && password.length >= 6 && (!isRegisterMode || name.isNotBlank()),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(if (isRegisterMode) "Register Internal Account" else "Sign In")
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFEAE0DC))
                Text(
                    text = "  OR  ",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFEAE0DC))
            }
            Spacer(modifier = Modifier.height(14.dp))

            OutlinedButton(
                onClick = {
                    onClearError()
                    val webClientIdRes = context.resources.getIdentifier(
                        "default_web_client_id",
                        "string",
                        context.packageName
                    )
                    if (webClientIdRes == 0) {
                        onGoogleError("Enable Google Sign-In in Firebase Console and update google-services.json.")
                        return@OutlinedButton
                    }
                    val webClientId = context.getString(webClientIdRes)
                    scope.launch {
                        runCatching {
                            val credentialManager = CredentialManager.create(context)
                            val googleIdOption = GetGoogleIdOption.Builder()
                                .setFilterByAuthorizedAccounts(false)
                                .setServerClientId(webClientId)
                                .build()
                            val request = GetCredentialRequest.Builder()
                                .addCredentialOption(googleIdOption)
                                .build()
                            val result = credentialManager.getCredential(context, request)
                            val credential = result.credential
                            if (credential is CustomCredential &&
                                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                            ) {
                                val googleCred = GoogleIdTokenCredential.createFrom(credential.data)
                                onGoogleSignInToken(googleCred.idToken, rememberDevice)
                            } else {
                                onGoogleError("Unexpected credential type.")
                            }
                        }.onFailure { err ->
                            onGoogleError(err.localizedMessage ?: "Google Sign-In cancelled or failed.")
                        }
                    }
                },
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Continue with Google", fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = {
                isRegisterMode = !isRegisterMode
                onClearError()
            }) {
                Text(
                    if (isRegisterMode) "Already have an account? Sign In"
                    else "New club member? Register here"
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompleteGoogleProfileScreen(
    authState: AuthUiState,
    onCompleteProfile: (String, ClubDomain, HierarchyLevel) -> Unit,
    onCancelSignOut: () -> Unit
) {
    var name by remember { mutableStateOf(authState.googleDefaultName) }
    var selectedDomain by remember { mutableStateOf(ClubDomain.PHOTOGRAPHY) }
    var selectedHierarchy by remember { mutableStateOf(HierarchyLevel.MEMBER) }
    var domainExpanded by remember { mutableStateOf(false) }
    var hierarchyExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Complete Club Profile",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Select your domain and hierarchy to join Maroon.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = domainExpanded,
            onExpandedChange = { domainExpanded = !domainExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = selectedDomain.displayName,
                onValueChange = {},
                readOnly = true,
                label = { Text("Domain / Team") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = domainExpanded) },
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = domainExpanded,
                onDismissRequest = { domainExpanded = false }
            ) {
                ClubDomain.entries.forEach { domain ->
                    DropdownMenuItem(
                        text = { Text(domain.displayName) },
                        onClick = {
                            selectedDomain = domain
                            domainExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        ExposedDropdownMenuBox(
            expanded = hierarchyExpanded,
            onExpandedChange = { hierarchyExpanded = !hierarchyExpanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = selectedHierarchy.displayName,
                onValueChange = {},
                readOnly = true,
                label = { Text("Member Hierarchy") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = hierarchyExpanded) },
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = hierarchyExpanded,
                onDismissRequest = { hierarchyExpanded = false }
            ) {
                HierarchyLevel.entries.forEach { level ->
                    DropdownMenuItem(
                        text = { Text(level.displayName) },
                        onClick = {
                            selectedHierarchy = level
                            hierarchyExpanded = false
                        }
                    )
                }
            }
        }

        if (authState.errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = authState.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        if (authState.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { onCompleteProfile(name, selectedDomain, selectedHierarchy) },
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Join Club")
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = onCancelSignOut) {
                Text("Use another account")
            }
        }
    }
}
