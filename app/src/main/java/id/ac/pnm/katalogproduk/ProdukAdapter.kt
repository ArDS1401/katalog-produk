package id.ac.pnm.katalogproduk

import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProdukAdapter (val data: List<Produk>): RecyclerView.Adapter<ProdukAdapter.ProdukViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProdukViewHolder {
        val layout:View = LayoutInflater.from(parent.context).inflate(R.layout.layout_produk, parent, false)
        return ProdukViewHolder(layout)
    }

    override fun onBindViewHolder(
        holder: ProdukViewHolder,
        position: Int
    ) {
        val produk: Produk = data[position]
        holder.txtNama.text = produk.nama
        holder.txtKategori.text = produk.kategori.toString()
        holder.txtHarga.text = produk.harga
        holder.imgProduk.setImageResource(produk.idGambar)
    }

    override fun getItemCount(): Int = data.size

    class ProdukViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val txtNama: TextView = view.findViewById(R.id.namaProduk)
        val txtKategori: TextView = view.findViewById(R.id.kategoriProduk)
        val txtHarga: TextView = view.findViewById(R.id.hargaProduk)
        val imgProduk: ImageView = view.findViewById(R.id.imageGambar)
    }
}


