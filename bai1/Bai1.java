package bai1;

import java.util.Scanner;


public class Bai1 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        PhanSo ps1_207 = new PhanSo();
        PhanSo ps2_207 = new PhanSo();
        PhanSo psTong_207 = new PhanSo();
        
        System.out.println("Nhap vao phan so thu nhat: ");
        ps1_207.nhapPS(sc_207);
        System.out.println("Nhap vao phan so thu hai: ");
        ps2_207.nhapPS(sc_207);
        psTong_207 = ps1_207.congPS(ps2_207);
        
        System.out.println("Phan so thu nhat: ");
        ps1_207.hienThiPS();
        System.out.println("Phan so thu hai: ");
        ps2_207.hienThiPS();
        System.out.println("Phan so tong sau khi toi gian: ");
        psTong_207.toiGianPS();
        psTong_207.hienThiPS();
        sc_207.close();
    }
    
}
