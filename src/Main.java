/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Main {   public static void main(String[] args) {

        // OBJECT CONSTRUCTOR 1
        Mahasiswa mhs1 = new Mahasiswa();

        System.out.println("================"); //update dikit

        // OBJECT CONSTRUCTOR 2
        Mahasiswa mhs2 = new Mahasiswa("22001");

        mhs2.nama = "Budi";
        mhs2.jurusan = "Informatika";

        mhs2.tampilData();

        System.out.println("================");

        // OBJECT CONSTRUCTOR 3
        Mahasiswa mhs3 = new Mahasiswa(
                "22002",
                "Andi",
                "Sistem Informasi"
        );

        mhs3.tampilData();

        System.out.println("================");

        // METHOD RETURN
        System.out.println("Nama Mahasiswa: " + mhs3.getNama());

        System.out.println("================");

        // CRUD
        mhs3.create();

        System.out.println("================");

        mhs3.read();

        System.out.println("================");

        mhs3.update();

        System.out.println("================");

        mhs3.delete();
    }
    
}
