package bai8;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    private ArrayList<CBGV> ds_207;
    
    public QuanLy(){
        ds_207 = new ArrayList<CBGV>(10);
    }
    
    public void themCBGV(CBGV canBo_207){
        ds_207.add(canBo_207);
    }
    
    public void nhapDanhSach(Scanner sc_207){
        CBGV canBo_207;
        System.out.print("Nhap vao so luong can bo: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("Nhap vao danh sach: ");
        for(int i = 0; i<n_207; i++){
            System.out.println("\tCan bo thu "+(i+1)+" la: ");
            canBo_207 = new CBGV();
            canBo_207.nhapThongTin(sc_207);
            themCBGV(canBo_207);
        }
    }
    
    public void hienThiDanhSach(){
        for(CBGV cb_207 : ds_207){
            cb_207.hienThiThongTin();
        }
    }
    
    public void timKiem(double luong_207){
        for(CBGV cb_207 : ds_207){
            if(cb_207.getLuongThucLinh()>=luong_207){
                cb_207.hienThiThongTin();
            }
        }
    }
}
