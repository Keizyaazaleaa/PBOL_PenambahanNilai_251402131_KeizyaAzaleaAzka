 // NumberFormat digunakan untuk mengatur tampilan angka Rupiah
import java.text.NumberFormat;

// Locale digunakan agar format angka mengikuti penulisan Indonesia
import java.util.Locale;

// Class Soal3 berisi program untuk menghitung biaya parkir kampus
public class Soal3KAA {

    // Method hitungBiaya digunakan untuk menghitung biaya parkir setiap motor
    // Parameter jam berisi lama kendaraan parkir
    // Nilai int dikembalikan sebagai hasil perhitungan biaya parkir
    public static int hitungBiaya(int jam) {

        // Mengembalikan nol jika lama parkir nol atau bernilai negatif
        if (jam <= 0) {
            return 0;
        }

        // Mengembalikan biaya maksimal jika kendaraan parkir tujuh jam atau lebih
        if (jam >= 7) {
            return 15000;
        }

        // Jam pertama dikenakan biaya sebesar Rp3.000
        int biaya = 3000;

        // Memeriksa apakah kendaraan parkir lebih dari satu jam
        if (jam > 1) {

            // Menghitung biaya tambahan sebesar Rp2.000 untuk setiap jam berikutnya
            biaya += (jam - 1) * 2000;
        }

        // Mengembalikan hasil biaya parkir untuk digunakan di method main
        return biaya;
    }

    // Method main dijalankan pertama kali saat program dimulai
    public static void main(String[] args) {

        // Format angka Indonesia digunakan agar biaya parkir memiliki pemisah ribuan
        NumberFormat formatRupiah = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));

        // Menentukan lama parkir motor pertama selama 1 jam
        int jamMotor1 = 1;

        // Menentukan lama parkir motor kedua selama 4 jam
        int jamMotor2 = 4;

        // Menentukan lama parkir motor ketiga selama 10 jam
        int jamMotor3 = 10;

        // Memanggil method hitungBiaya untuk menghitung biaya motor pertama
        int biayaMotor1 = hitungBiaya(jamMotor1);

        // Memanggil method yang sama untuk menghitung biaya motor kedua
        int biayaMotor2 = hitungBiaya(jamMotor2);

        // Memanggil method yang sama untuk menghitung biaya motor ketiga
        int biayaMotor3 = hitungBiaya(jamMotor3);

        // Menjumlahkan biaya ketiga motor untuk mendapatkan total pendapatan
        int totalPendapatan = biayaMotor1 + biayaMotor2 + biayaMotor3;

        // Menampilkan biaya parkir motor pertama 
        System.out.println("Motor 1 (" + jamMotor1 + " jam) : Rp" + formatRupiah.format(biayaMotor1));

        // Menampilkan biaya parkir motor kedua 
        System.out.println("Motor 2 (" + jamMotor2 + " jam) : Rp" + formatRupiah.format(biayaMotor2));

        // Menampilkan biaya parkir motor ketiga 
        System.out.println("Motor 3 (" + jamMotor3 + " jam) : Rp" + formatRupiah.format(biayaMotor3));

        // Menampilkan total pendapatan dari ketiga motor
        System.out.println("Total pendapatan : Rp" + formatRupiah.format(totalPendapatan));
    }
}
