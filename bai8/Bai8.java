package bai8;

import java.util.Scanner;

public class Bai8 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        QuanLy ql_207 = new QuanLy();
        ql_207.nhapDanhSach(sc_207);
        System.out.println("Danh sach nhung can bo co luong >= 8 trieu la: ");
        ql_207.timKiem(8000000);
        sc_207.close();
    }
    
}
