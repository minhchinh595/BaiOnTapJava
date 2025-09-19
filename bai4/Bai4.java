package bai4;

import java.util.Scanner;

public class Bai4 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        TuyenSinh dsts_207 = new TuyenSinh();
        System.out.println("Nhap vao danh sach thi sinh: ");
        dsts_207.nhapDanhSach(sc_207);
        System.out.println("Danh sach cac thi sinh tham gia du thi: ");
        dsts_207.hienThiDanhSach();
        System.out.print("Nhap so bao danh can tim: ");
        int SBD_207 = sc_207.nextInt();
        sc_207.nextLine();
        dsts_207.timKiemTheoSBD(SBD_207);
        sc_207.close();
    }
    
}
