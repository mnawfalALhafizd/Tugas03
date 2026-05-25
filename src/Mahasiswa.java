/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Mahasiswa { // ATTRIBUTE
    String nim;
    String nama;
    String jurusan;

    // CONSTRUCTOR 1 (kosong)
    public Mahasiswa() {
        System.out.println("Constructor kosong dipanggil");
    }

    // CONSTRUCTOR 2
    public Mahasiswa(String nim) {
        this.nim = nim;
    }

    // CONSTRUCTOR 3
    public Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    // METHOD TANPA NILAI BALIK
    void tampilData() {
        System.out.println("NIM      : " + nim);
        System.out.println("Nama     : " + nama);
        System.out.println("Jurusan  : " + jurusan);
    }

    // METHOD DENGAN NILAI BALIK
    String getNama() {
        return nama;
    }

    // CREATE
    void create() {
        String sql = "INSERT INTO mahasiswa VALUES('" 
                + nim + "','" 
                + nama + "','" 
                + jurusan + "')";

        System.out.println("SQL CREATE:");
        System.out.println(sql);
    }

    // READ
    void read() {
        String sql = "SELECT * FROM mahasiswa";

        System.out.println("SQL READ:");
        System.out.println(sql);
    }

    // UPDATE
    void update() {
        String sql = "UPDATE mahasiswa SET nama='" 
                + nama + "', jurusan='" 
                + jurusan + "' WHERE nim='" 
                + nim + "'";

        System.out.println("SQL UPDATE:");
        System.out.println(sql);
    }

    // DELETE
    void delete() {
        String sql = "DELETE FROM mahasiswa WHERE nim='" 
                + nim + "'";

        System.out.println("SQL DELETE:");
        System.out.println(sql);
    }
    
}
