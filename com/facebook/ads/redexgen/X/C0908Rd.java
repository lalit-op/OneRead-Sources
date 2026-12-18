package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0908Rd extends AbstractC03534e {
    public static byte[] A0H;
    public static String[] A0I = {"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};

    @Nullable
    public O1 A02;
    public QA A04;

    @Nullable
    public List<C0840On> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C1087Ye A0C;
    public final AbstractC03604m A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final O5 A0F = new C0911Rg(this);
    public O3 A03 = new C0910Rf(this);
    public final O4 A0E = new C0909Re(this);

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0H = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, 29, 4, 7, 16, 17, 18, 29, 20, 7, 2, 3, 13, 29, 14, -1, 16, -1, 11, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A08();
    }

    public C0908Rd(C2M c2m, int i10, @Nullable List<C0840On> list, @Nullable QA qa2, @Nullable Bundle bundle) {
        this.A0C = c2m.getLayoutManager();
        this.A0A = i10;
        this.A05 = list;
        this.A04 = qa2;
        this.A0D = new C1086Yd(c2m.getContext());
        this.A0B = c2m.getContext();
        c2m.A1k(this);
        A0D(bundle);
    }

    @Nullable
    private SF A03(int i10, int i11) {
        return A04(i10, i11, true);
    }

    @Nullable
    private SF A04(int i10, int i11, boolean z10) {
        SF sf2 = null;
        while (i10 <= i11) {
            SF sf3 = (SF) this.A0C.A1q(i10);
            if (sf3 == null || sf3.A0j()) {
                return null;
            }
            boolean zA0b = A0b(sf3);
            int i12 = A0I[2].length();
            if (i12 != 16) {
                throw new RuntimeException();
            }
            A0I[0] = "";
            if (sf2 == null && sf3.A0k() && zA0b && !this.A0G.contains(Integer.valueOf(i10)) && (!z10 || A0I(sf3, this.A0A))) {
                sf2 = sf3;
            }
            if (sf3.A0k() && !zA0b) {
                A0C(i10, false);
            }
            i10++;
        }
        return sf2;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        SF sfA03 = A03(lastVisibleItem, firstVisibleItem);
        if (sfA03 != null) {
            sfA03.A0h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int iA27 = this.A0C.A27();
        if (iA27 != -1) {
            int curPos = this.A05.size();
            if (iA27 < curPos - 1) {
                int curPos2 = iA27 + 1;
                A0V(curPos2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int i10) {
        SF sfA04 = A04(i10 + 1, this.A0C.A29(), false);
        if (sfA04 != null) {
            sfA04.A0h();
            A0V(((Integer) sfA04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int i10, int i11) {
        while (i10 <= i11) {
            A0T(i10);
            i10++;
        }
    }

    private final void A0B(int i10, int i11) {
        A0S(i10);
        A0S(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int i10, boolean z10) {
        if (z10) {
            this.A0G.add(Integer.valueOf(i10));
        } else {
            this.A0G.remove(Integer.valueOf(i10));
        }
    }

    private void A0D(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, 39), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 39), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 64), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return IK.A2A(this.A0B) || this.A0A == 1;
    }

    public static boolean A0I(AbstractC0810Ni abstractC0810Ni, int i10) {
        int allowedAreaMaxX;
        int i11;
        if (i10 != 2) {
            allowedAreaMaxX = (int) (((abstractC0810Ni.getWidth() + Kk.A03.widthPixels) * 1.3f) / 2.0f);
        } else {
            int i12 = Kk.A03.widthPixels;
            if (A0I[5].charAt(29) != '5') {
                throw new RuntimeException();
            }
            A0I[0] = "Sny8hSa0LYjBAej7q";
            allowedAreaMaxX = i12 - 1;
        }
        if (i10 == 2) {
            i11 = 1;
        } else {
            int furthestX = Kk.A03.widthPixels;
            int allowedAreaMinX = abstractC0810Ni.getWidth();
            i11 = (int) (((furthestX - allowedAreaMinX) * 0.7f) / 2.0f);
        }
        float x = abstractC0810Ni.getX();
        int allowedAreaMinX2 = abstractC0810Ni.getWidth();
        return ((int) (x + ((float) allowedAreaMinX2))) <= allowedAreaMaxX && abstractC0810Ni.getX() >= ((float) i11);
    }

    private boolean A0J(SF sf2) {
        if (!this.A08 || !sf2.A0k()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03534e
    public void A0L(E9 e10, int i10) {
        super.A0L(e10, i10);
        if (i10 == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03534e
    public void A0M(E9 e10, int i10, int i11) {
        super.A0M(e10, i10, i11);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0W(lastVisibleItem, firstVisibleItem, i10);
    }

    public final O3 A0N() {
        return this.A03;
    }

    public final O4 A0O() {
        return this.A0E;
    }

    public final O5 A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int i10 = this.A0C.A29();
        for (int iA28 = this.A0C.A28(); iA28 <= i10 && iA28 >= 0; iA28++) {
            SF sf2 = (SF) this.A0C.A1q(iA28);
            if (sf2 != null && sf2.A0j()) {
                this.A01 = iA28;
                sf2.A0g();
                return;
            }
        }
    }

    public final void A0R() {
        SF sf2 = (SF) this.A0C.A1q(this.A01);
        if (sf2 != null && this.A01 >= 0) {
            sf2.A0h();
        }
    }

    public final void A0S(int i10) {
        SF sf2 = (SF) this.A0C.A1q(i10);
        if (sf2 == null || A0b(sf2)) {
            return;
        }
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0a(sf2, false);
    }

    public final void A0T(int i10) {
        List<C0840On> list;
        SF sf2 = (SF) this.A0C.A1q(i10);
        if (sf2 == null) {
            return;
        }
        if (A0b(sf2)) {
            A0a(sf2, true);
        }
        if (A0J(sf2) && (list = this.A05) != null) {
            this.A0F.setVolume(list.get(((Integer) sf2.getTag(-1593835536)).intValue()).A03().A0D().A09() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int i10) {
        A0A(i10, i10);
    }

    public final void A0V(int i10) {
        this.A0D.A0A(i10);
        this.A0C.A1L(this.A0D);
    }

    public final void A0W(int i10, int i11, int i12) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int recomputeFrom = this.A0C.A27();
        if (recomputeFrom == -1) {
            recomputeFrom = i12 < 0 ? i10 : i11;
        }
        this.A02.AFj(recomputeFrom);
    }

    public final void A0X(Bundle bundle) {
        bundle.putFloat(A05(43, 18, 39), this.A00);
        bundle.putBoolean(A05(0, 23, 39), this.A07);
        bundle.putBoolean(A05(23, 20, 64), this.A08);
    }

    public void A0Y(View view, boolean z10) {
        view.setAlpha(z10 ? 1.0f : 0.5f);
    }

    public final void A0Z(O1 o6) {
        this.A02 = o6;
    }

    public void A0a(SF sf2, boolean z10) {
        if (A0H()) {
            A0Y(sf2, z10);
        }
        if (z10) {
            return;
        }
        boolean zA0j = sf2.A0j();
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[2] = "slnyAJQBNPORwedJ";
        if (zA0j) {
            sf2.A0g();
        }
    }

    public boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
