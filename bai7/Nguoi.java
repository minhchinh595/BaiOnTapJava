package bai7;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;


public class Nguoi {
    protected String hoTen_207;
    protected Date ngaySinh_207;
    protected String queQuan_207;

    public Nguoi() {
    }

    public Nguoi(String hoTen_207, Date ngaySinh_207, String queQuan_207) {
        this.hoTen_207 = hoTen_207;
        this.ngaySinh_207 = ngaySinh_207;
        this.queQuan_207 = queQuan_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        System.out.print("\tNhap ho ten: ");
        hoTen_207 = sc_207.nextLine();
        System.out.print("\tNhap ngay sinh: ");
        String strDate = sc_207.nextLine();
        ngaySinh_207  = strToDate(strDate);
        System.out.print("\tNhap que quan: ");
        queQuan_207 = sc_207.nextLine();
    }
    
    private Date strToDate(String strDate){
        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = sdf.parse(strDate);
        } catch (ParseException e) {
            System.out.println("Loi dinh dang ngay thang !");
        }
        return date;
    }
    
    public void hienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_207);
        System.out.println("\tNgay sinh: "+ngaySinh_207);
        System.out.println("\tQue quan: "+queQuan_207);
    }

    public String getQueQuan() {
        return queQuan_207;
    }

    public Date getNgaySinh() {
        return ngaySinh_207;
    }
    
    
}
