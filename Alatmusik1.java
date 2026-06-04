/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum04062026;

/**
 *
 * @author ACER
 */
public abstract class Alatmusik1 {
    protected String nama;
    protected String jenis;

    public Alatmusik1(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }
    
    public void info(){
        System.out.println("Nama alat musik : "+nama+".Jenis = "+jenis);
    }
    
    
    //contoh method polymorphism
    public abstract void mainkan();
    public abstract void stem();
}
