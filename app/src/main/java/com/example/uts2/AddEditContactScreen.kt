package com.example.uts2

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditContactScreen(
    contactToEdit: Contact?,
    onSaveContact: (Contact) -> Unit,
    onNavigateBack: () -> Unit,
    onValidateAddress: (String) -> Boolean
) {
    val title = if (contactToEdit == null) "Add Contact" else "Edit Contact"
    val buttonText = if (contactToEdit == null) "Add" else "Update"

    var name by rememberSaveable { mutableStateOf(contactToEdit?.name ?: "") }
    var address by rememberSaveable { mutableStateOf(contactToEdit?.address ?: "") }
    var phone by rememberSaveable { mutableStateOf(contactToEdit?.phone ?: "") }
    var email by rememberSaveable { mutableStateOf(contactToEdit?.email ?: "") }

    var addressError by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = address,
                onValueChange = {
                    address = it
                    if (addressError) addressError = false
                },
                label = { Text("Address") },
                modifier = Modifier.fillMaxWidth(),
                isError = addressError,
                supportingText = {
                    if (addressError) {
                        Text("Address must be at least 5 words")
                    }
                }
            )
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (onValidateAddress(address)) {
                        addressError = false
                        val contact = Contact(
                            id = contactToEdit?.id ?: UUID.randomUUID().toString(),
                            name = name,
                            address = address,
                            phone = phone,
                            email = email
                        )
                        onSaveContact(contact)
                    } else {
                        addressError = true
                        Toast.makeText(context, "Address must be at least 5 words", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(buttonText)
            }
        }
    }
}