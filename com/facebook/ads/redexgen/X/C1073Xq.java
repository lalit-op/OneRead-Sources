package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1073Xq implements InterfaceC03875n {
    public static byte[] A02;
    public static final String A03;
    public final InterfaceC03905q A00;
    public final C6M A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Field.GOTOBUTTON, Field.ADVANCE, Field.FORMCHECKBOX, 78, Field.ADDIN, Field.INCLUDEPICTURE, Field.FORMTEXT, Field.MERGESEQ, 80, Field.TOA, 2, 7, Field.FORMTEXT, 2, Field.INCLUDEPICTURE, Field.DOCPROPERTY, Field.DOCPROPERTY, Field.FORMCHECKBOX, 86, Field.DOCPROPERTY, 58, Field.BIDIOUTLINE, Field.AUTOTEXT, 86, Field.AUTOTEXTLIST, Field.MERGESEQ, 78, Field.FORMDROPDOWN, Field.HYPERLINK, Field.ADDIN, 10, Field.FORMDROPDOWN, Field.CONTROL, Field.MERGESEQ, Field.ADDIN, Field.AUTOTEXT, 36, 10, 15, Field.ADDRESSBLOCK, Field.QUOTE, Field.FILESIZE, 56, Field.BARCODE, Field.SECTIONPAGES, Field.AUTONUMOUT, Field.IMPORT, 60, Field.SECTION, 58, -13, 64, Field.AUTONUMOUT, Field.FILESIZE, Field.USERADDRESS, Field.NOTEREF, Field.INCLUDEPICTURE, 13, -13, -8, Field.FORMTEXT, 25, 59, Field.DDEAUTO, Field.AUTONUMLGL, 56, 42, Field.DDE, Field.GOTOBUTTON, Field.IMPORT, 48, -23, Field.BARCODE, Field.GOTOBUTTON, Field.DDE, Field.DDEAUTO, 56, 3, -23, -18, 60, -33, -82, -31, -31, -79, -78, -81, -81, -88, -35, -77, -82, -83, -88, -84, -84, -32, -76, -88, -36, -83, -36, -82, -88, -83, -36, -83, -36, -32, -83, -33, -35, -34, -34, -32, -81, 58, 60, Field.GLOSSARY, 48, Field.GLOSSARY, Field.USERADDRESS, Field.DDE, Field.GOTOBUTTON, 19, 12, 9, 12, 13, 21, 12};
    }

    static {
        A02();
        A03 = C1073Xq.class.getSimpleName();
    }

    public C1073Xq(InterfaceC03905q interfaceC03905q, C1058Xb c1058Xb) {
        this.A00 = interfaceC03905q;
        this.A00.A3E(new C1075Xs(this));
        this.A01 = new C6M(c1058Xb);
        A01();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(0, 20, ShapeTypes.ACCENT_BORDER_CALLOUT_1), Integer.valueOf(this.A00.A5l().size()));
        }
        for (InterfaceC03935t asset : this.A00.A5l()) {
            int i10 = C03895p.A00[asset.A7v().ordinal()];
            if (i10 == 1) {
                A04(asset.getUrl());
            } else if (i10 == 2) {
                A06(asset.getUrl());
            } else if (i10 == 3) {
                A05(asset.getUrl());
            }
        }
        this.A01.A0W(new C1074Xr(this), new C6F(A00(81, 36, 11), A00(ShapeTypes.ELLIPSE_RIBBON_2, 7, 46)));
    }

    private void A04(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(20, 20, ShapeTypes.RIBBON), str);
        }
        C6K c6k = new C6K(str, -1, -1, A00(81, 36, 11), A00(ShapeTypes.ELLIPSE_RIBBON_2, 7, 46));
        c6k.A01 = A00(ShapeTypes.WEDGE_RECT_CALLOUT, 8, 90);
        this.A01.A0b(c6k);
    }

    private void A05(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(40, 21, 99), str);
        }
        C6I c6i = new C6I(str, A00(81, 36, 11), A00(ShapeTypes.ELLIPSE_RIBBON_2, 7, 46));
        c6i.A04 = true;
        c6i.A02 = A00(ShapeTypes.WEDGE_RECT_CALLOUT, 8, 90);
        this.A01.A0X(c6i);
    }

    private void A06(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(61, 20, 89), str);
        }
        C6I c6i = new C6I(str, A00(81, 36, 11), A00(ShapeTypes.ELLIPSE_RIBBON_2, 7, 46));
        c6i.A04 = false;
        c6i.A02 = A00(ShapeTypes.WEDGE_RECT_CALLOUT, 8, 90);
        this.A01.A0a(c6i);
    }
}
