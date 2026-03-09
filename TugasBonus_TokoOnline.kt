// WIWIK PUTRI (F1D02310096)

// Fungsi ini dipakai buat ubah angka jadi format rupiah biar tampilannya rapih
fun formatRupiah(angka: Double): String {
    return "Rp%,.0f".format(angka)
}


// Data class Produk buat nyimpen data barang di toko
data class Produk(
    val id: Int,          // ID produk
    val nama: String,     // Nama produk
    val harga: Double,    // Harga produk
    val kategori: String, // Kategori produk
    var stok: Int         // Stok barang
)

// CartItem buat nyimpen barang yang masuk ke keranjang + jumlahnya
data class CartItem(val produk: Produk, var jumlah: Int)

// Data customer (alamat bisa kosong/null)
data class Customer(
    val id: Int,
    val nama: String,
    val email: String,
    val alamat: String?
)

// Data order buat nyimpen transaksi
data class Order(
    val id: Int,
    val customer: Customer,
    val items: List<CartItem>,
    var status: OrderStatus,
    val paymentMethod: PaymentMethod,
    val totalHarga: Double
)

// Status pesanan (biar jelas alurnya)
sealed class OrderStatus {
    object Pending : OrderStatus()
    object Processing : OrderStatus()
    object Shipped : OrderStatus()
    object Delivered : OrderStatus()
    object Cancelled : OrderStatus()
}

// Metode pembayaran yang tersedia
sealed class PaymentMethod {
    object Cash : PaymentMethod()
    object Transfer : PaymentMethod()
    object EWallet : PaymentMethod()
}

// Class ini ngatur semua proses di keranjang belanja
class ShoppingCart {

    // List buat nyimpen isi keranjang
    private val items = mutableListOf<CartItem>()

    // Tambah produk ke keranjang
    fun tambahProduk(produk: Produk, jumlah: Int) {

        // Cek dulu udah ada belum di keranjang
        val existing = items.find { it.produk.id == produk.id }

        // Kalau udah ada → tambah jumlahnya
        if (existing != null) existing.jumlah += jumlah

        // Kalau belum → masukin baru
        else items.add(CartItem(produk, jumlah))
    }

    // Hapus produk dari keranjang berdasarkan ID
    fun hapusProduk(id: Int) {
        items.removeIf { it.produk.id == id }
    }

    // Hitung total belanja (bisa pakai diskon atau tidak)
    fun hitungTotal(discount: ((Double) -> Double)? = null): Double {

        // Hitung total normal dulu
        var total = items.sumOf { it.produk.harga * it.jumlah }

        // Kalau ada diskon → diterapkan
        if (discount != null) total = discount(total)

        return total
    }

    // Tampilkan isi keranjang
    fun tampilKeranjang() {
        println("\n=== ISI KERANJANG ===")

        // Kalau kosong kasih info
        if (items.isEmpty()) println("Keranjang kosong")

        // Kalau ada tampilkan
        items.forEach {
            println("${it.produk.nama} x${it.jumlah}")
        }
    }

    // Ambil semua isi keranjang
    fun getItems() = items
}

// Class ini buat ngatur toko secara keseluruhan
class TokoOnline {

    private val produkList = mutableListOf<Produk>()
    private val orders = mutableListOf<Order>()

    // Tambah produk ke daftar toko
    fun tambahProduk(produk: Produk) {
        produkList.add(produk)
    }

    // Tampilkan semua produk
    fun tampilkanProduk() {
        println("\n=== DAFTAR PRODUK ===")
        produkList.forEach {
            println("${it.id}. ${it.nama} - ${formatRupiah(it.harga)}")
        }
    }

    // Proses checkout
    fun checkout(customer: Customer, cart: ShoppingCart, payment: PaymentMethod) {

        // Hitung total belanja
        val total = cart.hitungTotal()

        // Buat order baru
        val order = Order(
            orders.size + 1,
            customer,
            cart.getItems(),
            OrderStatus.Pending,
            payment,
            total
        )

        // Simpan ke riwayat
        orders.add(order)

        println("\nCheckout berhasil!")
        println("Total: ${formatRupiah(total)}")
    }

    // Tampilkan riwayat pesanan
    fun riwayatPesanan() {
        println("\n=== RIWAYAT PESANAN ===")
        orders.forEach {
            println("Order #${it.id} - ${it.customer.nama} - ${it.status::class.simpleName} - ${formatRupiah(it.totalHarga)}")
        }
    }
}

fun main() {

    val toko = TokoOnline()
    val cart = ShoppingCart()

    // Data contoh produk
    val produkList = listOf(
        Produk(1, "Laptop", 8000000.0, "Elektronik", 5),
        Produk(2, "Mouse", 150000.0, "Elektronik", 10),
        Produk(3, "Keyboard", 300000.0, "Elektronik", 7)
    )

    produkList.forEach { toko.tambahProduk(it) }

    while (true) {

        println("\n===== MENU TOKO ONLINE =====")
        println("1. Tambah produk")
        println("2. Hapus produk")
        println("3. Lihat keranjang")
        println("4. Hitung total")
        println("5. Diskon")
        println("6. Checkout")
        println("7. Riwayat")
        println("8. Keluar")
        print("Pilih: ")

        when (readLine()!!.toInt()) {

            // Tambah produk manual
            1 -> {
                toko.tampilkanProduk()
                print("ID produk: ")
                val id = readLine()!!.toInt()

                print("Jumlah: ")
                val jml = readLine()!!.toInt()

                val produk = produkList.find { it.id == id }

                if (produk != null) cart.tambahProduk(produk, jml)
            }

            // Hapus produk manual
            2 -> {
                print("ID produk hapus: ")
                val id = readLine()!!.toInt()

                val sebelum = cart.getItems().size
                cart.hapusProduk(id)
                val sesudah = cart.getItems().size

                if (sebelum == sesudah) {
                    println("Produk tidak ada di keranjang.")
                } else {
                    println("Produk berhasil dihapus dari keranjang.")
                }

                cart.tampilKeranjang()
            }

            3 -> cart.tampilKeranjang()

            4 -> println("Total: ${formatRupiah(cart.hitungTotal())}")

            5 -> {
                print("Diskon persen: ")
                val persen = readLine()!!.toDouble()

                val total = cart.hitungTotal { t -> t - (t * persen / 100) }
                println("Total setelah diskon: ${formatRupiah(total)}")
            }

            6 -> {
                print("Nama customer: ")
                val nama = readLine()!!

                val customer = Customer(1, nama, "-", null)

                println("1.Cash 2.Transfer 3.EWallet")

                val payment = when (readLine()!!.toInt()) {
                    1 -> PaymentMethod.Cash
                    2 -> PaymentMethod.Transfer
                    else -> PaymentMethod.EWallet
                }

                toko.checkout(customer, cart, payment)
            }

            7 -> toko.riwayatPesanan()

            8 -> break
        }
    }
}