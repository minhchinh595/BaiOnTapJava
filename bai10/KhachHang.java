package bai10;

import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo_207;
	protected int soNha_207;
	protected String maCongTo_207;

	public KhachHang() {

	}

	public KhachHang(String tenChuHo_207, int soNha_207, String maCongTo_207) {
		this.tenChuHo_207 = tenChuHo_207;
		this.soNha_207 = soNha_207;
		this.maCongTo_207 = maCongTo_207;
	}

	public void nhapThongTin(Scanner sc_207) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_207 = sc_207.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_207 = sc_207.nextInt();
		sc_207.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_207 = sc_207.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_207);
		System.out.println("\tSo nha: " + soNha_207);
		System.out.println("\tMa cong to: " + maCongTo_207);
	}
}
