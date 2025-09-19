package bai2;

import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> dscb_207;

    public QLCB(){
        dscb_207 = new ArrayList<CanBo>(10); 
    }
    
    public void themCB(CanBo cb_207){
        dscb_207.add(cb_207);
    }
    
    public void nhapDS(Scanner sc_207){
        CanBo cb_207;
        System.out.print("Nhap vao so luong can bo: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("\tNhap thong tin chi tiet: ");
        for(int i = 0; i<n_207; i++){
            System.out.println("\tLan nhap thu "+(i+1)+":");
            System.out.println("Chon can bo (1. Ky su, 2.Nhan vien, 3.Cong nhan): ");
            int luaChon_207 = sc_207.nextInt();
            sc_207.nextLine();
            
            cb_207 = new CanBo();
            
            switch(luaChon_207){
                case 1: 
                    cb_207 = new KySu();
                    break;
                case 2:
                    cb_207 = new NhanVien();
                    break;
                case 3: 
                    cb_207 = new CongNhan();
                    break;
                default:
                    cb_207 = new KySu();
                    break;
            }
            cb_207.nhapThongTin(sc_207);
            themCB(cb_207);
        }
    }
    
    public void timKiemTheoTen(String hoTen_207){
        for (CanBo cb_207 : dscb_207 ){
            if(hoTen_207.equals(cb_207.getHoTen())){
                cb_207.hienThiThongTin();
            }
        }
            
    }
}
