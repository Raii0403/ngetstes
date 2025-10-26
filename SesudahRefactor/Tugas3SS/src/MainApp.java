import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Titik masuk utama aplikasi Manajemen Tugas Harian.
 * Aplikasi ini memungkinkan pengguna untuk:
 * <ul>
 *   <li>Menambahkan tugas baru dengan judul dan deadline</li>
 *   <li>Menyimpan data tugas ke file {@code tasks.txt}</li>
 *   <li>Memuat tugas yang tersimpan saat program dijalankan ulang</li>
 *   <li>Menampilkan daftar semua tugas yang telah dimasukkan</li>
 * </ul>
 * Data disimpan secara permanen menggunakan file teks sederhana.
 */
public class MainApp {
    private static final String FILE = "tasks.txt";
    private static ArrayList<DailyTask> tasks = new ArrayList<>();

    /**
     * Titik masuk program.
     * Memuat tugas lama, menerima input pengguna, menyimpan data, lalu menampilkan hasil.
     */
    public static void main(String[] args) {
        loadTasks();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Judul tugas (ketik 'selesai' untuk keluar): ");
            String title = sc.nextLine();
            if (title.equalsIgnoreCase("selesai")) break;
            System.out.print("Deadline (misal: 2025-10-25): ");
            String deadline = sc.nextLine();
            tasks.add(new DailyTask(title, deadline));
        }

        saveTasks();
        displayAllTasks();
    }

    /**
     * Menyimpan semua tugas ke file {@code tasks.txt} dalam format:
     * {@code <judul>|<deadline>}
     * Setiap tugas disimpan dalam satu baris.
     */
    private static void saveTasks() {
        try (PrintWriter pw = new PrintWriter(FILE)) {
            for (DailyTask t : tasks) {
                pw.println(t.getTitle() + "|" + t.getDeadline());
            }
        } catch (IOException e) {
            System.err.println("Gagal menyimpan tugas ke file.");
        }
    }

    /**
     * Memuat tugas dari file {@code tasks.txt} saat program dimulai.
     * Jika file tidak ada, tidak ada tugas yang dimuat.
     * Format baca: {@code <judul>|<deadline>}
     */
    private static void loadTasks() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|", 2);
                if (p.length == 2) {
                    tasks.add(new DailyTask(p[0], p[1]));
                }
            }
        } catch (IOException e) {
            System.err.println("Gagal memuat tugas dari file.");
        }
    }

    /**
     * Menampilkan semua tugas yang tersimpan ke konsol.
     * Setiap tugas ditampilkan dengan nomor urut.
     */
    private static void displayAllTasks() {
        System.out.println("\nDaftar Tugas:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.print((i + 1) + ". ");
            tasks.get(i).display();
        }
        System.out.println("Total Tugas: " + tasks.size());
    }
}