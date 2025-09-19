package bai8;

import java.util.Scanner;

public class Nguoi {
    protected String hoTen_207;
    protected String ngaySinh_207;
    protected String queQuan_207;

    public Nguoi() {
    }

    public Nguoi(String hoTen_207, String ngaySinh_207, String queQuan_207) {
        this.hoTen_207 = hoTen_207;
        this.ngaySinh_207 = ngaySinh_207;
        this.queQuan_207 = queQuan_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap ho ten: ");
        hoTen_207 = sc_207.nextLine();
        System.out.print("\tNhap ngay sinh: ");
        ngaySinh_207 = sc_207.nextLine();
        System.out.print("\tNhap que quan: ");
        queQuan_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_207);
        System.out.println("\tNgay sinh: "+ngaySinh_207);
        System.out.println("\tQue quan: "+queQuan_207);
    }
}
