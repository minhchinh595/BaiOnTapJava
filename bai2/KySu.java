package bai2;

import java.util.Scanner;

public class KySu extends CanBo {
    private String nganhDaoTao_207;

    public KySu() {
    }

    public KySu(String nganhDaoTao_207, String hoTen_207, String ngaySinh_207, String gioiTinh_207, String diaChi_207) {
        super(hoTen_207, ngaySinh_207, gioiTinh_207, diaChi_207);
        this.nganhDaoTao_207 = nganhDaoTao_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.println("\tNhap nganh dao tao: ");
        nganhDaoTao_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tNganh dao tao: "+nganhDaoTao_207);
    }
}
