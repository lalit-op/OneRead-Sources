package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TD implements InterfaceC0757Lh {
    public static String[] A02 = {"9zQQ", "ignw1BD", "Iwiu", "Rj9759ruFeEHfZFHtC0tN77N", "Yw9WW67qBp7nurOongm62UMTZpj72Daq", "XdprQx2", "zMrI2nkZvee1EVY6Hu3DKwgaLEX6aHI5", "7LD9TnQa5MzlVBDCJJS9JW3wW2x"};
    public final /* synthetic */ C5F A00;
    public final /* synthetic */ T9 A01;

    public TD(T9 t10, C5F c5f) {
        this.A01 = t10;
        this.A00 = c5f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0757Lh
    public final void AAW() {
        this.A01.A0D.A04(EnumC0684Ih.A07, null);
        if (this.A01.A0a()) {
            return;
        }
        if (this.A01.A0X()) {
            this.A01.A0W(this.A00);
            return;
        }
        C5F c5f = this.A00;
        if (A02[7].length() != 27) {
            throw new RuntimeException();
        }
        A02[4] = "TQLH18Rv5MEOVOxcIrRMtSKcbgUrlpIS";
        c5f.finish(1);
    }
}
