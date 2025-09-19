package bai8;

import java.util.Scanner;


public class CBGV extends Nguoi{
    private double luongCung_207;
    private double thuong_207;       
    private double phat_207;
    private double luongThucLinh_207;

    public CBGV() {
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap luong cung: ");
        luongCung_207 = sc_207.nextDouble();
        sc_207.nextLine();
        System.out.print("\tNhap thuong: ");
        thuong_207 = sc_207.nextDouble();
        sc_207.nextLine();
        System.out.print("\tNhap phat: ");
        phat_207 = sc_207.nextDouble();
        sc_207.nextLine();
        luongThucLinh_207=luongCung_207+thuong_207-phat_207;
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tLuong cung: "+luongCung_207);
        System.out.println("\tThuong: "+thuong_207);
        System.out.println("\tPhat: "+phat_207);
        System.out.println("\tLuong thuc linh: "+luongThucLinh_207);
    }

    public double getLuongThucLinh() {
        return luongThucLinh_207;
    }
    
    
}
