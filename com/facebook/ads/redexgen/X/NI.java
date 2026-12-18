package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NI {
    public static byte[] A09;

    @Nullable
    public NH A00;
    public boolean A01;
    public boolean A02;
    public final C1059Xc A03;
    public final InterfaceC0677Ia A04;
    public final LD A05;
    public final InterfaceC0759Lj A06;

    @Nullable
    public final QA A07;
    public final String A08;

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A09 = new byte[]{31, 8, 29, 30, 41, Field.DATA, Field.DATA, Field.MACROBUTTON, Field.GOTOBUTTON, 31, 48, Field.AUTONUMLGL, Field.BARCODE, Field.IMPORT, 16, Field.AUTONUMLGL, Field.GLOSSARY, Field.DATA, Field.SYMBOL, Field.GOTOBUTTON, Field.SYMBOL, Field.DDEAUTO, 114, Field.FILESIZE, Field.FILESIZE, Field.HYPERLINK, Field.FILESIZE, 23, 82, Field.AUTOTEXT, 82, Field.ADVANCE, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.AUTOTEXTLIST, 80, 23, 86, Field.ADVANCE, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.TOA, 126, 126, 99, 126, 44, 123, 100, 101, 96, 105, 44, 99, 124, 105, 98, 101, 98, 107, 44};
    }

    public NI(C1059Xc c1059Xc, String str, @Nullable QA qa2, LD ld2, InterfaceC0677Ia interfaceC0677Ia) {
        this.A01 = true;
        this.A03 = c1059Xc;
        this.A08 = str;
        this.A07 = qa2;
        this.A05 = ld2;
        this.A04 = interfaceC0677Ia;
        this.A06 = new C0932Sb(this);
    }

    public NI(C1059Xc c1059Xc, String str, @Nullable QA qa2, LD ld2, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj) {
        this.A01 = true;
        this.A03 = c1059Xc;
        this.A08 = str;
        this.A07 = qa2;
        this.A05 = ld2;
        this.A04 = interfaceC0677Ia;
        this.A06 = interfaceC0759Lj;
    }

    public static void A03(C1059Xc c1059Xc, @Nullable QA qa2, LD ld2, InterfaceC0677Ia interfaceC0677Ia, C1M c1m, String str) {
        AbstractC02530f abstractC02530fA01 = C02540g.A01(c1059Xc, interfaceC0677Ia, str, KT.A00(c1m.A05()), new NA().A03(qa2).A02(ld2).A05(), false, false);
        if (abstractC02530fA01 != null) {
            abstractC02530fA01.A0A();
        }
    }

    private void A05(String str, String str2, Map<String, String> extraData) {
        this.A04.A9a(str, extraData);
        Kj.A00(new NF(this, extraData, str, str2), new NG(this, str, extraData), ActivityUtils.A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(String str, String str2, Map<String, String> map) {
        String strA01 = A01(0, 22, 52);
        try {
            AbstractC02530f abstractC02530fA01 = C02540g.A01(this.A03, this.A04, str, KT.A00(str2), new NA(map).A03(this.A07).A02(this.A05).A05(), this.A01, this.A02);
            if (abstractC02530fA01 != null) {
                abstractC02530fA01.A0C();
            }
            if (this.A00 != null) {
                this.A00.AAe();
            }
            this.A06.A3t(this.A08);
        } catch (ActivityNotFoundException e4) {
            Log.e(strA01, A01(44, 20, 100) + str2, e4);
        } catch (Exception e10) {
            Log.e(strA01, A01(22, 22, 95), e10);
        }
    }

    public final void A07(NH nh2) {
        this.A00 = nh2;
    }

    public final void A08(String str, String str2, Map<String, String> extraData) {
        new C0685Ii(str, this.A04).A04(EnumC0684Ih.A0J, null);
        if (this.A05.A09(this.A03)) {
            this.A04.A98(str, extraData);
        } else if (IK.A1B(this.A03)) {
            A05(str, str2, extraData);
        } else {
            A06(str, str2, extraData);
        }
    }

    public final void A09(boolean z10) {
        this.A02 = z10;
    }

    public final void A0A(boolean z10) {
        this.A01 = z10;
    }
}
