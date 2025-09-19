package bai10;

import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi_207;
	private int chiSoCu_207;
	private double tien_207;

	public BienLai() {

	}

	public BienLai(int chiSoMoi_207, int chiSoCu_207, double tien_207) {
		this.chiSoMoi_207 = chiSoMoi_207;
		this.chiSoCu_207 = chiSoCu_207;
		this.tien_207 = tien_207;
	}

	public BienLai(String tenChuHo_207, int chiSoMoi_207, int chiSoCu_207, double tien_207) {
		this.tenChuHo_207 = tenChuHo_207;
		this.chiSoMoi_207 = chiSoMoi_207;
		this.chiSoCu_207 = chiSoCu_207;
		this.tien_207 = tien_207;
	}

	public void nhapThongTin(Scanner sc_207) {
		super.nhapThongTin(sc_207);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_207 = sc_207.nextInt();
		sc_207.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_207 = sc_207.nextInt();
		sc_207.nextLine();
		tien_207 = (chiSoMoi_207 - chiSoCu_207) * 750;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_207);
		System.out.println("\tChi so cu: " + chiSoCu_207);
		System.out.println("\tTien: : " + tien_207);
	}
}
