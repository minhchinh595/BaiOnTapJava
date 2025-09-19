package bai10;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<BienLai> ds_207;

	public QuanLy() {
		ds_207 = new ArrayList<BienLai>(10);
	}

	public void themBienLai(BienLai bienLai_207) {
		ds_207.add(bienLai_207);
	}

	public void nhapDanhSach(Scanner sc_207) {
		BienLai bienLai_207;
		System.out.print("Nhap vao so luong bien lai: ");
		int n_207 = sc_207.nextInt();
		sc_207.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i = 0; i < n_207; i++) {
			System.out.println("Bien lai thu " + (i + 1) + " la:");
			bienLai_207 = new BienLai();
			bienLai_207.nhapThongTin(sc_207);

			themBienLai(bienLai_207);
		}
	}

	public void hienThiDanhSach() {
		for (int i = 0; i < ds_207.size(); i++) {
			System.out.println("Bien lai thu " + (i + 1) + " la:");
			ds_207.get(i).hienThiThongTin();
			System.out.println();
		}
	}
}
