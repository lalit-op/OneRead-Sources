package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.My, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0800My extends RelativeLayout {
    public static InterfaceC0759Lj A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public YO A00;
    public C1059Xc A01;
    public C02690w A02;

    @Nullable
    public C0945So A03;

    @Nullable
    public NT A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
            strArr[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 119);
            i13++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, -60, -14, 5, 24, 13, 26, 9, -60, 26, 13, 9, Field.NUMWORDS, -60, 5, 8, 9, 20, 24, 9, 22, -60, 13, 23, 18, -53, 24, -60, 7, 22, 9, 5, 24, 9, 8, -60, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A02();
        A09 = (int) (Kk.A02 * 8.0f);
        A08 = A09 * 10;
        A0A = (int) (Kk.A02 * 15.0f);
        A05 = new C0944Sn();
    }

    public C0800My(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A01 = c1059Xc;
        this.A02 = new C02690w(c1059Xc);
        LL.A0K(this.A02);
        this.A00 = new EA();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<C0840On> A01(AbstractC1124Zs abstractC1124Zs) {
        if (abstractC1124Zs == null) {
            return new ArrayList<>();
        }
        List<C1C> listA0o = abstractC1124Zs.A0o();
        ArrayList<C0840On> arrayList = new ArrayList<>(listA0o.size());
        for (int i10 = 0; i10 < listA0o.size(); i10++) {
            arrayList.add(new C0840On(i10, listA0o.size(), listA0o.get(i10)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(C0971Tp c0971Tp, int i10) {
        ArrayList<C0840On> arrayListA01 = A01(c0971Tp.A0z());
        this.A02.setCardsInfo(arrayListA01);
        this.A03 = new C0945So(this.A01, arrayListA01, c0971Tp.A0z(), this.A01.A01().A09(), c0971Tp, A05, c0971Tp.A0z().A0m(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        this.A03.A0F(i10 - A08, 16, 0);
        this.A03.A06();
        setupDotsLayout(c0971Tp, arrayListA01);
    }

    public final void A06(QA qa2) {
        C0945So c0945So = this.A03;
        if (c0945So != null) {
            c0945So.A0G(qa2);
        } else {
            this.A01.A07().A9C(A00(51, 7, 29), C04347s.A1u, new C04357t(A00(0, 51, 45)));
        }
        this.A02.A23(qa2);
    }

    public static InterfaceC0759Lj getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        C0945So c0945So;
        if (z10 && (c0945So = this.A03) != null) {
            c0945So.A0F((i12 - i10) - A08, 16, 0);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i10) {
        NT nt = this.A04;
        if (nt != null) {
            nt.A00(i10);
        }
    }

    private void setupDotsLayout(C0971Tp c0971Tp, ArrayList<C0840On> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new C0943Sm(this));
        this.A04 = new NT(this.A01, c0971Tp.A0z().A0g().A01(), arrayList.size());
        LL.A0K(this.A04);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A0A, 0, 0);
        addView(this.A04, layoutParams);
    }
}
