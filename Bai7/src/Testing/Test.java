package Testing;

import java.util.Scanner;
import Class.QLHS;

public class Test {
    public static void main(String[] args) {
        Scanner sc_116 = new Scanner(System.in);

        QLHS list_116 = new QLHS();

        list_116.nhapDanhSachHS(sc_116);

        System.out.println("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
        list_116.timKiemThongTin(1985, "Thai Nguyen");

        System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
        list_116.timKiemThongTin("10A1");

        sc_116.close();
    }
}
