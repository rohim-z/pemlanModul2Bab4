public class pelanggan {
    private String nomorPelanggan;
    private int pin;
    private String nama;
    private double saldo;
    private int salah;
    private boolean blokir = false;

    public pelanggan(String nomorPelanggan, int pin, String nama, double saldo){
        this.nomorPelanggan = nomorPelanggan;
        this.pin = pin;
        this.nama = nama;
        this.saldo = saldo;
    }

    public String getNomorPelanggaan(){
        return nomorPelanggan;
    }

    public int getPin(){
        return pin;
    }

    public boolean getBlokir(){
        return blokir;
    }

    public boolean autentikasi(int inputPin) {

        if (blokir) {
            System.out.println("Akun Diblokir !!!");
            return false;
        }

        if (pin == inputPin) {
            salah = 0;
            return true;
        } 
        else {
            salah++;
            System.out.println("PIN yang Anda Masukkan Salah !!!");

            if (salah >= 3) {
                blokir = true;
                System.out.println("Akun Diblokir Karena Ada Aktivitass Tidak Wajar !!!");
            }
            return false;
        }
    }

    public void topup(double jumlahTopup){

        if(jumlahTopup <= 0){
            System.out.println("Jumlah Top Up Tidak Valid !!!");
            return;
        }

        saldo += jumlahTopup;
        System.out.println("Top Up Berhasil !!!");
    }

    private double cashback(double jumlahBayar){
        int kode = Integer.parseInt(nomorPelanggan.substring(0, 2));

        if (kode == 38){
            if (jumlahBayar > 1000000) return jumlahBayar*0.05;
        }

        else if(kode == 56){
            if (jumlahBayar > 1000000) return jumlahBayar*0.07;
            else return jumlahBayar*0.02;
        }

        else if(kode == 74){
            if (jumlahBayar > 1000000) return jumlahBayar*0.1;
            else return jumlahBayar*0.05;
        }

        return 0;
    }

    public void bayar(double jumlahBayar){

        if(saldo <= 10000){
            System.out.println("Transaksi Gagal, Saldo Anda Harus Lebih dari Rp.10000 !!!");
            return;
        }

        else if((saldo - jumlahBayar) <= 10000){
            System.out.println("Transaksi Gagal, Saldo Anda Tidak Cukup !!!");
            return;
        }

        saldo -= jumlahBayar;
        saldo += cashback(jumlahBayar);

        System.out.println("Transaksi Berhasil !!!");
        System.out.println("Mendapatkan Cashback Sebesar " + cashback(jumlahBayar));
    }

    public void tampilData(){
        System.out.println("====== DATA PELANGGAN ======");
        System.out.println("Nomor Pelanggan : " + nomorPelanggan);
        System.out.println("Nama : "+ nama);
        System.out.println("Saldo : " + saldo);
    }

}
