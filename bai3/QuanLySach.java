package bai3;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> dstl_207;
    
    public QuanLySach(){
        dstl_207 = new ArrayList<TaiLieu>(10);
    }
    
    public void themTaiLieu(TaiLieu tl_207){
        dstl_207.add(tl_207);
    }
    
    public void nhapDSTL(Scanner sc_207){
        int luaChon_207;
        String stop_207;
        TaiLieu tl_207;
        do
        {
            System.out.print("Chon tai lieu (1.Sach, 2.Tap chi, 3.Bao): ");
            luaChon_207 = sc_207.nextInt();
            sc_207.nextLine();
            switch(luaChon_207){
                case 1:
                    tl_207 = new Sach();
                    break;
                case 2:
                    tl_207 = new TapChi();
                    break;
                case 3:
                    tl_207 = new Bao();
                    break;
                default:
                    tl_207 = new Sach();
                    break;
            }
            tl_207.nhapThongTin(sc_207);
            themTaiLieu(tl_207);
            System.out.print("\tBan co muon nhap nua khong? (c/k) ");
            stop_207 = sc_207.nextLine();
        }  
        while(stop_207.equals("c"));
    }
    
    public void timKiemMaTL(String maTL_207){
        for (TaiLieu tl_207 : dstl_207){
            if(maTL_207.equals(tl_207.getMaTaiLieu())){
                tl_207.hienThiThongTin();
            }
        }   
    }
    
    public void timKiemLoaiTL(String loaiTL_207){
        for (TaiLieu tl_207 :dstl_207){
            if(loaiTL_207.equals("Sach")&&(tl_207 instanceof Sach)){
                tl_207.hienThiThongTin();
            } else if (loaiTL_207.equals("TapChi")&&(tl_207 instanceof TapChi)){
                tl_207.hienThiThongTin();
            } else if (loaiTL_207.equals("Bao")&&(tl_207 instanceof Bao)){
                tl_207.hienThiThongTin();
            }
        }
    }
}
