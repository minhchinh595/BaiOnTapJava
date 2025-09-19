package bai3;

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        QuanLySach qls_207 = new QuanLySach();
        qls_207.nhapDSTL(sc_207);
        
        System.out.println("\n\nNhap vao loai tai lieu can tim: ");
        String loai_207 = sc_207.nextLine();
        qls_207.timKiemLoaiTL(loai_207);
        
        System.out.println("\n\nNhap vao ma tai lieu can tim: ");
        String ma_207 = sc_207.nextLine();
        qls_207.timKiemMaTL(ma_207);
        
        sc_207.close();
        
    }
    
}
