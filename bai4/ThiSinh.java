package bai4;

import java.util.Scanner;


public class ThiSinh {
    private int SBD_207;
    private String hoTen_207;
    private String diaChi_207;
    private String dienUuTien_207;

    public ThiSinh() {
    }

    public ThiSinh(int SBD_207, String hoTen_207, String diaChi_207, String dienUuTien_207) {
        this.SBD_207 = SBD_207;
        this.hoTen_207 = hoTen_207;
        this.diaChi_207 = diaChi_207;
        this.dienUuTien_207 = dienUuTien_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap so bao danh: ");
        SBD_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.print("\tNhap ho ten: ");
        hoTen_207 = sc_207.nextLine();
        System.out.print("\tNhap dia chi: ");
        diaChi_207 = sc_207.nextLine();
        System.out.print("\tNhap dien uu tien: ");
        dienUuTien_207 = sc_207.nextLine();
    }
    
    public void hienThiThongTin(){
        System.out.println("\tSo bao danh: "+SBD_207);
        System.out.println("\tHo ten: "+hoTen_207);
        System.out.println("\tDia chi: "+diaChi_207);
        System.out.println("\tDien uu tien: "+dienUuTien_207);
    }

    public int getSBD() {
        return SBD_207;
    }
    
    
}
