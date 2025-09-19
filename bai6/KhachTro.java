package bai6;

import java.util.Date;
import java.util.Scanner;


public class KhachTro extends Nguoi {
    private int soNgayTro_207;
    private String loaiPhong_207;
    private double giaPhong_207;

    public KhachTro() {
    }

    public KhachTro(int soNgayTro_207, String loaiPhong_207, double giaPhong_207, String hoTen_207, Date ngaySinh_207, int CMND_207) {
        this.hoTen_207 = hoTen_207;
        this.ngaySinh_207 = ngaySinh_207;
        this.CMND_207 = CMND_207;
        this.soNgayTro_207 = soNgayTro_207;
        this.loaiPhong_207 = loaiPhong_207;
        this.giaPhong_207 = giaPhong_207;
    }

    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap so ngay tro: ");
        soNgayTro_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.print("\tNhap loai phong: ");
        loaiPhong_207 = sc_207.nextLine();
        System.out.print("\tNhap gia phong: ");
        giaPhong_207 = sc_207.nextDouble();
        sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tSo ngay tro: "+soNgayTro_207);
        System.out.println("\tLoai phong: "+loaiPhong_207);
        System.out.println("\tGia phong: "+giaPhong_207);
    }

    public int getSoNgayTro() {
        return soNgayTro_207;
    }

    public double getGiaPhong() {
        return giaPhong_207;
    }
    
    
}
