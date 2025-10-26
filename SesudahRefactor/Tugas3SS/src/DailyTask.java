/**
 * Kelas yang merepresentasikan sebuah tugas harian pengguna.
 * Menyimpan judul tugas dan batas waktu (deadline) dalam format teks.
 * Mengimplementasikan antarmuka {@link TaskDisplayable} untuk standarisasi tampilan.
 */
public class DailyTask implements TaskDisplayable {
    private String title;
    private String deadline;

    /**
     * Membuat objek tugas baru dengan judul dan deadline yang diberikan.
     *
     * @param title    judul tugas (tidak boleh null)
     * @param deadline batas waktu pengerjaan tugas (format bebas, contoh: "2025-10-25")
     */
    public DailyTask(String title, String deadline) {
        this.title = title;
        this.deadline = deadline;
    }

    /**
     * Mengembalikan judul tugas.
     *
     * @return judul tugas sebagai string
     */
    public String getTitle() {
        return title;
    }

    /**
     * Mengembalikan deadline tugas.
     *
     * @return deadline tugas sebagai string
     */
    public String getDeadline() {
        return deadline;
    }

    /**
     * Menampilkan informasi tugas ke konsol dalam format:
     * {@code <judul> | Deadline: <deadline>}
     */
    @Override
    public void display() {
        System.out.println(title + " | Deadline: " + deadline);
    }
}