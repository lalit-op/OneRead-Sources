package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YZ implements InterfaceC03453w {
    public static byte[] A01;
    public static String[] A02 = {"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
    public final /* synthetic */ E9 A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-39, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, 13, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, -48, -74, -75, -77, -66, -66, -73, -74, 114, -74, -73, -58, -77, -75, -70, 114, -63, -64, 114, -77, -64, 114, -77, -66, -60, -73, -77, -74, -53, 114, -74, -73, -58, -77, -75, -70, -73, -74, 114, -75, -70, -69, -66, -74, 114};
    }

    static {
        A01();
    }

    public YZ(E9 e10) {
        this.A00 = e10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void A3U(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F != null) {
            if (abstractC03654rA0F.A0e() || abstractC03654rA0F.A0h()) {
                abstractC03654rA0F.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, ShapeTypes.BORDER_CALLOUT_3) + abstractC03654rA0F + this.A00.A1I());
            }
        }
        this.A00.attachViewToParent(view, i10, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void A4p(int i10) {
        AbstractC03654r abstractC03654rA0F;
        View view = A65(i10);
        if (view != null && (abstractC03654rA0F = E9.A0F(view)) != null) {
            if (!abstractC03654rA0F.A0e() || abstractC03654rA0F.A0h()) {
                abstractC03654rA0F.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 45) + abstractC03654rA0F + this.A00.A1I());
            }
        }
        this.A00.detachViewFromParent(i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final View A65(int i10) {
        return this.A00.getChildAt(i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final int A66() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final AbstractC03654r A69(View view) {
        return E9.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final int A8U(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void AAu(View view) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F != null) {
            abstractC03654rA0F.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void ABQ(View view) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F != null) {
            abstractC03654rA0F.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void AEC() {
        int iA66 = A66();
        for (int i10 = 0; i10 < iA66; i10++) {
            View viewA65 = A65(i10);
            this.A00.A1j(viewA65);
            viewA65.clearAnimation();
        }
        this.A00.removeAllViews();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int count = str2.length();
        if (length != count) {
            throw new RuntimeException();
        }
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void AEG(int i10) {
        View childAt = this.A00.getChildAt(i10);
        if (childAt != null) {
            this.A00.A1j(childAt);
            childAt.clearAnimation();
        }
        E9 e10 = this.A00;
        if (A02[2].charAt(25) == 'R') {
            throw new RuntimeException();
        }
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        e10.removeViewAt(i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03453w
    public final void addView(View view, int i10) {
        this.A00.addView(view, i10);
        this.A00.A1i(view);
    }
}
