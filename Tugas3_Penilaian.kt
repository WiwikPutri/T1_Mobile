// WIWIK PUTRI (F1D02310096)

fun main() {

    // Judul program biar keliatan rapih di output
    println("===== SISTEM PENILAIAN =====\n")

    // Input nama mahasiswa dari user
    print("Masukkan Nama Mahasiswa: ")
    val nama = readLine()!!

    // Input nilai UTS (dibaca lalu diubah ke Double biar bisa dihitung)
    print("Masukkan Nilai UTS (0-100): ")
    val uts = readLine()!!.toDouble()

    // Input nilai UAS
    print("Masukkan Nilai UAS (0-100): ")
    val uas = readLine()!!.toDouble()

    // Input nilai tugas
    print("Masukkan Nilai Tugas (0-100): ")
    val tugas = readLine()!!.toDouble()

    // Rumus hitung nilai akhir (UTS 30%, UAS 40%, Tugas 30%)
    val nilaiAkhir = (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)

    // Menentukan grade berdasarkan nilai akhir
    val grade = when (nilaiAkhir) {
        in 85.0..100.0 -> "A"
        in 75.0..<85.0 -> "B"
        in 65.0..<75.0 -> "C"
        in 60.0..<65.0 -> "D"
        else -> "E"
    }

    // Keterangan sesuai grade (biar ga cuma huruf aja)
    val keterangan = when (grade) {
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Kurang"
        else -> "Sangat Kurang"
    }

    // Cek lulus atau tidak (standarnya minimal 60)
    val status = if (nilaiAkhir >= 60) "LULUS" else "TIDAK LULUS"

    // Tampilin hasil akhir ke layar
    println("\n===== HASIL PENILAIAN =====")
    println("Nama        : $nama")
    println("Nilai UTS   : $uts (Bobot 30%)")
    println("Nilai UAS   : $uas (Bobot 40%)")
    println("Nilai Tugas : $tugas (Bobot 30%)")
    println("------------------------------")

    // Format agar cuma 1 angka di belakang koma
    println("Nilai Akhir : %.1f".format(nilaiAkhir))
    println("Grade       : $grade")
    println("Keterangan  : $keterangan")
    println("Status      : $status")

    // Pesan tambahan sesuai status kelulusan
    if (status == "LULUS") {
        println("\nSelamat! Anda dinyatakan LULUS.")
    } else {
        println("\nMaaf, Anda dinyatakan TIDAK LULUS.")
    }
}