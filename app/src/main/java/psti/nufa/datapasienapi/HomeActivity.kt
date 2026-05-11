package psti.nufa.datapasienapi

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import psti.nufa.datapasienapi.adapter.PasienAdapter
import psti.nufa.datapasienapi.network.RetrofitClient
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "extra_name"
    }

    private lateinit var tvName: TextView
    private lateinit var btnLogout: Button
    private lateinit var rvPasien: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var fabAdd: FloatingActionButton

    private lateinit var adapter: PasienAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Inisialisasi view
        tvName = findViewById(R.id.tvName)
        btnLogout = findViewById(R.id.btnLogout)
        rvPasien = findViewById(R.id.rvPasien)
        progressBar = findViewById(R.id.progressBar)
        fabAdd = findViewById(R.id.fabAdd)

        // Tampilkan nama user
        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        tvName.text = "Selamat datang, $name"

        // Setup RecyclerView
        adapter = PasienAdapter()
        rvPasien.layoutManager = LinearLayoutManager(this)
        rvPasien.adapter = adapter

        // Setup FAB (belum berfungsi, akan dibuat di tahap selanjutnya)
        fabAdd.setOnClickListener {
            Toast.makeText(this, "Fitur tambah data akan dibuat di tahap selanjutnya", Toast.LENGTH_SHORT).show()
        }


        // Tombol logout
        btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }

        // Load data pasien
        loadPasien()
    }

    private fun loadPasien() {

        lifecycleScope.launch {

            showLoading(true)

            try {

                // Ambil token dari SharedPreferences
                val prefs = getSharedPreferences("auth", MODE_PRIVATE)

                val token = prefs.getString("token", "") ?: ""

                // Request data pasien
                val response = RetrofitClient.apiService.getPasien(
                    "Bearer $token"
                )

                if (response.isSuccessful) {

                    val pasien =
                        response.body()?.data ?: emptyList()

                    adapter.setData(pasien)

                    if (pasien.isEmpty()) {
                        showMessage("Data pasien kosong")
                    }

                } else {
                    showMessage("Gagal mengambil data pasien")
                }

            } catch (e: Exception) {
                showMessage("Error: ${e.message}")
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showLogoutConfirmation() {

        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Logout") { dialog, _ ->

                logout()

                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun logout() {

        // Hapus token
        val prefs = getSharedPreferences("auth", MODE_PRIVATE)

        prefs.edit()
            .remove("token")
            .apply()

        // Kembali ke login
        val intent = Intent(this, MainActivity::class.java)

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)
    }

    private fun showLoading(isLoading: Boolean) {

        progressBar.visibility =
            if (isLoading) View.VISIBLE else View.GONE
    }

    private fun showMessage(message: String) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}