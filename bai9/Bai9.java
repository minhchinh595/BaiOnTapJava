package bai9;

import java.util.Scanner;


public class Bai9 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        QuanLy ql_207 = new QuanLy();
        ql_207.nhapDanhSach(sc_207);
        System.out.println("Danh sach sinh vien tra sach vao cuoi thang: ");
        ql_207.hienThiDanhSachTraCuoiThang();
        sc_207.close();
        
    }
    
}
