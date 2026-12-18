package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0907Rc extends C4N<RW> {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC0758Li A03;

    @Nullable
    public InterfaceC0759Lj A04;
    public String A05;
    public List<C0840On> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC1124Zs A08;
    public final C6M A09;
    public final C1059Xc A0A;
    public final InterfaceC0677Ia A0B;
    public final LD A0C;
    public final C0908Rd A0D;
    public final JW A0E;
    public final QA A0F;

    public C0907Rc(C1059Xc c1059Xc, List<C0840On> list, AbstractC1124Zs abstractC1124Zs, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, QA qa2, LD ld2, InterfaceC0759Lj interfaceC0759Lj, String str, C0908Rd c0908Rd, JW jw, AbstractC0758Li abstractC0758Li) {
        this.A0A = c1059Xc;
        this.A0B = interfaceC0677Ia;
        this.A09 = c6m;
        this.A0F = qa2;
        this.A0C = ld2;
        this.A04 = interfaceC0759Lj;
        this.A08 = abstractC1124Zs;
        this.A06 = list;
        this.A05 = str;
        this.A0D = c0908Rd;
        this.A0E = jw;
        this.A03 = abstractC0758Li;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    @Nullable
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final RW A0C(ViewGroup viewGroup, int i10) {
        InterfaceC0759Lj interfaceC0759Lj = this.A04;
        if (interfaceC0759Lj == null || this.A00 == 0) {
            return null;
        }
        return new RW(NJ.A01(new C0813Nl(this.A0A, this.A0B, interfaceC0759Lj, this.A08, null, this.A0F, this.A0C).A0I(this.A0E).A0H(this.A03).A0J(), this.A05, this.A0D), this.A07, this.A0F, this.A06.size(), this.A0A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(RW rw, int i10) {
        rw.A0l(this.A06.get(i10), this.A0B, this.A09, this.A0C, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i10, int i11, int i12) {
        this.A00 = i10;
        this.A02 = i11;
        this.A01 = i12;
    }
}
