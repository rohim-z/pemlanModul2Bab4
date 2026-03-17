import java.util.Scanner;
import java.util.ArrayList;

public class mainTransaksi {

    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        ArrayList<pelanggan> listPelanggan = new ArrayList<>();

        listPelanggan.add(new pelanggan("3888569933",2205,"Natasya Cimol Arifa",35000000));
        listPelanggan.add(new pelanggan("5678978963",1234,"Jojjo Kevan Anjay",5000000));
        listPelanggan.add(new pelanggan("7474559987",5535,"Andynata Cireng",1000000));

        System.out.println("---------------------------------------");
        System.out.println("=== SELAMAT DATANG DI SWALAYAN TINY ===");
        System.out.println("---------------------------------------");

        while(true){

            System.out.print("\nMasukkan Nomor Pelanggan : ");
            String nomor = in.next();

            pelanggan aktif = null;

            for(int i = 0; i < listPelanggan.size(); i++){
                if(nomor.equals(listPelanggan.get(i).getNomorPelanggaan())){
                    aktif = listPelanggan.get(i);
                    break;
                }
            }

            if(aktif == null){
                System.out.println("Pelanggan Tidak Ditemukan !!!");
                continue;
            }

            if(aktif.getBlokir()){
                System.out.println("Akun Telah Diblokir, Tidak Bisa Digunakan !!!!");
                continue;
            }

            while(true){

                System.out.print("Masukkan PIN : ");
                int pin = in.nextInt();

                if(aktif.autentikasi(pin)){
                    break; 
                }

                if(aktif.getBlokir()){
                    break; 
                }
            }

            if(aktif.getBlokir()){
                continue; 
            }

            int pilih = 0;

            while(pilih != 4){

                System.out.println("\n===== MENU =====");
                System.out.println("1. Top Up Saldo");
                System.out.println("2. Pembayaran");
                System.out.println("3. Cek Saldo");
                System.out.println("4. Keluar");
                System.out.print("Pilih : ");
                pilih = in.nextInt();

                if(pilih == 1){
                    System.out.print("Masukkan Jumlah Top Up : ");
                    double jumlah = in.nextDouble();
                    aktif.topup(jumlah);
                }

                else if(pilih == 2){
                    System.out.print("Masukkan Jumlah Pembayaran : ");
                    double jumlah = in.nextDouble();
                    aktif.bayar(jumlah);
                }

                else if(pilih == 3){
                    aktif.tampilData();
                }

                else if(pilih == 4){
                    System.out.println("Keluar Dari Akun !!!");
                }

                else{
                    System.out.println("Pilihan Tidak Tersedia !!!");
                }
            }
        }
    }
}