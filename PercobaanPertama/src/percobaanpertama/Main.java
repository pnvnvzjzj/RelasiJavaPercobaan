/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaanpertama;

/**
 *
 * @author lenov
 */
public class Main {
    public static void main(String[] argv) {
        Processor p = new Processor("Intel P4", 3, 1.8);
        Laptop l = new Laptop("Toshiba", p);
        l.tampilData();

        // contoh lain membuat objek
        Laptop l1 = new Laptop("HP", new Processor("AMD Turion", 2.2, 1.6));
        l1.tampilData();
    }
}    