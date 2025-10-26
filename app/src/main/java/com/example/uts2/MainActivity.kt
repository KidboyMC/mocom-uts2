package com.example.uts2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.uts2.ui.theme.Uts2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Uts2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

// State Management
// Jelaskan berbagai cara untuk mengelola state dan berbagi data antar layar di aplikasi Jetpack Compose
// Bandingkan penggunaan ViewModel dengan state hoisting dalam mengatur state. Kapan sebaiknya kita memakai ViewModel, dan kapan cukup dengan state hoisting?

// UI Layout & Structure
// Apa saja prinsip dasar yang perlu diperhatikan saat membangun tampilan (UI screen) yang kompleks di Jetpack Compose? Komponen apa biasanya terlibat?
// Tunjukkan bagaimana cara menyusun layout untuk tampilan umum seperti halaman daftar (list screen) dan halaman detail, dengan memanfaatkan komponen seperti Scaffold, TopAppBar, dan FloatingActionButton
// Apa perbedaan utama antara LazyColumn dan Column? Dalam situasi seperti apa sebaiknya kita memilih LazyColumn agar performa tetap efisien?
// Jelaskan fungsi dasar dari Column, Row, dan Box sebagai layout composable utama. Sertakan contoh penggunaan yang cocok untuk masing-masing

// Navigation
// Jelaskan bagaimana Navigation Compose bekerja. Apa peran dari NavController, NavHost, dan composable dalam mengatur alur navigasi aplikasi?
// Tunjukkan cara mengirim data dari satu layar ke layar lain dengan cara yang efektif — baik untuk data sederhana seperti teks atau angka, maupun data kompleks seperti objek.

// User Input
// Jelaskan pola yang disarankan untuk mengelola input pengguna di dalam form Jetpack Compose, termasuk bagaimana cara mengambil nilai dari TextField dan melakukan validasi sederhana.