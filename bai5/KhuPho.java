package bai5;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;


public class KhuPho {
    public ArrayList<HoDan> dshd_207;
    
    public KhuPho(){
        dshd_207 = new ArrayList<HoDan>(10);
    }
    
    public void themHoDan(HoDan hodan_207){
        dshd_207.add(hodan_207);
    }
    
    public void nhapDanhSach(Scanner sc_207){
        HoDan hoDan_207;
        System.out.print("Nhap vao so ho dan:");
        int soHoDan_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("Nhap vao thong tin cho tung ho dan: ");
        for(int i=0;i<soHoDan_207;i++){
            System.out.println("Ho dan thu "+(i+1)+" la: ");
            hoDan_207 = new HoDan();
            hoDan_207.nhapThongTin(sc_207);
            themHoDan(hoDan_207);
        }
    }
    
    public void hienThiDanhSach(){
        int n_207 = dshd_207.size();
        for(int i=0;i<n_207;i++){
            System.out.println("Ho dan thu "+(i+1)+" la: ");
            dshd_207.get(i).hienThiThongTin();
        }
    }
    
    public void timKiemThongTin(){
        Date now_207 = new Date();
        int namHienTai_207 = now_207.getYear()+1900;
        Nguoi[] dstv_207 = null;
        for(HoDan hoDan_207 : dshd_207){
            dstv_207 = hoDan_207.getList();
            for(int i=0;i<hoDan_207.getSoNguoi();i++){
                if(namHienTai_207 - (dstv_207[i].getNgaySinh().getYear()+1900)==80){
                    hoDan_207.hienThiThongTin();
                }
            }
        }
    }
}
