package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RV extends C4N<RM> {
    public static String[] A0H = {"U2dBX20JaeRgS8KUkn4U", "4wbYdEjd6EY1wYpAHERmBQ5UbLFk3rIE", "poCzv8x7tLJqIV5ZIWq", "9iyDRDGf0xWQ70I4mtfqA0IQycZfZ47C", "v2glKkwlOEfR0MfsI3TqmdNecXONmhZ3", "6XdF3RdtkhprEZiVEVCq65KOMzsBziM7", "2OiOSmaAlP7OTnmHwLOjTjXlL7jeDPuL", "nkMLdycTxYcJ5galJfvG8bjM9rVBse8i"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC0758Li A04;

    @Nullable
    public InterfaceC0759Lj A05;
    public String A06;
    public List<C0840On> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC1124Zs A0A;
    public final C6M A0B;
    public final C1059Xc A0C;
    public final InterfaceC0677Ia A0D;
    public final LD A0E;
    public final C0908Rd A0F;
    public final QA A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public RV(C1059Xc c1059Xc, List<C0840On> list, AbstractC1124Zs abstractC1124Zs, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, QA qa2, LD ld2, InterfaceC0759Lj interfaceC0759Lj, String str, int i10, int i11, int i12, int i13, C0908Rd c0908Rd, AbstractC0758Li abstractC0758Li) {
        this.A0C = c1059Xc;
        this.A0D = interfaceC0677Ia;
        this.A0B = c6m;
        this.A0G = qa2;
        this.A0E = ld2;
        this.A05 = interfaceC0759Lj;
        this.A0A = abstractC1124Zs;
        this.A07 = list;
        this.A00 = i10;
        this.A03 = i13;
        this.A06 = str;
        this.A01 = i12;
        this.A02 = i11;
        this.A0F = c0908Rd;
        this.A04 = abstractC0758Li;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final RM A0C(ViewGroup viewGroup, int i10) {
        return new RM(O8.A00(new C0813Nl(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0H(this.A04).A0J(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(RM rm, int i10) {
        rm.A0l(this.A07.get(i10), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i10 == 0) {
            rm.AEn();
            String[] strArr = A0H;
            if (strArr[3].charAt(29) == strArr[6].charAt(29)) {
                throw new RuntimeException();
            }
            A0H[1] = "f5MkbcX2dFxcVTBDK6f4VKhLC7wzzoeI";
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A07.size();
    }
}
