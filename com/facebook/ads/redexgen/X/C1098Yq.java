package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1098Yq implements InterfaceC03222y {
    public final Rect A00 = new Rect();
    public final /* synthetic */ C3S A01;

    public C1098Yq(C3S c3s) {
        this.A01 = c3s;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03222y
    public final C3V AAC(View view, C3V c3v) {
        C3V c3vA06 = C3E.A06(view, c3v);
        if (c3vA06.A07()) {
            return c3vA06;
        }
        Rect rect = this.A00;
        rect.left = c3vA06.A03();
        rect.top = c3vA06.A05();
        rect.right = c3vA06.A04();
        rect.bottom = c3vA06.A02();
        int i10 = this.A01.getChildCount();
        for (int count = 0; count < i10; count++) {
            C3V c3vA05 = C3E.A05(this.A01.getChildAt(count), c3vA06);
            rect.left = Math.min(c3vA05.A03(), rect.left);
            rect.top = Math.min(c3vA05.A05(), rect.top);
            rect.right = Math.min(c3vA05.A04(), rect.right);
            rect.bottom = Math.min(c3vA05.A02(), rect.bottom);
        }
        int count2 = rect.left;
        C3V applied = c3vA06.A06(count2, rect.top, rect.right, rect.bottom);
        return applied;
    }
}
