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
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch
import psti.nufa.datapasienapi.adapter.PasienAdapter
import psti.nufa.datapasienapi.model.Pasien
import psti.nufa.datapasienapi.network.RetrofitClient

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
        adapter = PasienAdapter(

            onEditClick = { pasien ->

                val intent =
                    Intent(this, EditPasienActivity::class.java).apply {

                        putExtra("PASIEN_ID", pasien.id)
                        putExtra("PASIEN_NAMA", pasien.nama)
                        putExtra("PASIEN_TANGGAL_LAHIR", pasien.tanggal_lahir)
                        putExtra("PASIEN_JENIS_KELAMIN", pasien.jenis_kelamin)
                        putExtra("PASIEN_ALAMAT", pasien.alamat)
                        putExtra("PASIEN_TELEPON", pasien.no_telepon)
                    }

                startActivity(intent)
            },

            onDeleteClick = { pasien ->

                showDeleteConfirmation(pasien)
            }
        )

        rvPasien.layoutManager = LinearLayoutManager(this)
        rvPasien.adapter = adapter

        // Setup FAB
        fabAdd.setOnClickListener {

            val intent =
                Intent(this, AddPasienActivity::class.java)

            startActivity(intent)
        }

        // Tombol logout
        btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }

        // Load data pasien
        loadPasien()
    }

    // Refresh data saat kembali ke halaman
    override fun onResume() {
        super.onResume()
        loadPasien()
    }

    private fun showDeleteConfirmation(pasien: Pasien) {

        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Hapus")
            .setMessage("Apakah Anda yakin ingin menghapus ${pasien.nama}?")

            .setPositiveButton("Hapus") { dialog, _ ->

                deletePasien(pasien)

                dialog.dismiss()
            }

            .setNegativeButton("Batal") { dialog, _ ->

                dialog.dismiss()
            }

            .show()
    }

    private fun deletePasien(pasien: Pasien) {

        lifecycleScope.launch {

            showLoading(true)

            try {

                val prefs =
                    getSharedPreferences("auth", MODE_PRIVATE)

                val token =
                    prefs.getString("token", "") ?: ""

                val id = pasien.id ?: run {
                    showMessage("ID pasien tidak valid")
                    return@launch
                }

                val response =
                    RetrofitClient.apiService.deletePasien(
                        "Bearer $token",
                        id
                    )

                if (response.isSuccessful) {

                    showMessage("Data berhasil dihapus")

                    // Refresh data
                    loadPasien()

                } else {

                    showMessage(
                        "Gagal menghapus data: ${response.code()}"
                    )
                }

            } catch (e: Exception) {

                showMessage("Error: ${e.message}")

            } finally {

                showLoading(false)
            }
        }
    }

    private fun loadPasien() {

        lifecycleScope.launch {

            showLoading(true)

            try {

                // Ambil token
                val prefs =
                    getSharedPreferences("auth", MODE_PRIVATE)

                val token =
                    prefs.getString("token", "") ?: ""

                // Request data pasien
                val response =
                    RetrofitClient.apiService.getPasien(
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

                    showMessage(
                        "Gagal mengambil data pasien: ${response.code()}"
                    )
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
        val prefs =
            getSharedPreferences("auth", MODE_PRIVATE)

        prefs.edit()
            .remove("token")
            .apply()

        // Kembali ke login
        val intent =
            Intent(this, MainActivity::class.java)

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