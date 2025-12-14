
package com.example.GajiPegawai;
import java.text.NumberFormat;
import java.util.Locale;

public class App {
    public static void app(String[] args){
        Pegawai[] daftar = new Pegawai[]{
            new PegawaiTetap("Farhan","0001","Admin",7_000_000.0),
            new PegawaiHarian("Aji", "0003", "Intern", 50, 70_000.0)
        };
        
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        
        System.out.printf("$-20s $-10s $-20s $-15s%n", "Nama", "ID Pegawai", "Posisi", "Gaji Diterima");
        System.out.println("-------------------------------------------------------------------------------");
        
        for(Pegawai p : daftar){
            System.out.printf("$-20s $-10s $-20s $-15s%n",
                    p.getNama(),
                    p.getIdPegawai(),
                    p.getPosisi(),
                    nf.format(p.hitungGaji())
                    );
        }
        
    }
}
