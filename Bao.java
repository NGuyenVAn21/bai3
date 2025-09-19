package quanlytailieu;

public class Bao extends TaiLieu {
    private String ngayPhatHanh248;

    public Bao(String maTaiLieu248, String tenNhaXuatBan248, int soBanPhatHanh248,
               String ngayPhatHanh248) {
        super(maTaiLieu248, tenNhaXuatBan248, soBanPhatHanh248);
        this.ngayPhatHanh248 = ngayPhatHanh248;
    }

    @Override
    public void hienThiThongTin248() {
        super.hienThiThongTin248();
        System.out.println("Ngày phát hành: " + ngayPhatHanh248);
    }
}
