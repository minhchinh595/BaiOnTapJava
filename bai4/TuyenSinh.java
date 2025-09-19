package bai4;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> dsts_207;
    
    public TuyenSinh(){
        dsts_207 = new ArrayList<ThiSinh>(10);
    }
    
    public void themThiSinh(ThiSinh ts_207){
        dsts_207.add(ts_207);
    }
    
    public void nhapDanhSach(Scanner sc_207){
        ThiSinh ts_207;
        int luaChon_207;
        System.out.println("Nhap vao so luong thi sinh: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        
        for(int i=0; i<n_207; i++){
            System.out.println("Thi sinh thuoc khoi nao (1. KhoiA, 2.KhoiB, 3.KhoiC): ");
            luaChon_207 = sc_207.nextInt();
            
            switch(luaChon_207){
                case 1:
                    ts_207 = new KhoiA("Toan","Ly","Hoa");
                    break;
                case 2:
                    ts_207 = new KhoiB("Toan","Hoa","Sinh");
                    break;
                case 3:
                    ts_207 = new KhoiC("Van","Su","Dia");
                    break;    
                default:
                    ts_207 = new KhoiA("Toan","Ly","Hoa");
                    break;
            }
            ts_207.nhapThongTin(sc_207);
            themThiSinh(ts_207);
        }
    }
    
    public void hienThiDanhSach(){
        int n = dsts_207.size();
        for(int i=0;i<n;i++){
            System.out.println("Thi sinh thu "+i+1+" :");
            dsts_207.get(i).hienThiThongTin();
        }
    }
    
    public void timKiemTheoSBD(int SBD_207){
        for(ThiSinh ts_207 : dsts_207){
            if(ts_207.getSBD() == SBD_207)
                ts_207.hienThiThongTin();
        }
    }
}
