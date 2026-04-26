/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */

public class KarakterGame {
    
    // 1. Atribut Class
    String nama;
    int level;
    int healthPoint;

    // 2. Constructor 1: Tanpa Parameter (Menggunakan nilai default)
    public KarakterGame() {
        this.nama = "Malevolent";
        this.level = 999;
        this.healthPoint = 1000;
    }

    // 3. Constructor 2: Dengan Parameter (Nilai ditentukan saat object dibuat)
    public KarakterGame(String nama, int level, int healthPoint) {
        this.nama = nama;
        this.level = level;
        this.healthPoint = healthPoint;
    }

    // 4. Method TANPA nilai balik (void)
    public void tampilkanStatus() {
        System.out.println("Nama Karakter : " + nama);
        System.out.println("Level         : " + level);
        System.out.println("HP            : " + healthPoint);
        System.out.println("-----------------------------");
    }

    public void gunakanSkill() {
        System.out.println(nama + " menggunakan skill ultimate!");
    }

    // 5. Method DENGAN nilai balik (menggunakan tipe data seperti int atau boolean)
    public boolean apakahKritis() {
        // Akan mengembalikan true jika HP di bawah atau sama dengan 20
        return healthPoint <= 20; 
    }

    public int hitungTotalKekuatan() {
        // Mengembalikan perhitungan sederhana sebagai nilai int
        return level * 15; 
    }
}
