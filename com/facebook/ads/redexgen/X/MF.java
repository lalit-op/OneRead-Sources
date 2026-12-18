package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MF {
    public int A00;
    public LT A01;
    public MJ A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C1059Xc A0C;
    public boolean A0A = true;
    public boolean A0B = true;
    public boolean A09 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    public MF(C1059Xc c1059Xc, MJ mj) {
        this.A0C = c1059Xc;
        this.A02 = mj;
    }

    public final MF A0D(int i10) {
        this.A00 = i10;
        return this;
    }

    public final MF A0E(LT lt) {
        this.A01 = lt;
        return this;
    }

    public final MF A0F(String str) {
        this.A03 = str;
        return this;
    }

    public final MF A0G(String str) {
        this.A04 = str;
        return this;
    }

    public final MF A0H(String str) {
        this.A05 = str;
        return this;
    }

    public final MF A0I(String str) {
        this.A06 = str;
        return this;
    }

    public final MF A0J(boolean z10) {
        this.A09 = z10;
        return this;
    }

    public final MF A0K(boolean z10) {
        this.A0A = z10;
        return this;
    }

    public final MF A0L(boolean z10) {
        this.A0B = z10;
        return this;
    }

    public final MG A0M() {
        return new MG(this, null);
    }
}
