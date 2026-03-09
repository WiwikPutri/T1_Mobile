// WIWIK PUTRI (F1D02310096)

// Data class buat nampung data mahasiswa (biar rapih & enak dipanggil)
data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Double
)

// Fungsi buat nentuin grade berdasarkan nilai
fun getGrade(nilai: Double): String {
    return when (nilai) {
        in 85.0..100.0 -> "A"
        in 75.0..<85.0 -> "B"
        in 65.0..<75.0 -> "C"
        in 60.0..<65.0 -> "D"
        else -> "E"
    }
}

fun main() {

    // List data mahasiswa (hardcode biar langsung ada datanya)
    val mahasiswa = listOf(
        NilaiMahasiswa("2024001", "Fattah Fernandez", "Pemrograman", 85.0),
        NilaiMahasiswa("2024002", "Zara Nicole Rossi", "Pemrograman", 92.0),
        NilaiMahasiswa("2024003", "Arya Mohan", "Pemrograman", 78.0),
        NilaiMahasiswa("2024004", "Aqeela Aza Calista", "Pemrograman", 88.0),
        NilaiMahasiswa("2024005", "Harry", "Pemrograman", 70.0),
        NilaiMahasiswa("2024006", "Raisa", "Pemrograman", 95.0),
        NilaiMahasiswa("2024007", "Jolina", "Pemrograman", 67.0),
        NilaiMahasiswa("2024008", "Victoria", "Pemrograman", 81.0),
        NilaiMahasiswa("2024009", "Gema", "Pemrograman", 74.0),
        NilaiMahasiswa("2024010", "Haruna", "Pemrograman", 90.0),
        NilaiMahasiswa("2024011", "Catalina", "Pemrograman", 83.0),
        NilaiMahasiswa("2024012", "Jordan Fernandez", "Pemrograman", 76.0),
        NilaiMahasiswa("2024013", "Leon", "Pemrograman", 69.0),
        NilaiMahasiswa("2024014", "Noel", "Pemrograman", 72.0),
        NilaiMahasiswa("2024015", "Amanda Fernandez", "Pemrograman", 60.0)
    )

    // Judul tampilan tabel
    println("===== DATA NILAI MAHASISWA =====")
    println("No  NIM       Nama                 MataKuliah   Nilai")

    // Looping buat nampilin semua data mahasiswa
    mahasiswa.forEachIndexed { index, m ->
        println(
            "${(index + 1).toString().padEnd(3)}" +   // nomor urut
            "${m.nim.padEnd(10)}" +                  // nim
            "${m.nama.padEnd(21)}" +                 // nama
            "${m.mataKuliah.padEnd(13)}" +           // matkul
            "${m.nilai}"                             // nilai
        )
    }

    // Hitung rata-rata nilai semua mahasiswa
    val rata = mahasiswa.map { it.nilai }.average()

    // Cari nilai tertinggi & terendah
    val tertinggi = mahasiswa.maxByOrNull { it.nilai }
    val terendah = mahasiswa.minByOrNull { it.nilai }

    // Tampilkan statistik
    println("\n===== STATISTIK =====")
    println("Total Mahasiswa : ${mahasiswa.size}")
    println("Rata-rata Nilai : %.1f".format(rata))
    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    // Filter mahasiswa yang lulus (standar ≥70)
    val lulus = mahasiswa.filter { it.nilai >= 70 }

    // Tampilkan daftar mahasiswa yang lulus
    println("\n===== MAHASISWA LULUS =====")
    lulus.forEachIndexed { i, m ->
        println("${i + 1}. ${m.nama} - ${m.nilai.toInt()} (${getGrade(m.nilai)})")
    }

    // Kelompokkan mahasiswa berdasarkan grade
    val grupGrade = mahasiswa.groupBy { getGrade(it.nilai) }

    // Hitung jumlah mahasiswa per grade
    println("\n===== JUMLAH PER GRADE =====")
    listOf("A", "B", "C", "D", "E").forEach { grade ->
        println("Grade $grade: ${grupGrade[grade]?.size ?: 0} mahasiswa")
    }
}