package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NL extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C1122Zq A02;
    public final C1059Xc A03;
    public final InterfaceC0677Ia A04;
    public final InterfaceC0759Lj A05;

    public NL(C1059Xc c1059Xc, C1122Zq c1122Zq, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, int i10, int i11) {
        super(c1059Xc);
        this.A03 = c1059Xc;
        this.A02 = c1122Zq;
        this.A04 = interfaceC0677Ia;
        this.A05 = interfaceC0759Lj;
        this.A00 = i10;
        C0806Ne.A00(this.A03, this, this.A02.A0e(0).A0h().A0D().A07());
        this.A01 = new LinearLayout(c1059Xc);
        A00();
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i11);
    }

    private void A00() {
        int i10 = 0;
        while (true) {
            C1122Zq c1122Zq = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i11 = c1122Zq.A0c();
            if (i10 < i11) {
                C0935Se c0935Se = new C0935Se(this.A03, this.A02.A0e(i10), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i12 = C0935Se.A0B;
                int i13 = C0935Se.A0B;
                int i14 = C0935Se.A0B;
                int i15 = C0935Se.A0B;
                layoutParams.setMargins(i12, i13, i14, i15);
                c0935Se.setLayoutParams(layoutParams);
                this.A01.addView(c0935Se);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i10) {
        if (i10 == 1) {
            this.A01.setOrientation(1);
            LinearLayout linearLayout = this.A01;
            int i11 = this.A00;
            linearLayout.setPadding(0, (int) (((double) i11) * 1.5d), 0, i11);
            return;
        }
        this.A01.setOrientation(0);
        LinearLayout linearLayout2 = this.A01;
        int i12 = this.A00;
        linearLayout2.setPadding(0, i12, 0, (int) (((double) i12) * 0.25d));
    }
}
