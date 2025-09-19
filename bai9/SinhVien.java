package bai9;

import java.util.Scanner;


public class SinhVien {
    protected String hoTen_207;
    protected String maSV_207;
    protected String ngaySinh_207;
    protected String lop_207;

    public SinhVien() {
    }

    public SinhVien(String hoTen_207, String maSV_207, String ngaySinh_207, String lop_207) {
        this.hoTen_207 = hoTen_207;
        this.maSV_207 = maSV_207;
        this.ngaySinh_207 = ngaySinh_207;
        this.lop_207 = lop_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap ho ten: ");
        hoTen_207 = sc_207.nextLine();
        System.out.print("\tNhap ma SV: ");
        maSV_207 = sc_207.nextLine();
        System.out.print("\tNhap ngay sinh: ");
        ngaySinh_207 = sc_207.nextLine();
        System.out.print("\tNhap lop: ");
        lop_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_207);
        System.out.println("\tMa SV: "+maSV_207);
        System.out.println("\tNgay sinh: "+ngaySinh_207);
        System.out.println("\tLop: "+lop_207);
    }
}
