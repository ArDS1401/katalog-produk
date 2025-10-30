package id.ac.pnm.katalogproduk

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recyclerView = findViewById<RecyclerView>(R.id.listProduk)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ProdukAdapter(getProduk())



    }
    fun getProduk(): List<Produk>{
        val data = mutableListOf<Produk>()
        data.add(
            Produk(
                "Apple MacBook Pro 14 Inch Space Grey",
                KategoriProduk.Laptop,
                "Rp.14.999.000,-",
                R.drawable.laptop_macbook
            )
        )
        data.add(
            Produk(
                "Asus Zenbook Pro Dual Screen Laptop",
                KategoriProduk.Laptop,
                "Rp.17.999.000,-",
                R.drawable.laptop_asus
            )
        )
        data.add(
            Produk(
                "Huawei Matebook X Pro",
                KategoriProduk.Laptop,
                "Rp.13.999.000,-",
                R.drawable.laptop_huawei
            )
        )
        data.add(
            Produk(
                "Lenovo Yoga 920",
                KategoriProduk.Laptop,
                "Rp.10.999.000,-",
                R.drawable.laptop_lenovo
            )
        )
        data.add(
            Produk(
                "New DELL XPS 13 9300 Laptop",
                KategoriProduk.Laptop,
                "Rp.14.999.000,-",
                R.drawable.laptop_huawei
            )
        )
        data.add(
            Produk(
                "iPhone 5s",
                KategoriProduk.Smartphone,
                "Rp.1.999.000,-",
                R.drawable.hp_iphone5s
            )
        )
        data.add(
            Produk(
                "iPhone 6",
                KategoriProduk.Smartphone,
                "Rp.2.999.000,-",
                R.drawable.hp_iphone6
            )
        )
        data.add(
            Produk(
                "iPhone 13 Pro",
                KategoriProduk.Smartphone,
                "Rp.10.999.000,-",
                R.drawable.hp_iphone13pro
            )
        )
        data.add(
            Produk(
                "iPhone X",
                KategoriProduk.Smartphone,
                "Rp.8.999.000,-",
                R.drawable.hp_iphonex
            )
        )
        data.add(
            Produk(
                "Oppo A57",
                KategoriProduk.Smartphone,
                "Rp.2.499.000,-",
                R.drawable.hp_oppoa57
            )
        )
        data.add(
            Produk(
                "iPad Mini 2021 Starlight",
                KategoriProduk.Tablet,
                "Rp.4.999.000,-",
                R.drawable.tablet_ipadmini
            )
        )
        data.add(
            Produk(
                "Samsung Galaxy Tab S8 Plus Grey",
                KategoriProduk.Tablet,
                "Rp.5.999.000,-",
                R.drawable.tablet_samsungtabs8
            )
        )
        data.add(
            Produk(
                "Samsung Galaxy Tab White",
                KategoriProduk.Tablet,
                "Rp.3.499.000,-",
                R.drawable.tablet_samsungtabwhite
            )
        )
        return data
    }
}