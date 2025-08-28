package  pewarisan_sifat;

public class Main_project{

public static void main(String[] args){

pegawai Pegawai = new pegawai();

manager Manager = new manager();

kasir Kasir = new kasir();

koki Koki = new koki();

pelayan Pelayan = new pelayan();

satpam Satpam = new satpam();

Manager.nama = "Alvio";

Manager.id_pegawai = 1;

Manager.gaji = "7 Juta";

Kasir.nama = "Pitmon";

Kasir.id_pegawai = 2;

Kasir.gaji = "1,2 Juta";

Koki.nama = "Daffa";

Koki.id_pegawai = 3;

Koki.gaji = "2 Juta";

Pelayan.nama = "Ibrahim";

Pelayan.id_pegawai = 4;

Pelayan.gaji = "1,2 Juta";

Satpam.nama = "Vio";

Satpam.id_pegawai = 2;

Satpam.gaji = "1 Juta";

Pegawai.menampilkan();

Manager.menampilkan();

Manager.tugas();

Kasir.menampilkan();

Kasir.tugas();

Koki.menampilkan();

Koki.tugas();

Pelayan.menampilkan();

Pelayan.tugas();

Satpam.menampilkan();

Satpam.tugas();

}

}