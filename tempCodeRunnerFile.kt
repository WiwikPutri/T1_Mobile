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