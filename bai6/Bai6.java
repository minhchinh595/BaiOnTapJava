package bai6;

import java.util.Scanner;


public class Bai6 {
    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        KhachSan ql_207 = new KhachSan();
        ql_207.nhapDanhSach(sc_207);
        System.out.print("Nhap vao khach tro can tinh tien: ");
        int cmnd_207 = sc_207.nextInt();
        System.out.println("Tong tien la: "+ql_207.tinhTien(cmnd_207));
        sc_207.close();
    }
    
}
