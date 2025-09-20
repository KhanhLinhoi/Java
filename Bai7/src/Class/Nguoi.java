package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
    // thuoc tinh
    protected String hoTen_116;
    protected Date ngaySinh_116;
    protected String queQuan_116;

    // ham khoi tao khong doi so
    public Nguoi() {
    }

    // ham khoi tao co doi so
    public Nguoi(String hoTen_116, Date ngaySinh_116, String queQuan_116) {
        this.hoTen_116 = hoTen_116;
        this.ngaySinh_116 = ngaySinh_116;
        this.queQuan_116 = queQuan_116;
    }

    // ham nhap vao thong tin
    public void nhapThongTin(Scanner sc_116) {
        System.out.print("\tNhap ho ten: ");
        hoTen_116 = sc_116.nextLine();

        System.out.print("\tNhap ngay sinh (dd-MM-yyyy): ");
        String strDate_116 = sc_116.nextLine();
        ngaySinh_116 = strToDate_116(strDate_116);

        System.out.print("\tNhap que quan: ");
        queQuan_116 = sc_116.nextLine();
    }

    private Date strToDate_116(String strDate_116) {
        Date date_116 = null;
        SimpleDateFormat sdf_116 = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date_116 = sdf_116.parse(strDate_116);
        } catch (ParseException e_116) {
            System.out.println("Loi dinh dang ngay thang!");
        }
        return date_116;
    }

    // ham hien thi
    public void hienThiThongTin() {
        SimpleDateFormat sdf_116 = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\tHo ten: " + hoTen_116);
        System.out.println("\tNgay sinh: " + sdf_116.format(ngaySinh_116));
        System.out.println("\tQue quan: " + queQuan_116);
    }

    public String getQueQuan() {
        return queQuan_116;
    }

    public Date getNgaySinh() {
        return ngaySinh_116;
    }
}
