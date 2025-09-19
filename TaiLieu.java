package quanlytailieu;

public class TaiLieu {
    protected String maTaiLieu248;
    protected String tenNhaXuatBan248;
    protected int soBanPhatHanh248;

    public TaiLieu(String maTaiLieu248, String tenNhaXuatBan248, int soBanPhatHanh248) {
        this.maTaiLieu248 = maTaiLieu248;
        this.tenNhaXuatBan248 = tenNhaXuatBan248;
        this.soBanPhatHanh248 = soBanPhatHanh248;
    }

    public String getMaTaiLieu248() {
        return maTaiLieu248;
    }

    public void hienThiThongTin248() {
        System.out.println("Mã tài liệu: " + maTaiLieu248);
        System.out.println("Nhà xuất bản: " + tenNhaXuatBan248);
        System.out.println("Số bản phát hành: " + soBanPhatHanh248);
    }
}
