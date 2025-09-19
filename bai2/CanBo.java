package bai2;

import java.util.Scanner;

public class CanBo {
    private String hoTen_207;
    private String ngaySinh_207;
    private String gioiTinh_207;
    private String diaChi_207;
    
    public CanBo(){};

    public CanBo(String hoTen_207, String ngaySinh_207, String gioiTinh_207, String diaChi_207) {
        this.hoTen_207 = hoTen_207;
        this.ngaySinh_207 = ngaySinh_207;
        this.gioiTinh_207 = gioiTinh_207;
        this.diaChi_207 = diaChi_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap ho ten: ");
        hoTen_207 = sc_207.nextLine();
        System.out.print("\tNhap ngay sinh(dd/mm/yyyy): ");
        ngaySinh_207 = sc_207.nextLine();
        System.out.print("\tNhap gioi tinh: ");
        gioiTinh_207 = sc_207.nextLine();
        System.out.print("\tNhap dia chi: ");
        diaChi_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_207);
        System.out.println("\tNgay sinh: "+ngaySinh_207);
        System.out.println("\tGioi tinh: "+gioiTinh_207);
        System.out.println("\tDia chi: "+diaChi_207);
    }

    public String getHoTen() {
        return hoTen_207;
    }
    
    
}
