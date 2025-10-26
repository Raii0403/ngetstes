/**
 * Mendefinisikan kontrak untuk objek yang dapat menampilkan informasi tugas.
 * Digunakan untuk memungkinkan polimorfisme dalam sistem manajemen tugas.
 */
public interface TaskDisplayable {
    /**
     * Menampilkan informasi tugas ke konsol dalam format yang telah ditentukan.
     */
    void display();
}