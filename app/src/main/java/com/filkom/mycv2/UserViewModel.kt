package com.filkom.mycv2

import androidx.lifecycle.ViewModel
import com.filkom.mycv2.data.UserData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class UserViewModel : ViewModel() {

    // StateFlow untuk menyimpan data user
    private val _user = MutableStateFlow(UserData())
    val user: StateFlow<UserData> = _user

    // Fungsi untuk mengubah data user dari inputan user
    fun setUser(nim: String, nama: String, email: String, alamat: String) {
        _user.update {
            it.copy(
                nim = nim,
                nama = nama,
                email = email,
                alamat = alamat
            )
        }
    }
}
