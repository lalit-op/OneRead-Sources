package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.So, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0945So extends C4N<RW> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC0759Lj A03;
    public QA A04;
    public String A05;
    public List<C0840On> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC1124Zs A08;
    public final C6M A09;
    public final C1059Xc A0A;
    public final InterfaceC0677Ia A0B;
    public final C0971Tp A0C;
    public final LD A0D;
    public final C04739g A0E;
    public final JW A0F;

    public C0945So(C1059Xc c1059Xc, List<C0840On> list, AbstractC1124Zs abstractC1124Zs, InterfaceC0677Ia interfaceC0677Ia, C0971Tp c0971Tp, InterfaceC0759Lj interfaceC0759Lj, String str, C04739g c04739g, @Nullable JW jw) {
        this.A0A = c1059Xc;
        this.A0B = interfaceC0677Ia;
        this.A0C = c0971Tp;
        this.A09 = c0971Tp.A10();
        this.A04 = c0971Tp.A1A();
        this.A0D = c0971Tp.A19();
        this.A03 = interfaceC0759Lj;
        this.A08 = abstractC1124Zs;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c04739g;
        this.A0F = jw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final RW A0C(ViewGroup viewGroup, int i10) {
        return new RW(NJ.A00(new C0813Nl(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0I(this.A0F).A0G(this.A0C).A0J(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(RW rw, int i10) {
        C0840On c0840On = this.A06.get(i10);
        rw.A0m(this.A04);
        rw.A0l(c0840On, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i10, int i11, int i12) {
        boolean needsUpdate = i10 != this.A00;
        this.A00 = i10;
        this.A02 = i11;
        this.A01 = i12;
        if (needsUpdate) {
            A06();
        }
    }

    public final void A0G(QA qa2) {
        this.A04 = qa2;
    }
}
