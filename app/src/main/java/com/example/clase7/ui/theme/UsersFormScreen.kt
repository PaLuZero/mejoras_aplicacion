package com.example.clase7

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.clase7.models.User
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun UsersFormScreen(navController: NavController) {

    var stateEmail by remember { mutableStateOf("") }
    var stateRoles by remember { mutableStateOf("") }

    val db = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    val emailLabel = stringResource(R.string.fields_email)
    val rolesLabel = stringResource(R.string.user_form_screen_roles)
    val saveButtonText = stringResource(R.string.users_form_save)
    val validationRequired = stringResource(R.string.validation_fields_required)
    val exitContentDesc = stringResource(R.string.icon_exit)

    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = stateEmail,
            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = emailLabel) },
            onValueChange = { stateEmail = it },
            label = { Text(emailLabel) }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = stateRoles,
            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = rolesLabel) },
            onValueChange = { stateRoles = it },
            label = { Text(rolesLabel) }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (stateEmail.isBlank() || stateRoles.isBlank()) {
                    Toast.makeText(context, validationRequired, Toast.LENGTH_SHORT).show()
                } else {
                    val user = User("", stateEmail, stateRoles)
                    db.collection(USERS_COLLECTION)
                        .add(user)
                        .addOnSuccessListener {
                            Toast.makeText(context, saveButtonText, Toast.LENGTH_SHORT).show()
                            navController.popBackStack() // volver al listado
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC9252B),
                contentColor = Color.White
            )
        ) {
            Text(saveButtonText)
        }

        Spacer(modifier = Modifier.height(10.dp))

        IconButton(onClick = { navController.popBackStack() }) {
            Icon(imageVector = Icons.AutoMirrored.Filled.ExitToApp, contentDescription = exitContentDesc)
        }
    }
}



