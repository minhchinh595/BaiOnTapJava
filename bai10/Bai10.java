package bai10;

import java.util.Scanner;

public class Bai10 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
	QuanLy ql_207 = new QuanLy();
	ql_207.nhapDanhSach(sc_207);
	System.out.println("Danh sach bien lai cua cac ho gia dinh la:");
	ql_207.hienThiDanhSach();
	sc_207.close();
    }
    
}
