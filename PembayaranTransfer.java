/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum21052026;

/**
 *
 * @author ACER
 */
public class PembayaranTransfer  extends Pembayaran implements CetakStruk{
    private String namaBank;
  

    public PembayaranTransfer(String namaBank, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }
    
    @Override
    public void prosesPembayaran(){
        System.out.println("Proses pembayaran secara Transfer");
        System.out.println("Bank          :+namaBank");
        System.out.println("IdTransaksi   :+idTransaksi");
        System.out.println("Jumlah Bayar  : Rp. "+jumlahBayar);
    }

    @Override
    public void cetak() {
         System.out.println("-------STRUK PEMBAYARAN MELALUI TRANSFER-------");
         System.out.println("ID Transaksi = "+idTransaksi);
          System.out.println("Jumlah Bayar = "+jumlahBayar);
           System.out.println("Bank = "+namaBank);
    }
    
    
    
    
}
