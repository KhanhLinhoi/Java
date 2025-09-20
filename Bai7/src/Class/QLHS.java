package Class;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Scanner;

public class QLHS {
    private ArrayList<HocSinh> dshs_116;

    public QLHS() {
        dshs_116 = new ArrayList<HocSinh>(10);
    }

    public void themHS(HocSinh hs_116) {
        dshs_116.add(hs_116);
    }

    public void nhapDanhSachHS(Scanner sc_116) {
        HocSinh hs_116;

        System.out.print("Nhap vao so luong hoc sinh: ");
        int n_116 = sc_116.nextInt();
        sc_116.nextLine();

        System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
        for (int i_116 = 0; i_116 < n_116; i_116++) {
            System.out.println("\tHoc sinh thu " + (i_116 + 1) + " la:");

            hs_116 = new HocSinh();
            hs_116.nhapThongTin(sc_116);

            themHS(hs_116);
        }
    }

    public void hienThiDanhSach() {
        int n_116 = dshs_116.size();
        for (int i_116 = 0; i_116 < n_116; i_116++) {
            System.out.println("\tHoc sinh thu " + (i_116 + 1) + " la:");
            dshs_116.get(i_116).hienThiThongTin();
        }
    }

    public void timKiemThongTin(int nam_116, String que_116) {
        for (HocSinh hs_116 : dshs_116) {
            Calendar cal_116 = Calendar.getInstance();
            cal_116.setTime(hs_116.getNgaySinh());
            int year_116 = cal_116.get(Calendar.YEAR);

            if (year_116 == nam_116 && 
            	    hs_116.getQueQuan().toLowerCase().contains(que_116.toLowerCase())) {
            	    hs_116.hienThiThongTin();
            	}

        }
    }

    public void timKiemThongTin(String lop_116) {
        for (HocSinh hs_116 : dshs_116) {
            if (lop_116.equalsIgnoreCase(hs_116.getLop())) {
                hs_116.hienThiThongTin();
            }
        }
    }
}
