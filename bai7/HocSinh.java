package bai7;

import java.util.Date;
import java.util.Scanner;


public class HocSinh extends Nguoi {
    private String lop_207;
    private String khoaHoc_207;
    private String kyHoc_207;

    public HocSinh() {
    }

    public HocSinh(String hoTen_207, String lop_207, String khoaHoc_207, String kyHoc_207) {
        this.hoTen_207 = hoTen_207;
        this.lop_207 = lop_207;
        this.khoaHoc_207 = khoaHoc_207;
        this.kyHoc_207 = kyHoc_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap lop: ");
        lop_207 = sc_207.nextLine();
        System.out.print("\tNhap khoa hoc: ");
        khoaHoc_207 = sc_207.nextLine();
        System.out.print("\tNhap ky hoc: ");
        kyHoc_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tLop: "+lop_207);
        System.out.println("\tKhoa hoc: "+khoaHoc_207);
        System.out.println("\tKy hoc: "+kyHoc_207);
    }

    public String getLop() {
        return lop_207;
    }
    
    
    
}
