package quanlytailieu;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> danhSachTaiLieu248 = new ArrayList<>();
    private Scanner scanner248 = new Scanner(System.in);

    public void nhapTaiLieu248() {
        System.out.println("Chọn loại tài liệu: 1.Sách  2.Tạp chí  3.Báo");
        int loai = Integer.parseInt(scanner248.nextLine());

        System.out.print("Nhập mã tài liệu: ");
        String ma = scanner248.nextLine();
        System.out.print("Nhập tên nhà xuất bản: ");
        String nxb = scanner248.nextLine();
        System.out.print("Nhập số bản phát hành: ");
        int soban = Integer.parseInt(scanner248.nextLine());

        switch (loai) {
            case 1:
                System.out.print("Nhập tên tác giả: ");
                String tacGia = scanner248.nextLine();
                System.out.print("Nhập số trang: ");
                int soTrang = Integer.parseInt(scanner248.nextLine());
                danhSachTaiLieu248.add(new Sach(ma, nxb, soban, tacGia, soTrang));
                break;
            case 2:
                System.out.print("Nhập số phát hành: ");
                int soPhatHanh = Integer.parseInt(scanner248.nextLine());
                System.out.print("Nhập tháng phát hành: ");
                int thang = Integer.parseInt(scanner248.nextLine());
                danhSachTaiLieu248.add(new TapChi(ma, nxb, soban, soPhatHanh, thang));
                break;
            case 3:
                System.out.print("Nhập ngày phát hành: ");
                String ngay = scanner248.nextLine();
                danhSachTaiLieu248.add(new Bao(ma, nxb, soban, ngay));
                break;
            default:
                System.out.println("Loại không hợp lệ!");
        }
    }

    public void timKiemTheoLoai248(String loai) {
        for (TaiLieu tl : danhSachTaiLieu248) {
            if ((loai.equalsIgnoreCase("sach") && tl instanceof Sach)
                    || (loai.equalsIgnoreCase("tapchi") && tl instanceof TapChi)
                    || (loai.equalsIgnoreCase("bao") && tl instanceof Bao)) {
                tl.hienThiThongTin248();
                System.out.println("------------------");
            }
        }
    }

    public void timKiemTheoMa248(String ma) {
        for (TaiLieu tl : danhSachTaiLieu248) {
            if (tl.getMaTaiLieu248().equalsIgnoreCase(ma)) {
                tl.hienThiThongTin248();
                return;
            }
        }
        System.out.println("Không tìm thấy tài liệu có mã: " + ma);
    }

    public static void main(String[] args) {
        QuanLySach ql = new QuanLySach();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập tài liệu");
            System.out.println("2. Tìm kiếm theo loại");
            System.out.println("3. Tìm kiếm theo mã");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    ql.nhapTaiLieu248();
                    break;
                case 2:
                    System.out.print("Nhập loại cần tìm (sach/tapchi/bao): ");
                    String loai = sc.nextLine();
                    ql.timKiemTheoLoai248(loai);
                    break;
                case 3:
                    System.out.print("Nhập mã tài liệu cần tìm: ");
                    String ma = sc.nextLine();
                    ql.timKiemTheoMa248(ma);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
