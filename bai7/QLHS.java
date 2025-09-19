package bai7;

import java.util.ArrayList;
import java.util.Scanner;


public class QLHS {
    private ArrayList<HocSinh> dshs_207;
    
    public QLHS(){
        dshs_207 = new ArrayList<HocSinh>(10);
    }
    
    public void themHS(HocSinh hs_207){
        dshs_207.add(hs_207);
    }
    
    public void nhapDanhSachHS(Scanner sc_207){
        HocSinh hs_207;
        System.out.print("Nhap vao so luong hoc sinh: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("Nhap thong tin cho hoc sinh trong danh sach: ");
        for(int i = 0; i<n_207; i++){
            System.out.println("\tHoc sinh thu "+(i+1)+" la: ");
            hs_207 = new HocSinh();
            hs_207.nhapThongTin(sc_207);
            themHS(hs_207);
        }
    }
    
    public void hienThiDanhSach(){
        int n_207 =dshs_207.size();
        for(int i=0;i<n_207;i++){
            System.out.println("\tHoc sinh thu "+(i+1)+" la: ");
            dshs_207.get(i).hienThiThongTin();
        }
    }
    
    public void timKiemThongTin(int nam_207, String que_207){
        for(HocSinh hs_207 : dshs_207){
            if((hs_207.getNgaySinh().getYear()+1900 == nam_207 )&& (que_207.equals(hs_207.getQueQuan()))){
                hs_207.hienThiThongTin();
            }
        }
    }
    
    public void timKiemThongTin(String lop_207){
        for(HocSinh hs_207 : dshs_207){
            if(lop_207.equals(hs_207.getLop())){
                hs_207.hienThiThongTin();
            }
        }
    }
    
}
