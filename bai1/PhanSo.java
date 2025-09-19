package bai1;

import java.util.Scanner;

public class PhanSo {
    private int tuSo_207;
    private int mauSo_207;
    
    public PhanSo() {
        tuSo_207 = 0;
        mauSo_207 = 1;
    }
    
    public PhanSo(int tuSo_207, int mauSo_207){
        this.tuSo_207 = tuSo_207;
        this.mauSo_207 = mauSo_207;
    }
    
    public void nhapPS(Scanner sc_207){
        int a_207;
        int b_207;
        do
        {
            System.out.println("Nhap vao tu so: ");
            a_207 = sc_207.nextInt();
            System.out.println("Nhap vao mau so: ");
            b_207 = sc_207.nextInt();
            if(b_207==0){
                System.out.println("Mau so bang 0. Hay nhap lai!");
            } else{
                tuSo_207 = a_207;
                mauSo_207 = b_207;
            }
        }  
        while(b_207==0);
    }
    
    public void hienThiPS(){
        if(tuSo_207*mauSo_207<0){
            System.out.println("\t-"+Math.abs(tuSo_207)+"/"+Math.abs(mauSo_207));
        } else{
            System.out.println("\t"+Math.abs(tuSo_207)+"/"+Math.abs(mauSo_207));
        }
    }
    
    public PhanSo congPS(PhanSo ps2_207){
        int a_207 = tuSo_207*ps2_207.mauSo_207 + mauSo_207*ps2_207.tuSo_207;
        int b_207 = mauSo_207*ps2_207.mauSo_207;
        return new PhanSo(a_207,b_207);
    }
    
    public PhanSo truPS(PhanSo ps2_207){
        int a_207 = tuSo_207*ps2_207.mauSo_207 - mauSo_207*ps2_207.tuSo_207;
        int b_207 = mauSo_207*ps2_207.mauSo_207;
        return new PhanSo(a_207,b_207);
    }
    
    public PhanSo nhanPS(PhanSo ps2_207){
        int a_207 = tuSo_207*ps2_207.tuSo_207;
        int b_207 = mauSo_207*ps2_207.mauSo_207;
        return new PhanSo(a_207,b_207);
    }
    
    public PhanSo chiaPS(PhanSo ps2_207){
        int a_207 = tuSo_207*ps2_207.mauSo_207;
        int b_207 = mauSo_207*ps2_207.tuSo_207;
        return new PhanSo(a_207,b_207);
    }
    
    private int timUSCLN(int a_207, int b_207){
        int r_207 =a_207%b_207;
        while(r_207!=0){
            a_207=b_207;
            b_207=r_207;
            r_207=a_207%b_207;
        }
        return b_207;
    }
    
    public boolean ktpsToiGian(){
        if(timUSCLN(tuSo_207,mauSo_207)==1){
            return true;
        }
        return false;
    }
    
    public void toiGianPS(){
        int x_207 = timUSCLN(tuSo_207,mauSo_207);
        tuSo_207 = tuSo_207 /x_207;
        mauSo_207 = mauSo_207 /x_207;
        
    }
}
