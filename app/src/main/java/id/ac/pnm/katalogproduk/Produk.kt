package id.ac.pnm.katalogproduk

data class Produk(
    val nama: String,
    val kategori: KategoriProduk,
    val harga: String,
    val idGambar: Int
)

enum class KategoriProduk() {
    Laptop(),
    Smartphone(),
    Tablet()
}
