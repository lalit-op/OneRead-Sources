package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1130Zy extends AbstractC02620p {
    public static String[] A05 = {"RwkPFHsv9wotgH8PCqYhpIij5lIi", "drIC7gYxypHASOm9CvVJaHIQeep0", "f0dvIXyq27iv5zRXvkJTu2cqkG", "fzusVvXWPget8SSdASQ7tAMFHi8p37he", "Ar6p", "jDkSEm6Ik6fEWWn08WKTicIvFe3Dtksc", "J7vaKr0jTjoObEFZmlhET1S0K8S4ujA7", "2rimL2d5m8eNJCurq2ysJBza56R6EvG7"};
    public static final String A06 = C1130Zy.class.getSimpleName();
    public C1132a0 A00;
    public boolean A01;
    public final C1059Xc A02;
    public final InterfaceC0677Ia A03;
    public final N0 A04;

    public C1130Zy(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, N0 n5, QA qa2, AbstractC02630q abstractC02630q) {
        super(c1059Xc, abstractC02630q, qa2);
        this.A03 = interfaceC0677Ia;
        this.A04 = n5;
        this.A02 = c1059Xc;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02620p
    public final void A06(Map<String, String> map) {
        C1132a0 c1132a0 = this.A00;
        if (c1132a0 != null && !TextUtils.isEmpty(c1132a0.A6B())) {
            this.A02.A0E().A2Z();
            AnonymousClass29.A00(this.A00.A05());
            InterfaceC0677Ia interfaceC0677Ia = this.A03;
            String strA6B = this.A00.A6B();
            String[] strArr = A05;
            if (strArr[7].charAt(31) != strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[0] = "Tkg0tGhzpCvpbpNuTPjRHtf4b45H";
            strArr2[1] = "dBPpzaB1YNfwJk5banXGE19c57tB";
            interfaceC0677Ia.A9H(strA6B, map);
        }
    }

    public final synchronized void A07() {
        if (!this.A01 && this.A00 != null) {
            this.A01 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                LF.A00(new C1131Zz(this));
            }
        }
    }

    public final void A08(C1132a0 c1132a0) {
        this.A00 = c1132a0;
    }
}
