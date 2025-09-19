package bai5;

import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        KhuPho kp_207 = new KhuPho();
        kp_207.nhapDanhSach(sc_207);
        System.out.println("Danh sach ho dan co nguoi 80 tuoi la: ");
        kp_207.timKiemThongTin();
    }
}
