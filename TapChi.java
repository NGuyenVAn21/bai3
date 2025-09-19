package quanlytailieu;

public class TapChi extends TaiLieu {
    private int soPhatHanh248;
    private int thangPhatHanh248;

    public TapChi(String maTaiLieu248, String tenNhaXuatBan248, int soBanPhatHanh248,
                  int soPhatHanh248, int thangPhatHanh248) {
        super(maTaiLieu248, tenNhaXuatBan248, soBanPhatHanh248);
        this.soPhatHanh248 = soPhatHanh248;
        this.thangPhatHanh248 = thangPhatHanh248;
    }

    @Override
    public void hienThiThongTin248() {
        super.hienThiThongTin248();
        System.out.println("Số phát hành: " + soPhatHanh248);
        System.out.println("Tháng phát hành: " + thangPhatHanh248);
    }
}
