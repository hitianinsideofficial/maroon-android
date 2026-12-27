package com.hitianinside.app.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.WorkOutline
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.hitianinside.app.R
import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.HierarchyLevel
import com.hitianinside.app.domain.model.LeadPosition
import com.hitianinside.app.ui.AuthUiState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    authState: AuthUiState,
    onSignIn: (String, String, Boolean) -> Unit,
    onRegister: (String, String, String, ClubDomain, HierarchyLevel, LeadPosition?) -> Unit,
    onGoogleSignInToken: (String, Boolean) -> Unit,
    onGoogleError: (String) -> Unit,
    onClearError: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showEmailForm by remember { mutableStateOf(false) }
    var isRegisterMode by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberDevice by remember { mutableStateOf(true) }
    var selectedDomain by remember { mutableStateOf(ClubDomain.PHOTOGRAPHY) }
    var selectedHierarchy by remember { mutableStateOf(HierarchyLevel.MEMBER) }
    var selectedPosition by remember { mutableStateOf(LeadPosition.TEAM_HEAD) }
    var domainExpanded by remember { mutableStateOf(false) }
    var hierarchyExpanded by remember { mutableStateOf(false) }
    var positionExpanded by remember { mutableStateOf(false) }
    var selectedPhotoUri by remember { mutableStateOf<android.net.Uri?>(null) }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedPhotoUri = uri
        }
    }

    val bgCream = Color(0xFFFDF9F6)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgCream)
            .statusBarsPadding()
    ) {
        // Fixed background: Header + Illustration (never moves or shrinks when bottom sheet expands)
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "maroon",
                fontSize = 46.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = (-1.5).sp,
                color = Color(0xFF801313)
            )
            Text(
                text = "Somewhere between Better and the Best!",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF5C4A4D)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(bottom = 170.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Image(
                    painter = painterResource(id = R.drawable.login_illustration),
                    contentDescription = "Maroon Media Club Illustration",
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(scaleX = 1.28f, scaleY = 1.28f)
                )
                // Soft top gradient to blend the illustration seamlessly into the header background
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(32.dp)
                        .align(Alignment.TopCenter)
                        .background(
                            androidx.compose.ui.graphics.Brush.verticalGradient(
                                colors = listOf(bgCream, Color.Transparent)
                            )
                        )
                )
            }
        }

        var dragOffsetY by remember { mutableStateOf(0f) }
        val animatedDragOffset by animateFloatAsState(
            targetValue = dragOffsetY,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            ),
            label = "sheetDragOffset"
        )

        // Expandable Rounded Bottom Card anchored to bottom (overlays the fixed illustration)
        androidx.compose.material3.Surface(
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            color = Color.White,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .offset { IntOffset(0, animatedDragOffset.roundToInt()) }
                .animateContentSize(
                    animationSpec = tween(
                        durationMillis = 220,
                        easing = FastOutSlowInEasing
                    )
                )
                .pointerInput(showEmailForm) {
                    detectVerticalDragGestures(
                        onDragStart = { dragOffsetY = 0f },
                        onDragEnd = {
                            if (!showEmailForm && dragOffsetY < -80f) {
                                showEmailForm = true
                            } else if (showEmailForm && dragOffsetY > 80f) {
                                showEmailForm = false
                            }
                            dragOffsetY = 0f
                        },
                        onDragCancel = { dragOffsetY = 0f },
                        onVerticalDrag = { _, dragAmount ->
                            dragOffsetY = if (!showEmailForm) {
                                (dragOffsetY + dragAmount).coerceIn(-220f, 0f)
                            } else {
                                (dragOffsetY + dragAmount).coerceIn(0f, 260f)
                            }
                        }
                    )
                }
        ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Drag handle
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color(0xFFD6CCC8))
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    if (!showEmailForm) {
                        Text(
                            text = "Sign in to get started",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF5C4A4D)
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        if (authState.errorMessage != null) {
                            Text(
                                text = authState.errorMessage,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        if (authState.isLoading) {
                            CircularProgressIndicator(color = Color(0xFF801313))
                        } else {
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
                                        try {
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
                                        } catch (e: kotlinx.coroutines.CancellationException) {
                                            throw e
                                        } catch (err: Exception) {
                                            onGoogleError(err.localizedMessage ?: "Google Sign-In cancelled or failed.")
                                        }
                                    }
                                },
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.White,
                                    contentColor = Color(0xFF1A1112)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_google_logo),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Sign in with Google", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = { showEmailForm = true; onClearError() },
                                shape = RoundedCornerShape(50),
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF801313),
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                            ) {
                                Text("Sign in with Email", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState()),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isRegisterMode) "Create Account" else "Sign in with Email",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1A1112)
                                )
                                TextButton(onClick = { showEmailForm = false; onClearError() }) {
                                    Text("Back", color = Color(0xFF801313))
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))

                            if (isRegisterMode) {
                                OutlinedTextField(
                                    value = name,
                                    onValueChange = { name = it; onClearError() },
                                    label = { Text("Full Name") },
                                    singleLine = true,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                            }

                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it; onClearError() },
                                label = { Text("Club Email") },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedTextField(
                                value = password,
                                onValueChange = { password = it; onClearError() },
                                label = { Text("Password") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            if (isRegisterMode) {
                                Spacer(modifier = Modifier.height(10.dp))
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
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = hierarchyExpanded,
                                        onDismissRequest = { hierarchyExpanded = false },
                                        containerColor = Color.White,
                                        shape = RoundedCornerShape(16.dp),
                                        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                        shadowElevation = 4.dp
                                    ) {
                                        HierarchyLevel.entries.forEach { level ->
                                            MaroonDropdownItem(
                                                label = level.displayName,
                                                isSelected = level == selectedHierarchy,
                                                onClick = {
                                                    selectedHierarchy = level
                                                    hierarchyExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                if (selectedHierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD) {
                                    ExposedDropdownMenuBox(
                                        expanded = positionExpanded,
                                        onExpandedChange = { positionExpanded = !positionExpanded },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        OutlinedTextField(
                                            value = selectedPosition.displayName,
                                            onValueChange = {},
                                            readOnly = true,
                                            label = { Text("Position") },
                                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = positionExpanded) },
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                                .fillMaxWidth()
                                        )
                                        ExposedDropdownMenu(
                                            expanded = positionExpanded,
                                            onDismissRequest = { positionExpanded = false },
                                            containerColor = Color.White,
                                            shape = RoundedCornerShape(16.dp),
                                            border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                            shadowElevation = 4.dp
                                        ) {
                                            LeadPosition.entries.forEach { pos ->
                                                MaroonDropdownItem(
                                                    label = pos.displayName,
                                                    isSelected = pos == selectedPosition,
                                                    onClick = {
                                                        selectedPosition = pos
                                                        positionExpanded = false
                                                    }
                                                )
                                            }
                                        }
                                    }
                                } else {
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
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                                .fillMaxWidth()
                                        )
                                        ExposedDropdownMenu(
                                            expanded = domainExpanded,
                                            onDismissRequest = { domainExpanded = false },
                                            containerColor = Color.White,
                                            shape = RoundedCornerShape(16.dp),
                                            border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                            shadowElevation = 4.dp
                                        ) {
                                            ClubDomain.entries.forEach { domain ->
                                                MaroonDropdownItem(
                                                    label = domain.displayName,
                                                    isSelected = domain == selectedDomain,
                                                    onClick = {
                                                        selectedDomain = domain
                                                        domainExpanded = false
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }
                            } else {
                                Spacer(modifier = Modifier.height(6.dp))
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
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = authState.errorMessage,
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            if (authState.isLoading) {
                                CircularProgressIndicator(color = Color(0xFF801313))
                            } else {
                                Button(
                                    onClick = {
                                        if (isRegisterMode) {
                                            onRegister(
                                                name,
                                                email,
                                                password,
                                                selectedDomain,
                                                selectedHierarchy,
                                                if (selectedHierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD) selectedPosition else null
                                            )
                                        } else {
                                            onSignIn(email, password, rememberDevice)
                                        }
                                    },
                                    enabled = email.isNotBlank() && password.length >= 6 && (!isRegisterMode || name.isNotBlank()),
                                    shape = RoundedCornerShape(50),
                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF801313),
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                ) {
                                    Text(
                                        text = if (isRegisterMode) "Register Internal Account" else "Sign In",
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                TextButton(onClick = {
                                    isRegisterMode = !isRegisterMode
                                    onClearError()
                                }) {
                                    Text(
                                        if (isRegisterMode) "Already have an account? Sign In"
                                        else "New club member? Register here",
                                        color = Color(0xFF801313)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompleteGoogleProfileScreen(
    authState: AuthUiState,
    onCompleteProfile: (String, ClubDomain, HierarchyLevel, LeadPosition?) -> Unit,
    onCancelSignOut: () -> Unit
) {
    val warmCream = Color(0xFFFFF8F1)
    val maroon = Color(0xFF800000)
    val blush = Color(0xFFF6E1DC)
    val gold = Color(0xFFE5A823)
    val deepBrown = Color(0xFF2B1A1A)

    var name by remember { mutableStateOf(authState.googleDefaultName) }
    var selectedDomain by remember { mutableStateOf(ClubDomain.PHOTOGRAPHY) }
    var selectedHierarchy by remember { mutableStateOf(HierarchyLevel.MEMBER) }
    var selectedPosition by remember { mutableStateOf(LeadPosition.TEAM_HEAD) }
    var domainExpanded by remember { mutableStateOf(false) }
    var hierarchyExpanded by remember { mutableStateOf(false) }
    var positionExpanded by remember { mutableStateOf(false) }
    var selectedPhotoUri by remember { mutableStateOf<android.net.Uri?>(null) }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedPhotoUri = uri
        }
    }

    val initials = remember(name) {
        name.trim().split(Regex("\\s+"))
            .filter { it.isNotEmpty() }
            .take(2)
            .joinToString("") { it.first().uppercaseChar().toString() }
            .ifEmpty { "HI" }
    }

    val fieldColors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
        focusedBorderColor = maroon,
        unfocusedBorderColor = Color(0xFFE6D5D0),
        focusedLabelColor = maroon,
        unfocusedLabelColor = deepBrown.copy(alpha = 0.7f),
        focusedLeadingIconColor = maroon,
        unfocusedLeadingIconColor = deepBrown.copy(alpha = 0.65f),
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        focusedTextColor = deepBrown,
        unfocusedTextColor = deepBrown
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(warmCream)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top compact bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.IconButton(
                onClick = onCancelSignOut,
                modifier = Modifier.size(40.dp)
            ) {
                androidx.compose.material3.Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = deepBrown
                )
            }
        }

        // Scrollable form body
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Complete Club Profile",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = maroon
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Select your domain and role to join HITian Inside.",
                style = MaterialTheme.typography.bodyMedium,
                color = deepBrown.copy(alpha = 0.72f)
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Compact Account Summary Card
            androidx.compose.material3.Surface(
                color = blush,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFE6C8C0)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clickable { photoPickerLauncher.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        val photoModel: Any? = selectedPhotoUri ?: authState.googlePhotoUrl.ifBlank { null }
                        if (photoModel != null) {
                            coil.compose.AsyncImage(
                                model = photoModel,
                                contentDescription = "Profile Photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .background(maroon)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .background(maroon),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = initials,
                                    color = warmCream,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .align(Alignment.BottomEnd)
                                .clip(androidx.compose.foundation.shape.CircleShape)
                                .background(Color.White)
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            androidx.compose.material3.Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Change photo",
                                tint = maroon,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = name.ifBlank { "Club Member" },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = deepBrown
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.Icons.Rounded.Lock,
                                contentDescription = "Verified Email",
                                tint = maroon,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = authState.googleEmail,
                                style = MaterialTheme.typography.bodySmall,
                                color = deepBrown.copy(alpha = 0.75f),
                                maxLines = 1
                            )
                        }
                    }
                    TextButton(onClick = onCancelSignOut) {
                        Text(
                            text = "Switch",
                            color = maroon,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Editable Full Name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Display Name") },
                leadingIcon = {
                    androidx.compose.material3.Icon(
                        imageVector = androidx.compose.material.icons.Icons.Rounded.Person,
                        contentDescription = null
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))

            // Member Hierarchy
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
                    leadingIcon = {
                        androidx.compose.material3.Icon(
                            imageVector = androidx.compose.material.icons.Icons.Rounded.Badge,
                            contentDescription = null
                        )
                    },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = hierarchyExpanded) },
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = hierarchyExpanded,
                    onDismissRequest = { hierarchyExpanded = false },
                    containerColor = Color.White,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    shadowElevation = 4.dp
                ) {
                    HierarchyLevel.entries.forEach { level ->
                        MaroonDropdownItem(
                            label = level.displayName,
                            isSelected = level == selectedHierarchy,
                            onClick = {
                                selectedHierarchy = level
                                hierarchyExpanded = false
                            }
                        )
                    }
                }
            }
            Text(
                text = "Determines your review and verification permissions in the club.",
                style = MaterialTheme.typography.bodySmall,
                color = deepBrown.copy(alpha = 0.6f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp, top = 4.dp, bottom = 14.dp)
            )

            // Lead Position or Domain / Team
            if (selectedHierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD) {
                ExposedDropdownMenuBox(
                    expanded = positionExpanded,
                    onExpandedChange = { positionExpanded = !positionExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedPosition.displayName,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Lead Position") },
                        leadingIcon = {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.Icons.Rounded.WorkOutline,
                                contentDescription = null
                            )
                        },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = positionExpanded) },
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = positionExpanded,
                        onDismissRequest = { positionExpanded = false },
                        containerColor = Color.White,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                        shadowElevation = 4.dp
                    ) {
                        LeadPosition.entries.forEach { pos ->
                            MaroonDropdownItem(
                                label = pos.displayName,
                                isSelected = pos == selectedPosition,
                                onClick = {
                                    selectedPosition = pos
                                    positionExpanded = false
                                }
                            )
                        }
                    }
                }
                Text(
                    text = "Your official leadership title on the HITian Inside roster.",
                    style = MaterialTheme.typography.bodySmall,
                    color = deepBrown.copy(alpha = 0.6f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, top = 4.dp, bottom = 16.dp)
                )
            } else {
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
                        leadingIcon = {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.Icons.Rounded.Groups,
                                contentDescription = null
                            )
                        },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = domainExpanded) },
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = domainExpanded,
                        onDismissRequest = { domainExpanded = false },
                        containerColor = Color.White,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                        shadowElevation = 4.dp
                    ) {
                        ClubDomain.entries.forEach { domain ->
                            MaroonDropdownItem(
                                label = domain.displayName,
                                isSelected = domain == selectedDomain,
                                onClick = {
                                    selectedDomain = domain
                                    domainExpanded = false
                                }
                            )
                        }
                    }
                }
                Text(
                    text = "Tasks and updates will be tailored to your selected domain.",
                    style = MaterialTheme.typography.bodySmall,
                    color = deepBrown.copy(alpha = 0.6f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, top = 4.dp, bottom = 16.dp)
                )
            }
        }

        // Pinned bottom CTA
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(warmCream)
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            if (authState.isLoading) {
                CircularProgressIndicator(
                    color = maroon,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                Button(
                    onClick = {
                        onCompleteProfile(
                            name,
                            selectedDomain,
                            selectedHierarchy,
                            if (selectedHierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD) selectedPosition else null
                        )
                    },
                    enabled = name.isNotBlank(),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = maroon,
                        contentColor = warmCream
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "Join Club",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun MaroonDropdownItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        text = {
            Text(
                text = label,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (isSelected) Color(0xFF801313) else Color(0xFF1A1112)
            )
        },
        trailingIcon = if (isSelected) {
            {
                androidx.compose.material3.Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = Color(0xFF801313),
                    modifier = Modifier.size(18.dp)
                )
            }
        } else null,
        onClick = onClick,
        modifier = Modifier
            .padding(horizontal = 6.dp, vertical = 2.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (isSelected) Color(0xFFFCEAEA) else Color.Transparent)
    )
}
