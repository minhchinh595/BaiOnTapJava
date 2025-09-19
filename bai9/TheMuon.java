package bai9;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;


public class TheMuon extends SinhVien {
    private int soMuon_207;
    private Date ngayMuon_207;
    private Date hanTra_207;
    private String soHieu_207;

    public TheMuon() {
    }

    public TheMuon(int soMuon_207, Date ngayMuon_207, String soHieu_207) {
        this.soMuon_207 = soMuon_207;
        this.ngayMuon_207 = ngayMuon_207;
        this.soHieu_207 = soHieu_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
        System.out.print("\tNhap so muon: ");
        soMuon_207 = sc_207.nextInt();
        sc_207.nextLine();
        System.out.print("\tNhap ngay muon: ");
        String strNgayMuon = sc_207.nextLine();
        ngayMuon_207 = strToDate(strNgayMuon);
        String strNgayTra = "31-12-2020";
        hanTra_207 = strToDate(strNgayTra);
        
        System.out.println("\tNhap so hieu: ");
        soHieu_207 = sc_207.nextLine();
    }
    
    private Date strToDate(String strNgayMuon){
        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = sdf.parse(strNgayMuon);
        } catch (ParseException e) {
            System.out.println("Loi dinh dang ngay thang !");
        }
        return date;
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tSo phieu muon: "+soMuon_207);
        System.out.println("\tNgay muon: "+ngayMuon_207);
        System.out.println("\tHan tra: "+hanTra_207);
        System.out.println("\tSo hieu: "+soHieu_207);
    }

    public Date getHanTra() {
        return hanTra_207;
    }
    
    
}
