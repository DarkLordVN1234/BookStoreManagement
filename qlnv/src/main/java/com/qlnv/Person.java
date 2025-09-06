package com.qlnv;

public class Person {
    private int kw;

    public int getKw() {
        return kw;
    }

    public void setKw(int kw) {
        this.kw = kw;
    }

    public int tinhTienDien() {
        int tiendien = 0;
        if (kw <= 100) {
            tiendien = kw * 80;
        } else if (kw > 100 && kw <= 200) {
            tiendien = 100 * 80 + (kw - 100) * 120;
        } else if (kw > 200 && kw <= 300) {
            tiendien = 100 * 80 + 100 * 120 + (kw - 200) * 200;
        } else if (kw > 300 && kw <= 500) {
            tiendien = 100 * 80 + 100 * 120 + 100 * 200 + (kw - 300) * 300;
        }
        return tiendien;
    }
}