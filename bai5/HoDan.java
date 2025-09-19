package bai5;

import java.util.Date;
import java.util.Scanner;


public class HoDan extends Nguoi {
    private int soNguoi_207;
    private int soNha_207;
    private Nguoi[] list_207;

    public HoDan() {
        list_207 = new Nguoi[10];
    }

    public HoDan(int soNguoi_207, int soNha_207, String hoTen_207, Date ngaySinh_207, String ngheNghiep_207) {
        super(hoTen_207, ngaySinh_207, ngheNghiep_207);
        this.soNguoi_207 = soNguoi_207;
        this.soNha_207 = soNha_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap so nguoi: ");
        soNguoi_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.print("\tNhap so nha: ");
        soNha_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("\tNhap thong tin cho tung nguoi trong ho: ");
        for(int i = 0; i<soNguoi_207;i++){
            System.out.print("Nguoi thu "+(i+1)+" la: ");
            list_207[i]=new Nguoi();
            list_207[i].nhapThongTin(sc_207);
        }
    }
    
    public void hienThiThongTin(){
        System.out.println("\tSo nha: "+soNha_207);
        System.out.println("\tSo nguo: "+soNguoi_207);
        System.out.println("\tThong tin cua tung nguoi trong gia dinh: ");
        for(int i=0;i<soNguoi_207;i++){
            System.out.println("\tNguoi thu "+(i+1)+" la: ");
            list_207[i].hienThiThongTin();
        }
    }
    
    public Nguoi[] getList(){
        return list_207;
    }

    public int getSoNguoi() {
        return soNguoi_207;
    }
    
    
}
