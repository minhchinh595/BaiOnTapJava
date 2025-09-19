package bai6;

import java.util.ArrayList;
import java.util.Scanner;


public class KhachSan {
    private ArrayList<KhachTro> ds_207;
    
    public KhachSan(){
        ds_207 = new ArrayList<KhachTro>(10);
    } 
    
    public void themKhachTro(KhachTro kt_207){
        ds_207.add(kt_207);
    }
    
    public void nhapDanhSach(Scanner sc_207){
        KhachTro khach_207;
        System.out.print("Nhap vao so luong khach: ");
        int n_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.println("Nhap vao danh sach khach tro: ");
        for(int i =0; i<n_207;i++){
            System.out.println("Khach tro thu "+(i+1)+" la: ");
            khach_207 = new KhachTro();
            khach_207.nhapThongTin(sc_207);
            themKhachTro(khach_207);
        }
    }
    
    public void hienThiDanhSach(){
        for(KhachTro khach_207 : ds_207){
            khach_207.hienThiThongTin();
        }
    }
    
    public double tinhTien(int CMND_207){
        double tien_207 = 0;
        for(KhachTro khach_207 : ds_207){
            if(khach_207.getCMND()==CMND_207){
                tien_207 = khach_207.getSoNgayTro() * khach_207.getGiaPhong();
            }
        }
        return tien_207;
    }
}
