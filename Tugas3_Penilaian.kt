// Nama : Azizah Nurul Indah Amriani
// NIM : F1D02310004
// Kelas : B
// Mata Kuliah : Mobile (Pemrograman Bergerak)

// SISTEM PENILAIAN
// 1. Minta user memasukkan nilai UTS, UAS, dan Tugas
// 2. hitung nilai akhir dengan bobot: UTS 30%, UAS 40%, Tugas 30%
// 3. Konversi nilai akhir ke huruf menggunakan when dengan range
// 4. Tentukan status kelulusan (Lulus jika nilai >= 60)

// Rumus nilai akhir: (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)
// Gunakan when dengan range: in 85..100 -> "A"
// Validasi input nilai harus dalam range 0-100

fun main(){
    println("SISTEM PENILAIAN") // menampilkan teks
    println("================") // menampilkan tanda batas
    println("Masukkan nama anda : ") // menampilkan perintah uuntuk memasukkan nama
    val nama = readLine()!! // membuat variabel tetap untuk simpan nama, lalu di baca inputan dari keyboard dan tidak boleh null karena ada tanda !!

    println("Masukkan nilai UTS anda : ") // menampilkan perintah uuntuk memasukkan uts
    val uts = readLine()!!.toInt() // membuat variabel tetap untuk simpan uts, lalu di baca inputan dari keyboard dan tidak boleh null karena ada tanda !!

    println("Masukkan nilai UAS anda : ") // menampilkan perintah uuntuk memasukkan uas
    val uas = readLine()!!.toInt() // membuat variabel tetap untuk simpan uas, lalu di baca inputan dari keyboard dan tidak boleh null karena ada tanda !!

    println("Masukkan nilai Tugas anda : ") // menampilkan perintah uuntuk memasukkan tugas
    val tugas = readLine()!!.toInt() // membuat variabel tetap untuk simpan tugas, lalu di baca inputan dari keyboard dan tidak boleh null karena ada tanda !!

    println("================")
    println("HASIL PENILAIAN") // menampilkan hasil penilaian
    
    println("Nama : $nama")
    println("Nilai UTS : $uts")
    println("Nilai UAS : $uas")
    println("Nilai Tugas : $tugas")
    println()

    println("= NILAI AKHIR =") // menampilkan nilai akhir, grade, keterangan, status

    val nilaiAkhirDb: Double = (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)
    val nilaiAkhir = nilaiAkhirDb.toInt()

    // NILAI AKHIR A-E atau grade
    val grade = when (nilaiAkhir){
        in 85..100 -> "A"
        in 70..84 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        in 0..49 -> "E"
        else -> "tidak valid"
    }

    // KETERANGAN sangat baik - sangat kurang
    val ket = when (grade){
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Kurang"
        "E" -> "Sangat Kurang"
        else -> "tidak valid"
    }

    // STAUTS LULUS/TIDAK
    val status = if (nilaiAkhir >= 60){
        "LULUS"
    } else {
        "TIDAK LULUS"
    }


    // VALIDASI 0-100
    if(validasiUts(uts) == true){
        
    } else {
        println(" NILAI UTS LEBIH DARI 100! ")
    }

    if(validasiUas(uas) == true){
      
    } else {
        println(" NILAI UAS LEBIH DARI 100! ")
    }

    if(validasiTugas(tugas) == true){
        
    } else {
        println(" NILAI TUGAS LEBIH DARI 100! ")
    }

    println("Nilai Akhir : $nilaiAkhir")
    println("Grade : $grade")
    println("keterangan : $ket")
    println("Status : $status")

    if (status == "LULUS"){
        println()
        println("SELAMAT! ANDA DI NYATAKAN LULUS! ALHAMDULILLAH")
    } else {
        println()
        println("maaf ga lulus, belajar lagi ya T_T")
    }

}

// fungsi validasi 0-100
fun validasiUts(uts: Int): Boolean{
    return uts in 0..100
}

fun validasiUas(uas: Int): Boolean{
    return uas in 0..100
}

fun validasiTugas(tugas: Int): Boolean{
    return tugas in 0..100
}