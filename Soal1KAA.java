 // Scanner digunakan untuk menerima input dari user
import java.util.Scanner;

// NumberFormat digunakan untuk mengatur tampilan angka Rupiah
import java.text.NumberFormat;

// Locale digunakan agar format angka mengikuti penulisan Indonesia
import java.util.Locale;

public class Soal1KAA {

    // Method main dijalankan pertama kali saat program dimulai
    public static void main(String[] args) {

        // Scanner digunakan agar user bisa memasukkan input jumlah pembelian
        Scanner input = new Scanner(System.in);

        // Format angka Indonesia digunakan agar nominal Rupiah lebih mudah dibaca
        NumberFormat formatRupiah = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));

        // Harga kopi ditetapkan Rp5.000 sesuai ketentuan soal
        final int hargaKopi = 5000;

        // Harga teh ditetapkan Rp3.000 sesuai ketentuan soal
        final int hargaTeh = 3000;

        // user memasukkan jumlah kopi yang dibeli
        System.out.print("Jumlah kopi     : ");

        // Memeriksa agar input jumlah kopi berupa bilangan bulat
        if (!input.hasNextInt()) {

            // Menampilkan pesan jika input bukan bilangan bulat
            System.out.println("Input jumlah kopi harus berupa angka bulat.");

            // Menutup Scanner karena program tidak bisa melanjutkan perhitungan
            input.close();

            // Menghentikan program karena input tidak valid
            return;
        }

        // Menyimpan jumlah kopi yang dimasukkan pengguna
        int jumlahKopi = input.nextInt();

        // user memasukkan jumlah teh yang dibeli
        System.out.print("Jumlah teh      : ");

        // Memeriksa agar input jumlah teh berupa bilangan bulat
        if (!input.hasNextInt()) {

            // Menampilkan pesan jika input bukan bilangan bulat
            System.out.println("Input jumlah teh harus berupa angka bulat.");

            // Menutup Scanner karena program tidak bisa melanjutkan perhitungan
            input.close();

            // Menghentikan program karena input tidak valid
            return;
        }

        // Menyimpan jumlah teh yang dimasukkan user
        int jumlahTeh = input.nextInt();

        // Memeriksa agar jumlah pembelian tidak bernilai negatif
        if (jumlahKopi < 0 || jumlahTeh < 0) {

            // Menampilkan pesan jika jumlah pembelian kurang dari nol
            System.out.println("Jumlah pembelian tidak boleh negatif.");

            // Menutup Scanner karena jumlah pembelian tidak valid
            input.close();

            // Menghentikan program agar data yang salah tidak dihitung
            return;
        }

        // Menghitung total harga kopi dari harga satuan dikali jumlah pembelian
        int totalKopi = hargaKopi * jumlahKopi;

        // Menghitung total harga teh dari harga satuan dikali jumlah pembelian
        int totalTeh = hargaTeh * jumlahTeh;

        // Menjumlahkan total harga kopi dan teh untuk mendapatkan total harga semua pembelian
        int totalHarga = totalKopi + totalTeh;

        // Diskon diawali nol karena belum tentu pembelian memenuhi syarat
        int diskon = 0;

        // Memeriksa apakah total pembelian mencapai Rp50.000
        if (totalHarga >= 50000) {

            // Menghitung potongan harga sebesar 10 persen dari total harga jika memenuhi syarat
            diskon = totalHarga * 10 / 100;
        }

        // Mengurangi total harga dengan diskon untuk mendapatkan total pembayaran
        int totalBayar = totalHarga - diskon;

        // Menampilkan baris kosong agar hasil perhitungan lebih rapi
        System.out.println();

        // Menampilkan total harga dengan format Rupiah Indonesia
        System.out.println("Total harga     : Rp" + formatRupiah.format(totalHarga));

        // Menampilkan jumlah diskon yang didapatkan pembeli
        System.out.println("Diskon          : Rp" + formatRupiah.format(diskon));

        // Menampilkan jumlah akhir yang harus dibayar pembeli
        System.out.println("Total bayar     : Rp" + formatRupiah.format(totalBayar));

        // Menutup Scanner setelah semua input selesai digunakan
        input.close();
    }
}
