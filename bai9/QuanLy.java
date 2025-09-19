package bai9;

import java.util.ArrayList;
import java.util.Scanner;


public class QuanLy {
    private ArrayList<TheMuon> ds_207;
    
    public QuanLy(){
        ds_207 = new ArrayList<TheMuon>(10);
    }
    
    public void themTheMuon(TheMuon theMuon_207){
        ds_207.add(theMuon_207);
    }
    
    public void nhapDanhSach(Scanner sc_207){
        TheMuon theMuon_207;
        System.out.print("Nhap vao so luong the muon: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("Nhap vao danh sach: ");
        for(int i = 0; i<n_207; i++){
            System.out.println("\tThe muon thu "+(i+1)+" la: ");
            theMuon_207 = new TheMuon();
            theMuon_207.nhapThongTin(sc_207);
            themTheMuon(theMuon_207);
        }
    }
    
    public void hienThiDanhSachTraCuoiThang() {
	for (TheMuon the_207 : ds_207) {
            if (the_207.getHanTra().getDate() == 31 || the_207.getHanTra().getDate() == 30) {
		the_207.hienThiThongTin();
            }
        }
    }
    

}
