package bai3;

import java.util.Scanner;


public class Sach extends TaiLieu {
   private String tenTacGia_207;
   private int soTrang_207;

    public Sach() {
    }

    public Sach(String tenTacGia_207, int soTrang_207, String maTaiLieu_207, String tenNhaXuatBan_207, int soBanPhatHanh_207) {
        super(maTaiLieu_207, tenNhaXuatBan_207, soBanPhatHanh_207);
        this.tenTacGia_207 = tenTacGia_207;
        this.soTrang_207 = soTrang_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap ten tac gia: ");
        tenTacGia_207 = sc_207.nextLine();
        System.out.print("\tNhap so trang: ");
        soTrang_207 = sc_207.nextInt();
        sc_207.nextLine();
    }
    
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tTen tac gia: "+tenTacGia_207);
        System.out.println("\tSo trang: "+soTrang_207);
    }
   
}
