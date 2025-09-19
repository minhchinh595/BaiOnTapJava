package bai3;

import java.util.Scanner;

public class Bao extends TaiLieu {
    private String ngayPhatHanh_207;

    public Bao() {
    }

    public Bao(String ngayPhatHanh_207, String maTaiLieu_207, String tenNhaXuatBan_207, int soBanPhatHanh_207) {
        super(maTaiLieu_207, tenNhaXuatBan_207, soBanPhatHanh_207);
        this.ngayPhatHanh_207 = ngayPhatHanh_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap ngay phat hanh: ");
        ngayPhatHanh_207 = sc_207.nextLine();
        
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tNgay phat hanh: "+ngayPhatHanh_207);
    }
}
