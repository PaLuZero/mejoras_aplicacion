package com.example.clase7

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

data class User(
    val email: String = "",
    val roles: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersScreen(navController: NavController) {
    val users = remember { mutableStateListOf<User>() }
    val db = FirebaseFirestore.getInstance()

    // cargar los usuarios desde firestore
    LaunchedEffect(Unit) {
        db.collection("users")
            .get()
            .addOnSuccessListener { result ->
                users.clear()
                for (document in result) {
                    val email = document.getString("email") ?: ""
                    val roles = document.getString("roles") ?: ""
                    users.add(User(email, roles))
                }
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.screen_users)) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("users_form") }
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.users_form_save))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (users.isEmpty()) {
                Text(
                    text = "No hay usuarios",
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(users) { user ->
                        Card(
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = stringResource(
                                        R.string.user_list_item,
                                        user.email,
                                        user.roles
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


