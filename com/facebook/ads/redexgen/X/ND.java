package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class ND extends LinearLayout {
    public static byte[] A06;
    public static String[] A07 = {"cmzsI0MqV", "rmZj6bXGr2Mc3k6GGfUNTI8ab", "Oqa2BQOYUIgPEQnUKqUaSgjmS1hAy2aw", "VbR8t651F3u5xAC0yd", "KwIIB1PdAD0xOvkamO3Meu", "6KEr", "QBka00Gf2XeExLF7IYa6e3", ""};
    public static final LinearLayout.LayoutParams A08;
    public final int A00;
    public final View.OnClickListener A01;
    public final RelativeLayout A02;
    public final C1059Xc A03;
    public final ViewOnClickListenerC0931Sa A04;
    public final NU A05;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {9, 12, 12, 13, Field.NUMCHARS, 9, 17, 20, Field.NUMWORDS};
        if (A07[1].length() != 25) {
            throw new RuntimeException();
        }
        A07[2] = "W8PIFEgMaUlhByfzvyeLgAFdtcDk8ZOz";
        A06 = bArr;
    }

    public abstract void A0C(int i10);

    static {
        A01();
        A08 = new LinearLayout.LayoutParams(-2, -2);
    }

    public ND(C1059Xc c1059Xc, int i10, C1L c1l, boolean z10, String str, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, QA qa2, LD ld2) {
        super(c1059Xc);
        LL.A0K(this);
        this.A03 = c1059Xc;
        this.A00 = i10;
        this.A05 = new NU(c1059Xc);
        LL.A0M(this.A05, 0);
        LL.A0K(this.A05);
        this.A04 = new ViewOnClickListenerC0931Sa(c1059Xc, str, c1l, z10, interfaceC0677Ia, interfaceC0759Lj, qa2, ld2);
        LL.A0G(1001, this.A04);
        this.A01 = C0808Ng.A03(this.A04, A00(0, 9, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        this.A02 = new RelativeLayout(c1059Xc);
        this.A02.setLayoutParams(A08);
        LL.A0K(this.A02);
    }

    public void A09() {
    }

    public void A0A() {
    }

    public void A0B() {
        this.A05.setOnClickListener(this.A01);
    }

    public final ViewOnClickListenerC0931Sa getCTAButton() {
        return this.A04;
    }

    public View getExpandableLayout() {
        return null;
    }

    @VisibleForTesting
    public final ImageView getIconView() {
        return this.A05;
    }

    public void setInfo(C1J c1j, C1M c1m, String str, String str2, @Nullable NH nh2) {
        this.A04.setCta(c1m, str, new HashMap(), nh2);
        AsyncTaskC0936Sf asyncTaskC0936Sf = new AsyncTaskC0936Sf(this.A05, this.A03);
        int i10 = this.A00;
        asyncTaskC0936Sf.A05(i10, i10).A07(str2);
    }

    public void setTitleMaxLines(int i10) {
    }
}
