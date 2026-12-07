/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class GameDemo {
    public static void main(String[] args) {
        // Memanggil Default Constructor (tanpa argumen)
        Game game1 = new Game();
        game1.tampilkanInfo();

        // Memanggil Parameterized Constructor (dengan argumen)
        Game game2 = new Game("Cyberpunk 2077", "RPG", 699000);
        game2.tampilkanInfo();
    }
}