/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum21052026;

import java.util.Scanner;
public class MainPembayaran {
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Pembayaran pembayaran = null;
        CetakStruk c = null;
        
        System.out.println ("Sistem Pembayaran Toko Rindiani");
        System.out.println ("-------------------------------");
        System.out.print("Masukkan id Transaksi          : ");
        String id = input.nextLine();
        
        System.out.println ("Masukkan total Pebayaran : ");
        double jumlah = input.nextDouble();
        input.nextLine();//clear buffer
        
        
          System.out.println ("\nPilihan Metode Pembayaran ");
          System.out.println ("1.  Pebayaran secata Tunai ");
          System.out.println ("2.  Pebayaran secara Transfer ");
          System.out.println ("3.  Pebayaran menggunakan Kartu Kredit ");
          System.out.println ("4.  Pebayaran menggunnakan EWallet ");
          System.out.print("Pilihan Anda (1-4) :  ");
          
          int pil = input.nextInt();
          input.nextLine();
          
          
          switch(pil){
              case 1 : System.out.print("Inputkan jumlah Uang : ");
                       double uang = input.nextDouble();
                       pembayaran = new PembayaranTunai(uang,jumlah,id);
                       c = (CetakStruk)pembayaran;
                       break;
                       
                       
              case 2 : System.out.print("Masukkan Nama Bank : ");
                       String nama  = input.nextLine();
                       pembayaran = new PembayaranTransfer(nama,jumlah,id);
                       c = (CetakStruk)pembayaran;
                       break;
                       
               case 3 : System.out.print("Masukkan Nama Kartu(Mastercard, Visacard) : ");
                       String namakartu  = input.nextLine();
                       System.out.print("Masukkan Nomor Kartu) : ");
                       String no  = input.nextLine();
                       pembayaran = new PembayaranKartuKredit(no,namakartu,jumlah,id);
                       c = (CetakStruk)pembayaran;
                       break;   
                       
                
                 case 4 : System.out.print("Masukkan Nama Ewallet (OVO,Dana, ShopeePay) : ");
                       String Ewallet  = input.nextLine();
                       pembayaran = new PembayaranEwallet(Ewallet,jumlah,id);
                       c = (CetakStruk)pembayaran;
                       break;       
              
          
        }
          
         System.out.println("Konfirmasi Pembayaran "); 
          pembayaran.prosesPembayaran();
          
          
          
          System.out.println();
          c.cetak();
    }
    
}
