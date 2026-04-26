/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public static void main(String[] args) {
        
        // Membuat Object 1 menggunakan Constructor 1 (Tanpa parameter)
        System.out.println("=== Player1 ===");
        KarakterGame karakterPertama = new KarakterGame();
        karakterPertama.tampilkanStatus(); // Memanggil method void
        karakterPertama.gunakanSkill();

        
        // Membuat Object 2 menggunakan Constructor 2 (Dengan parameter)
        System.out.println("=== Npc ===");
        KarakterGame karakterKedua = new KarakterGame("Arthur", 1, 5);
        karakterKedua.tampilkanStatus(); // Memanggil method void

        
        System.out.println("Arthur Terkena Serangan Crit");
        
        // Menguji method dengan nilai balik (return) pada Object 2
        System.out.println("--- Pengecekan Status " + karakterKedua.nama + " ---");
        
        // Nilai kembalian boolean langsung dicetak
        System.out.println("Apakah HP Kritis? : " + karakterKedua.apakahKritis()); 
        
        // Nilai kembalian int disimpan ke dalam variabel terlebih dahulu
        int kekuatanArthur = karakterKedua.hitungTotalKekuatan();
        System.out.println("Total Kekuatan    : " + kekuatanArthur);
    }

