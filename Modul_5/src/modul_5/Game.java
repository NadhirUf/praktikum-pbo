/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class Game {
    String judulGame;
    String genre;
    int harga;

    // Default Constructor
    public Game() {
        this.judulGame = "Game Tanpa Nama";
        this.genre = "Unknown";
        this.harga = 0;
        System.out.println("-> Objek Game dibuat dengan Default Constructor");
    }

    // Parameterized Constructor
    public Game(String judulGame, String genre, int harga) {
        this.judulGame = judulGame;
        this.genre = genre;
        this.harga = harga;
        System.out.println("-> Objek Game dibuat dengan Parameterized Constructor");
    }

    // Method untuk menampilkan detail game
    public void tampilkanInfo() {
        System.out.println("Judul Game : " + this.judulGame);
        System.out.println("Genre      : " + this.genre);
        System.out.println("Harga      : Rp" + this.harga);
        System.out.println("------------------------------------");
    }
}
