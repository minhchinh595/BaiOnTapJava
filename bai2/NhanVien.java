package bai2;

import java.util.Scanner;

public class NhanVien extends CanBo {
    private String congViec_207;

    public NhanVien() {
    }

    public NhanVien(String congViec_207, String hoTen_207, String ngaySinh_207, String gioiTinh_207, String diaChi_207) {
        super(hoTen_207, ngaySinh_207, gioiTinh_207, diaChi_207);
        this.congViec_207 = congViec_207;
    }

    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.println("\tNhap cong viec: ");
        congViec_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tCong viec: "+congViec_207);
    }
    
}
