# Final-Project-Implementasi-Game-Packman

Anggota Kelompok 10 :

- Via Hana Nurma Putri / 5025241048

- Erica Triana Widyastuti / 5025241169

- Rahma Sakinah / 5025241222

Pada Final Project ini, kelompok kami membagikan proses pembuatan game Pacman Classic Edition menggunakan Java Swing. Project ini terdiri dari beberapa kelas seperti GamePanel, Pacman, Ghost, dan Maze yang saling bekerja sama untuk membentuk gameplay penuh — mulai dari pergerakan karakter, AI musuh, sistem level, collision detection, scoring, hingga tampilan UI.

Program dibentuk dari beberapa bagian utama :

GamePanel berperan sebagai inti permainan yang mengatur logika utama, seperti pergerakan karakter, pengecekan tumbukan, transisi level, sistem skor, hingga proses menggambar elemen permainan pada layar.
Pacman merupakan class yang menangani karakter utama, termasuk posisi, arah gerak, animasi mulut, respon terhadap input keyboard, serta pengecekan apakah Pacman dapat berpindah ke sel berikutnya.
Ghost sebagai class musuh yang memiliki perilaku bergerak sendiri, baik mengejar Pacman, menghindar ketika dalam kondisi ‘scared’, maupun melakukan gerakan acak berdasarkan kondisi maze.
Maze menyimpan struktur peta dalam bentuk grid, lengkap dengan tembok, titik makanan (dot), power-pellet, dan fungsi untuk mendeteksi apakah lokasi tertentu dapat dilewati atau tidak.
PacmanGame berfungsi sebagai frame utama yang membuat window permainan, menambahkan panel game, serta menjalankan program menggunakan Swing.
