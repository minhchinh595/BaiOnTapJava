package bai2;

import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        QLCB qlcb_207 = new QLCB();
        qlcb_207.nhapDS(sc_207);
        System.out.print("Nhap vao ho ten can tim kiem: ");
        String hoTen_207 = sc_207.nextLine();
        qlcb_207.timKiemTheoTen(hoTen_207);
    }
    
}
