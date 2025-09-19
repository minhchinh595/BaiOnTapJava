package bai3;

import java.util.Scanner;


public class TapChi extends TaiLieu {
    private int soPhatHanh_207;
    private int thangPhatHanh_207;

    public TapChi() {
    }

    public TapChi(int soPhatHanh_207, int thangPhatHanh_207, String maTaiLieu_207, String tenNhaXuatBan_207, int soBanPhatHanh_207) {
        super(maTaiLieu_207, tenNhaXuatBan_207, soBanPhatHanh_207);
        this.soPhatHanh_207 = soPhatHanh_207;
        this.thangPhatHanh_207 = thangPhatHanh_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap so phat hanh: ");
        soPhatHanh_207 = sc_207.nextInt();
        System.out.print("\tNhap thang phat hanh: ");
        thangPhatHanh_207 = sc_207.nextInt();
        sc_207.nextLine();
    }
    
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tSo phat hanh: "+soPhatHanh_207);
        System.out.println("\tThang phat hanh: "+thangPhatHanh_207);
    }
}
