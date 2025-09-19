package bai2;

import java.util.Scanner;


public class CongNhan extends CanBo {
    private String bac_207;

    public CongNhan() {
    }

    public CongNhan(String bac_207, String hoTen_207, String ngaySinh_207, String gioiTinh_207, String diaChi_207) {
        super(hoTen_207, ngaySinh_207, gioiTinh_207, diaChi_207);
        this.bac_207 = bac_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.println("\tNhap bac: ");
        bac_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tBac: "+bac_207);
    }
    
}
