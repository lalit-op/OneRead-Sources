package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class RI implements QZ {
    public static String[] A01 = {"uB1RC", "E7rLPB8klTW5J9FjuULp7NzB4AWE19Zm", "BGfRoGqubHgomR1aknLAm7BQoVqY9Rjo", "2aqRDajB7mkFiu8JUeuEjEkcXKsGj4gd", "YPIu8FWl8tmTV", "O2dNNTCX3dr0fdBVB7HhwqWACslxe6aK", "WKmspm9NaQlidgYEldSczPSkp8W1cJlS", "CDbKVWoo3Luj5aOlcVCk0HC1kDrFWNgV"};
    public final /* synthetic */ P5 A00;

    public RI(P5 p10) {
        this.A00 = p10;
    }

    @Override // com.facebook.ads.redexgen.X.QZ
    public final void ADe() {
        if (this.A00.A02 != null) {
            P5 p10 = this.A00;
            if (A01[3].charAt(8) == 'm') {
                throw new RuntimeException();
            }
            A01[3] = "G62o5XZ8JRlbj2NUyH9KkdSeUCUXeXTA";
            p10.A02.A3t(this.A00.A03.A7d());
        }
    }

    @Override // com.facebook.ads.redexgen.X.QZ
    public final void ADg(C0880Qb c0880Qb) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c0880Qb != null && c0880Qb.A00()) {
            InterfaceC0759Lj interfaceC0759Lj = this.A00.A02;
            P5 p10 = this.A00;
            if (A01[5].length() == 14) {
                throw new RuntimeException();
            }
            A01[1] = "MYgqySdSEunU6EGhIZ8lv2VKjJmAUpiH";
            interfaceC0759Lj.A3t(p10.A03.A7e());
            return;
        }
        this.A00.A02.A3t(this.A00.A03.A7d());
    }
}
