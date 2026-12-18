package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0705Jd {
    public static byte[] A07;
    public static final LO A08;
    public static final Executor A09;
    public long A00;

    @Nullable
    public Jc A01;

    @Nullable
    public Map<String, String> A02;
    public final C2D A03;
    public final C1059Xc A04;
    public final C0706Je A05;
    public final String A06;

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{60, 61, Field.USERADDRESS, 104, Field.BARCODE, 105, 104, 105, 122, 105, 107, 119, 117, 78, Field.SECTION, Field.INCLUDETEXT, Field.NOTEREF, Field.INCLUDEPICTURE, Field.AUTOTEXTLIST, 82, Field.SHAPE, Field.NOTEREF, Field.BIDIOUTLINE, Field.HYPERLINK, Field.NOTEREF, Field.GREETINGLINE, Field.AUTOTEXTLIST, 82, Field.INCLUDETEXT, Field.TOA, 98, Field.HYPERLINK, 11, 121, 101, 17, 11, 100, 101, 10, 108, 99, 102, 102, 10, Field.HYPERLINK, Field.AUTOTEXT, Field.TOA, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.BIDIOUTLINE, Field.AUTOTEXT, 78, 20, Field.AUTONUMLGL, 122, Field.NUMCHARS, Field.MACROBUTTON, Field.AUTONUM, Field.AUTONUM, 122, Field.BARCODE, Field.DATA, Field.DATA, Field.AUTONUMLGL, Field.DATA, 122, Field.SYMBOL, Field.AUTONUMLGL, Field.USERADDRESS, Field.BARCODE, 122, 1, 127, 41, 7, 122, 127, 41, 15, 13, 6, 13, 26, 1, 11, Field.ADDIN, Field.LISTNUM, Field.MERGESEQ, Field.NOTEREF, 80, 77, Field.ADVANCE, Field.DATA, 41, 0, Field.GLOSSARY, 42, 42, 14, 41, 41, Field.DDE};
    }

    static {
        A0A();
        A08 = new LO();
        A09 = Executors.newCachedThreadPool(A08);
    }

    public C0705Jd(C1059Xc c1059Xc) {
        this(c1059Xc, C2E.A00(c1059Xc.A01()));
    }

    public C0705Jd(C1059Xc c1059Xc, C2D c2d) {
        this.A00 = -1L;
        this.A04 = c1059Xc;
        this.A05 = C0706Je.A00();
        this.A06 = C0709Jh.A01(c1059Xc);
        this.A03 = c2d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QH A03(long j10, C0703Ja c0703Ja) {
        return new C0961Tf(this, c0703Ja, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        C1059Xc c1059Xc = this.A04;
        if (c1059Xc == null || !QY.A0A(c1059Xc)) {
            return;
        }
        C04357t c04357t = new C04357t(A05(8, 5, 107));
        c04357t.A03(1);
        this.A04.A07().A9C(A05(86, 7, 111), C04347s.A1w, c04357t);
    }

    private void A0B(int i10, String str) {
        String strA05 = A05(93, 10, 22);
        JO.A05(strA05, A05(37, 16, ShapeTypes.RIBBON), A05(0, 8, 90));
        JO.A04(strA05, String.format(Locale.US, A05(53, 26, 10), Integer.valueOf(i10), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(JA ja2) {
        Jc jc2 = this.A01;
        if (jc2 != null) {
            jc2.AAv(ja2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(JA ja2) {
        LF.A00(new C0960Td(this, ja2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(C0959Tc c0959Tc) {
        Jc jc2 = this.A01;
        if (jc2 != null) {
            jc2.ACh(c0959Tc);
        }
    }

    private void A0L(C0959Tc c0959Tc) {
        C7T syncModule;
        LF.A00(new Te(this, c0959Tc));
        if (IK.A1v(this.A04) && (syncModule = this.A04.A05()) != null) {
            syncModule.A5W();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str, long j10, C0703Ja c0703Ja) {
        String str2;
        try {
            try {
                C0708Jg c0708JgA06 = this.A05.A06(this.A04, str, j10);
                C8A c8aA00 = c0708JgA06.A00();
                if (c8aA00 != null) {
                    IK.A0P(this.A04).A2L(c8aA00.A08());
                    this.A04.A07().A9i();
                    this.A03.A0N(c8aA00.A06());
                    JZ.A05(c8aA00.A05().A0B(), c0703Ja);
                    LZ.A01(this.A04, A09, c8aA00);
                    C04357t c04357t = new C04357t(A05(30, 7, ShapeTypes.RIBBON_2) + C0735Kl.A02());
                    c04357t.A04(1);
                    c04357t.A08(false);
                    this.A04.A07().A9c(A05(79, 7, 56), C04347s.A1W, c04357t);
                }
                int i10 = C0704Jb.A00[c0708JgA06.A01().ordinal()];
                if (i10 == 1) {
                    C0959Tc c0959Tc = (C0959Tc) c0708JgA06;
                    if (c8aA00 != null) {
                        if (c8aA00.A05().A0E()) {
                            JZ.A07(str, c0703Ja);
                        }
                        if (this.A02 != null) {
                            str2 = this.A02.get(A05(13, 17, 93));
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.isEmpty(c0708JgA06.A02()) && !TextUtils.isEmpty(str2)) {
                            this.A04.A02().AER(this.A04, str2, c0708JgA06.A02());
                        }
                    }
                    this.A04.A0E().A2l(LC.A01(this.A00));
                    A0L(c0959Tc);
                    return;
                }
                if (i10 != 2) {
                    AdErrorType adErrorType = AdErrorType.UNKNOWN_RESPONSE;
                    this.A04.A0E().A2k(LC.A01(this.A00), adErrorType.getErrorCode(), str, adErrorType.isPublicError());
                    A0D(JA.A01(adErrorType, str));
                    return;
                }
                C0958Tb c0958Tb = (C0958Tb) c0708JgA06;
                String strA04 = c0958Tb.A04();
                AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c0958Tb.A03(), AdErrorType.ERROR_MESSAGE);
                A0B(c0958Tb.A03(), strA04);
                if (strA04 == null) {
                    strA04 = str;
                }
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA04, adErrorTypeAdErrorTypeFromCode.isPublicError());
                A0D(JA.A01(adErrorTypeAdErrorTypeFromCode, strA04));
            } catch (Exception e4) {
                e = e4;
                String message = e.getMessage();
                AdErrorType adErrorType2 = AdErrorType.PARSER_FAILURE;
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorType2.getErrorCode(), message, adErrorType2.isPublicError());
                A0D(JA.A01(adErrorType2, message));
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N(String str, long j10, C0703Ja c0703Ja) {
        A09.execute(new C0962Tg(this, str, j10, c0703Ja));
    }

    public final void A0O(C0703Ja c0703Ja) {
        this.A00 = System.currentTimeMillis();
        AnonymousClass81.A0B(this.A04);
        if (JZ.A08(c0703Ja)) {
            LQ.A06.execute(new C0964Ti(this));
            String strA02 = JZ.A02(c0703Ja);
            if (strA02 != null) {
                this.A04.A0E().AFn();
                A0N(strA02, 0L, c0703Ja);
                return;
            } else {
                AdErrorType adErrorType = AdErrorType.LOAD_TOO_FREQUENTLY;
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage(), adErrorType.isPublicError());
                A0D(JA.A01(adErrorType, null));
                return;
            }
        }
        A09.execute(new C0963Th(this, c0703Ja));
    }

    public final void A0P(Jc jc2) {
        this.A01 = jc2;
    }
}
