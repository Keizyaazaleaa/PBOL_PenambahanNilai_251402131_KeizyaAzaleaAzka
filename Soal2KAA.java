 // Locale digunakan agar angka rata-rata menggunakan titik desimal
import java.util.Locale;

public class Soal2KAA {

    // Method main dijalankan pertama kali saat program dimulai
    public static void main(String[] args) {

        // Array digunakan untuk menyimpan lima nilai kuis Andi
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Menyiapkan variabel untuk menjumlahkan semua nilai kuis
        int jumlahNilai = 0;

        // Mengambil nilai pertama sebagai nilai tertinggi sementara
        int nilaiTertinggi = nilaiKuis[0];

        // Mengambil nilai pertama sebagai nilai terendah sementara
        int nilaiTerendah = nilaiKuis[0];

        // Perulangan for digunakan untuk memeriksa semua nilai dalam array
        for (int i = 0; i < nilaiKuis.length; i++) {

            // Menambahkan nilai saat ini ke jumlah seluruh nilai
            jumlahNilai += nilaiKuis[i];

            // Memeriksa apakah nilai saat ini lebih tinggi dari nilai tertinggi
            if (nilaiKuis[i] > nilaiTertinggi) {

                // Mengganti nilai tertinggi jika ditemukan nilai yang lebih besar
                nilaiTertinggi = nilaiKuis[i];
            }

            // Memeriksa apakah nilai saat ini lebih rendah dari nilai terendah
            if (nilaiKuis[i] < nilaiTerendah) {

                // Mengganti nilai terendah jika ditemukan nilai yang lebih kecil
                nilaiTerendah = nilaiKuis[i];
            }
        }

        // Menghitung rata-rata dengan double agar hasilnya bisa berupa desimal
        double rataRata = (double) jumlahNilai / nilaiKuis.length;

        // Menyiapkan variabel untuk menyimpan status kelulusan Andi
        String status;

        // Memeriksa apakah rata-rata nilai Andi mencapai 70
        if (rataRata >= 70) {

            // Andi dinyatakan lulus jika rata-ratanya minimal 70
            status = "Lulus";

        } else {

            // Andi harus remedial jika rata-ratanya kurang dari 70
            status = "Remedial";
        }

        // Menampilkan rata-rata dengan satu angka di belakang titik desimal
        System.out.printf(Locale.US, "Rata-rata      : %.1f%n", rataRata);

        // Menampilkan nilai kuis paling tinggi
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);

        // Menampilkan nilai kuis paling rendah
        System.out.println("Nilai terendah : " + nilaiTerendah);

        // Menampilkan status kelulusan Andi
        System.out.println("Status         : " + status);
    }
}
