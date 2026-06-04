/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum21052026;

/**
 *
 * @author ACER
 */
public class PembayaranKartuKredit extends Pembayaran implements CetakStruk{
    private String noKartu;
    private String namaKartu;

    public PembayaranKartuKredit(String noKartu, String namaKartu, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.noKartu = noKartu;
        this.namaKartu = namaKartu;
    }

    public String getNoKartu() {
        return noKartu;
    }

    public void setNoKartu(String noKartu) {
        this.noKartu = noKartu;
    }

    public String getNamaKartu() {
        return namaKartu;
    }

    public void setNamaKartu(String namaKartu) {
        this.namaKartu = namaKartu;
    }
    
    @Override
     public void prosesPembayaran(){
          System.out.println("Pembayaran Melalui Kartu Kredit");
          System.out.println("Nama Kartu : "+namaKartu);
          System.out.println("No Kartu   :"+noKartu);
          System.out.println("IdTransaksi   :"+idTransaksi);
          System.out.println("Jumlah Bayar  : Rp. "+jumlahBayar);
     }

    @Override
    public void cetak() {
        System.out.println("-------STRUK PEMBAYARAN MENGGUNAKAN KARTU KREDIT-------");
         System.out.println("ID Transaksi = "+idTransaksi);
          System.out.println("Jumlah Bayar = "+jumlahBayar);
           System.out.println("Uang bayar  = "+noKartu);
    }
    
    
    
}
