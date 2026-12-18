package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03704w {
    public C03674t A00 = new C03674t();
    public final InterfaceC03684u A01;

    public C03704w(InterfaceC03684u interfaceC03684u) {
        this.A01 = interfaceC03684u;
    }

    public final View A00(int i10, int i11, int i12, int i13) {
        int iA7I = this.A01.A7I();
        int next = this.A01.A7H();
        int childEnd = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA65 = this.A01.A65(i10);
            int iA68 = this.A01.A68(viewA65);
            int i14 = this.A01.A67(viewA65);
            this.A00.A03(iA7I, next, iA68, i14);
            if (i12 != 0) {
                this.A00.A01();
                this.A00.A02(i12);
                if (this.A00.A04()) {
                    return viewA65;
                }
            }
            if (i13 != 0) {
                this.A00.A01();
                this.A00.A02(i13);
                if (this.A00.A04()) {
                    view = viewA65;
                }
            }
            i10 += childEnd;
        }
        return view;
    }
}
