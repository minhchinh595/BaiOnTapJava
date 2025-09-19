package bai4;

import java.util.Scanner;


public class KhoiA extends ThiSinh {
    private String mon1_207;
    private String mon2_207;
    private String mon3_207;

    public KhoiA() {
    }

    public KhoiA(String mon1_207, String mon2_207, String mon3_207) {
        this.mon1_207 = mon1_207;
        this.mon2_207 = mon2_207;
        this.mon3_207 = mon3_207;
    }
    
    public void nhapThongTin(Scanner sc_207){
        super.nhapThongTin(sc_207);
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tTo hop mon thi: "+mon1_207+" - "+mon2_207+" - "+mon3_207);
    }
    
}
