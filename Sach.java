package quanlytailieu;

public class Sach extends TaiLieu {
    private String tenTacGia248;
    private int soTrang248;

    public Sach(String maTaiLieu248, String tenNhaXuatBan248, int soBanPhatHanh248,
                String tenTacGia248, int soTrang248) {
        super(maTaiLieu248, tenNhaXuatBan248, soBanPhatHanh248);
        this.tenTacGia248 = tenTacGia248;
        this.soTrang248 = soTrang248;
    }

    @Override
    public void hienThiThongTin248() {
        super.hienThiThongTin248();
        System.out.println("Tên tác giả: " + tenTacGia248);
        System.out.println("Số trang: " + soTrang248);
    }
}
