package psti.nufa.datapasienapi.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import psti.nufa.datapasienapi.R
import psti.nufa.datapasienapi.model.Pasien

class PasienAdapter : RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {

    private val listPasien = mutableListOf<Pasien>()

    fun setData(newList: List<Pasien>) {
        listPasien.clear()
        listPasien.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pasien, parent, false)
        return PasienViewHolder(view)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        holder.bind(listPasien[position])
    }

    override fun getItemCount(): Int = listPasien.size

    class PasienViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNama =
            itemView.findViewById<TextView>(R.id.tvNama)

        private val tvTanggalLahir =
            itemView.findViewById<TextView>(R.id.tvTanggalLahir)

        private val tvJenisKelamin =
            itemView.findViewById<TextView>(R.id.tvJenisKelamin)

        private val tvAlamat =
            itemView.findViewById<TextView>(R.id.tvAlamat)

        private val tvTelepon =
            itemView.findViewById<TextView>(R.id.tvTelepon)

        fun bind(pasien: Pasien) {

            tvNama.text = pasien.nama

            tvTanggalLahir.text =
                "Tanggal Lahir : ${pasien.tanggal_lahir}"

            tvJenisKelamin.text =
                "Jenis Kelamin : ${pasien.jenis_kelamin}"

            tvAlamat.text =
                "Alamat : ${pasien.alamat}"

            tvTelepon.text =
                "No Telepon : ${pasien.no_telepon}"
        }
    }
}