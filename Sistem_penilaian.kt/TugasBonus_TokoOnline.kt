// WIWIK PUTRI (F1D02310096)


// Fungsi buat format angka jadi rupiah biar keliatan rapi
fun formatRupiah(angka: Double): String {
    return "Rp%,.0f".format(angka)
}

// Data class produk + implement interface Discountable (biar bisa dikasih diskon)
data class Produk(
    val id: Int,
    val nama: String,
    val harga: Double,
    val kategori: String,
    var stok: Int
) : Discountable {

    // Rumus diskon sederhana (harga - persen diskon)
    override fun applyDiscount(percent: Double): Double {
        return harga - (harga * percent / 100)
    }
}

// Item dalam keranjang (produk + jumlah yg dibeli)
data class CartItem(val produk: Produk, var jumlah: Int)

// Data customer (alamat nullable karena bisa aja kosong)
data class Customer(
    val id: Int,
    val nama: String,
    val email: String,
    val alamat: String?
)

// Data order (isi semua detail transaksi)
data class Order(
    val id: Int,
    val customer: Customer,
    val items: List<CartItem>,
    var status: OrderStatus,
    val paymentMethod: PaymentMethod,
    val totalHarga: Double
)

// Status pesanan
sealed class OrderStatus {
    object Pending : OrderStatus()
    object Processing : OrderStatus()
    object Shipped : OrderStatus()
    object Delivered : OrderStatus()
    object Cancelled : OrderStatus()
}

// Metode pembayaran yg tersedia
sealed class PaymentMethod {
    object Cash : PaymentMethod()
    object Transfer : PaymentMethod()
    object EWallet : PaymentMethod()
}

// Interface buat produk yg bisa dikasih diskon
interface Discountable {
    fun applyDiscount(percent: Double): Double
}

class ShoppingCart {

    // List item dalam keranjang
    private val items = mutableListOf<CartItem>()

    // Tambah produk ke keranjang
    fun tambahProduk(produk: Produk, jumlah: Int) {
        val existing = items.find { it.produk.id == produk.id }

        // Kalau udah ada → tambah jumlahnya
        if (existing != null) {
            existing.jumlah += jumlah
        } else {
            // Kalau belum → masukin baru
            items.add(CartItem(produk, jumlah))
        }
    }

    // Hapus produk dari keranjang berdasarkan ID
    fun hapusProduk(produkId: Int) {
        items.removeIf { it.produk.id == produkId }
    }

    // Hitung total belanja (bisa pakai diskon opsional)
    fun hitungTotal(discountCalculator: ((Double) -> Double)? = null): Double {
        var total = items.sumOf { it.produk.harga * it.jumlah }

        // Kalau ada diskon → dihitung juga
        if (discountCalculator != null) {
            total = discountCalculator(total)
        }

        return total
    }

    // Ambil semua item di keranjang
    fun getItems() = items
}

class TokoOnline {

    // List produk & order yg tersimpan
    private val produkList = mutableListOf<Produk>()
    private val orders = mutableListOf<Order>()

    // Tambah produk ke toko
    fun tambahProduk(produk: Produk) {
        produkList.add(produk)
    }

    // Tampilkan semua produk
    fun tampilkanProduk() {
        println("\n=== DAFTAR PRODUK ===")
        produkList.forEach {
            println("${it.id}. ${it.nama} - ${formatRupiah(it.harga)} (Stok: ${it.stok})")
        }
    }

    // Proses checkout
    fun checkout(
        customer: Customer,
        cart: ShoppingCart,
        payment: PaymentMethod
    ) {

        // Hitung total dari keranjang
        val total = cart.hitungTotal()

        // Buat order baru
        val order = Order(
            id = orders.size + 1,
            customer = customer,
            items = cart.getItems(),
            status = OrderStatus.Pending,
            paymentMethod = payment,
            totalHarga = total
        )

        // Simpan ke riwayat
        orders.add(order)

        println("\nCheckout berhasil! Total: ${formatRupiah(total)}")
    }

    // Tampilkan semua riwayat pesanan
    fun riwayatPesanan() {
        println("\n=== RIWAYAT PESANAN ===")
        orders.forEach {
            println("Order #${it.id} - ${it.customer.nama} - ${it.status::class.simpleName} - ${formatRupiah(it.totalHarga)}")
        }
    }
}

fun main() {

    // Buat objek toko & keranjang
    val toko = TokoOnline()
    val cart = ShoppingCart()

    // Buat beberapa produk (data contoh)
    val p1 = Produk(1, "Laptop", 8000000.0, "Elektronik", 5)
    val p2 = Produk(2, "Mouse", 150000.0, "Elektronik", 10)
    val p3 = Produk(3, "Keyboard", 300000.0, "Elektronik", 7)

    // Masukin ke toko
    toko.tambahProduk(p1)
    toko.tambahProduk(p2)
    toko.tambahProduk(p3)

    // Tampilkan daftar produk
    toko.tampilkanProduk()

    // Tambahin produk ke keranjang
    cart.tambahProduk(p1, 1)
    cart.tambahProduk(p2, 2)

    // Hitung total pakai diskon manual (contoh diskon 50rb)
    val totalDiskon = cart.hitungTotal { total ->
        total - 50000
    }

    println("\nTotal setelah diskon: ${formatRupiah(totalDiskon)}")

    // Data customer contoh
    val customer = Customer(1, "Wiwik", "wiwik@email.com", null)

    // Checkout pakai e-wallet
    toko.checkout(customer, cart, PaymentMethod.EWallet)

    // Lihat riwayat pesanan
    toko.riwayatPesanan()
}