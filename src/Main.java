import java.util.Random;
import java.util.Scanner;

abstract class HinhHoc {
    public abstract double tinhChuVi();
    public abstract double tinhDienTich();
    public abstract void xuat();
}

class Elipse extends HinhHoc {
    protected double a, b;

    public Elipse(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double tinhChuVi() {
        return Math.PI * (3*(a+b) - Math.sqrt((3*a+b)*(a+3*b)));
    }

    @Override
    public double tinhDienTich() {
        return Math.PI * a * b;
    }

    @Override
    public void xuat() {
        System.out.println("Elipse (a = " + a + ", b = " + b + ")");
        System.out.println("Chu vi = " + tinhChuVi());
        System.out.println("Dien tich = " + tinhDienTich());
    }
}

class HinhTron extends Elipse {
    public HinhTron(double r) {
        super(r, r);
    }

    @Override
    public void xuat() {
        System.out.println("Hinh Tron (r = " + a + ")");
        System.out.println("Chu vi = " + tinhChuVi());
        System.out.println("Dien tich = " + tinhDienTich());
    }
}

class HinhChuNhat extends HinhHoc {
    protected double cDai, cRong;

    public HinhChuNhat(double dai, double rong) {
        this.cDai = dai;
        this.cRong = rong;
    }

    @Override
    public double tinhChuVi() {
        return 2 * (cDai + cRong);
    }

    @Override
    public double tinhDienTich() {
        return cDai * cRong;
    }

    @Override
    public void xuat() {
        System.out.println("Hinh Chu Nhat (chieu dai = " + cDai + ", chieu rong = " + cRong + ")");
        System.out.println("Chu vi = " + tinhChuVi());
        System.out.println("Dien tich = " + tinhDienTich());
    }
}

class HinhVuong extends HinhChuNhat {
    public HinhVuong(double canh) {
        super(canh, canh);
    }

    @Override
    public void xuat() {
        System.out.println("Hinh Vuong (canh = " + cDai + ")");
        System.out.println("Chu vi = " + tinhChuVi());
        System.out.println("Dien tich = " + tinhDienTich());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Nhap N: ");
        int N = scanner.nextInt();
        HinhHoc[] ds = new HinhHoc[N];

        for (int i = 0; i < N; i++) {
            int loaiHinh = random.nextInt(4);
            double x = random.nextDouble() * 10 + 1;
            double y = random.nextDouble() * 10 + 1;
            switch (loaiHinh) {
                case 0:
                    ds[i] = new Elipse(x, y);
                    break;
                case 1:
                    ds[i] = new HinhTron(x);
                    break;
                case 2:
                    ds[i] = new HinhChuNhat(x, y);
                    break;
                case 3:
                    ds[i] = new HinhVuong(x);
                    break;
            }
        }

        double maxChuVi = ds[0].tinhChuVi();
        double maxDienTich = ds[0].tinhDienTich();
        System.out.println("Xuat danh sach hinh:");
        for (int i = 0; i < N; i++) {
            ds[i].xuat();
            System.out.println();
            maxChuVi = Math.max(maxChuVi, ds[i].tinhChuVi());
            maxDienTich = Math.max(maxDienTich, ds[i].tinhDienTich());
        }
        System.out.println("Chu vi lon nhat = " + maxChuVi);
        System.out.println("Dien tich lon nhat = " + maxDienTich);
    }
}