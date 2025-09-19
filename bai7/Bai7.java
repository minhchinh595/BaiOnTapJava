
package bai7;

import java.util.Scanner;


public class Bai7 {

    public static void main(String[] args) {
        Scanner sc_207 = new Scanner(System.in);
        QLHS list_207 = new QLHS();
        list_207.nhapDanhSachHS(sc_207);
        System.out.print("Nhung hoc sinh sinh nam 1985 va que o Thai Nguyen la: ");
        list_207.timKiemThongTin(1985, "Thai Nguyen");
        System.out.println("Nhung hoc sinh cua lop 10A1 la: ");
        list_207.timKiemThongTin("10A1");
        sc_207.close();
    }
    
}
