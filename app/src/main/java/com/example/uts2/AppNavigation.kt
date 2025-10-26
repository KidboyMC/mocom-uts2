package com.example.uts2

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val viewModel: ContactViewModel = viewModel()

    val contacts by viewModel.contacts.collectAsState()

    NavHost(navController = navController, startDestination = "contact_list") {

        composable("contact_list") {
            ListContactScreen(
                contacts = contacts,
                onAddContact = {
                    navController.navigate("add_edit_contact")
                },
                onEditContact = { contact ->
                    navController.navigate("add_edit_contact?id=${contact.id}")
                }
            )
        }

        composable(
            route = "add_edit_contact?id={id}",
            arguments = listOf(navArgument("id") { nullable = true })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("id")
            val contactToEdit = viewModel.getContactById(contactId)

            AddEditContactScreen(
                contactToEdit = contactToEdit,
                onSaveContact = { contact ->
                    if (contactToEdit == null) {
                        viewModel.addContact(contact)
                    } else {
                        viewModel.updateContact(contact)
                    }
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                },
                onValidateAddress = { address ->
                    viewModel.validateAddress(address)
                }
            )
        }
    }
}