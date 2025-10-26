package com.example.uts2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ContactViewModel : ViewModel() {
    private val _contacts = MutableStateFlow(listOf(
        Contact(
            name = "Eren Jaeger",
            address = "Jalan Jalan No 123 Cibaduyut",
            phone = "08123456789",
            email = "eren@example.com"
        ),
        Contact(
            name = "Luffy Gigi Lima",
            address = "Jalan Jalan No 123 Punk Hazard",
            phone = "08987654321",
            email = "luffy@example.com"
        )
    ))

    val contacts: StateFlow<List<Contact>> = _contacts.asStateFlow()
    fun addContact(contact: Contact) {
        _contacts.update { currentList ->
            currentList + contact
        }
    }

    fun updateContact(updatedContact: Contact) {
        _contacts.update { currentList ->
            currentList.map {
                if (it.id == updatedContact.id) updatedContact else it
            }
        }
    }

    fun getContactById(id: String?): Contact? {
        if (id == null) return null
        return _contacts.value.find { it.id == id }
    }

    fun validateAddress(address: String): Boolean {
        val wordCount = address.split(" ").filter { it.isNotBlank() }.size
        return wordCount >= 5
    }
}