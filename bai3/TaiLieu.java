package bai3;

import java.util.Scanner;

public class TaiLieu {
    private String maTaiLieu_207;
    private String tenNhaXuatBan_207;
    private int soBanPhatHanh_207;

    public TaiLieu() {
    }

    public TaiLieu(String maTaiLieu_207, String tenNhaXuatBan_207, int soBanPhatHanh_207) {
        this.maTaiLieu_207 = maTaiLieu_207;
        this.tenNhaXuatBan_207 = tenNhaXuatBan_207;
        this.soBanPhatHanh_207 = soBanPhatHanh_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap ma tai lieu: ");
        maTaiLieu_207 = sc_207.nextLine();
        System.out.print("\tNhap ten nha xuat ban: ");
        tenNhaXuatBan_207 = sc_207.nextLine();
        System.out.print("\tNhap so ban phat hanh: ");
        soBanPhatHanh_207 = sc_207.nextInt();
        sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        System.out.println("\tMa tai lieu: "+maTaiLieu_207);
        System.out.println("\tTen nha xuat ban: "+tenNhaXuatBan_207);
        System.out.println("\tSo ban phat hanh: "+soBanPhatHanh_207);
    }

    public String getMaTaiLieu() {
        return maTaiLieu_207;
    }
    
    
}
