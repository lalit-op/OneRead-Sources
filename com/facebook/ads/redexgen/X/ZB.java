package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedVideoAdListener;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZB implements AnonymousClass22 {
    public static byte[] A04;
    public static String[] A05 = {"l1o30ubgNMqwIxdsvAhdwl", "uEolzpc8zYF03u8DLAeDfs0A9wQx2vsd", "zKwy", "mFz9Za5MD8BXE4Lkxv", "Wms6Ep20", "", "s6yiLC", "izOiniaIEQHycLDhhOkzL"};
    public final ZO A00;
    public final InterfaceC02941v A01;
    public final AnonymousClass24 A02;
    public final C1059Xc A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Field.SYMBOL, Field.NUMCHARS, Field.HYPERLINK, 23, 26, 18, 29, Field.NUMWORDS, 12, Field.HYPERLINK, 17, 11, Field.HYPERLINK, 22, 13, 20, 20, 56, Field.GLOSSARY, Field.AUTONUMOUT, Field.USERADDRESS, Field.AUTONUM, Field.BARCODE, Field.PAGEREF, Field.BARCODE, 34, Field.DDEAUTO, Field.DATA, 59, 41, Field.PAGEREF, Field.EQ, Field.BARCODE, Field.QUOTE, 9, 13, 14, 58, 43, Field.ASK, 42, 33, 44, 42, 1, 42, 59, 56, 32, 61, 36, 98, 101, 127, 116, 110, 121, 121, 100, 121, 116, 104, 100, 111, 110, 116, 96, 110, 114, 14, 9, 19, 24, 21, 17, 24, 17, 14, 3, 2, 8, 24, 3, 18, 21, 6, 19, 14, 8, 9, 24, 12, 2, 30, 111, 108, 109, 100, 124, 106, 109, 117, 98, 111, 106, 103, 98, 119, 106, 108, 109, 124, 119, 106, 110, 102, 124, 104, 102, 122, 59, 19, 5, 5, 23, 17, 19, 76, 86, 96, Field.INCLUDETEXT, Field.GREETINGLINE, Field.GREETINGLINE, Field.INCLUDETEXT, Field.INCLUDEPICTURE, 74, 13, Field.AUTOTEXT, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.TOA, Field.SECTION, Field.NOTEREF, 13, Field.MERGESEQ, Field.SECTIONPAGES, Field.SHAPE, 13, 64, Field.NOTEREF, Field.GREETINGLINE, Field.GREETINGLINE, 76, 74, Field.NOTEREF, 8, 44, Field.AUTONUM, Field.AUTONUM, 44, 43, 34, 101, Field.FILLIN, 48, 43, 33, 41, 32, 101, Field.QUOTE, 42, Field.IMPORT, 101, Field.DATA, 32, Field.AUTONUM, Field.AUTONUM, 36, 34, 32, 107, Field.LISTNUM, Field.ADDRESSBLOCK, Field.HTMLCONTROL, 86, 76, Field.HTMLCONTROL, Field.HTMLCONTROL, Field.FORMTEXT, Field.HTMLCONTROL, 86, Field.INCLUDETEXT, 76, Field.LISTNUM, Field.LISTNUM, Field.NOTEREF, 78, 76, 86, Field.SECTIONPAGES, 76, 80, 5, 20, 13};
        String[] strArr = A05;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[1] = "11z8nLjTbJ8kXGgkHyQ0qsLYj80GB6ec";
        strArr2[2] = "E5wc";
    }

    static {
        A01();
    }

    public ZB(C1059Xc c1059Xc, AnonymousClass24 anonymousClass24, InterfaceC02941v interfaceC02941v, ZO zo) {
        this.A03 = c1059Xc;
        this.A02 = anonymousClass24;
        this.A01 = interfaceC02941v;
        this.A00 = zo;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass22
    public final void A8D(Message message) {
        com.facebook.ads.Ad adA00 = this.A02.A00();
        String strA00 = A00(203, 3, 16);
        if (adA00 == null) {
            this.A03.A07().A9C(strA00, C04347s.A0K, new C04357t(A00(0, 17, 12)));
            return;
        }
        int i10 = message.what;
        String strA01 = A00(ShapeTypes.CLOUD_CALLOUT, 9, 2);
        String strA02 = A00(17, 17, 14);
        if (i10 != 10) {
            if (i10 == 2100) {
                this.A01.AEz();
                Bundle bundle = message.getData().getBundle(strA02);
                if (bundle != null) {
                    this.A02.A01 = bundle.getLong(A00(94, 26, 87));
                    this.A02.A00 = bundle.getInt(A00(69, 25, 51));
                } else {
                    this.A03.A07().A9C(strA00, C04347s.A0V, new C04357t(A00(129, 26, 89), strA01 + message));
                }
                this.A02.A01(null);
            } else if (i10 != 2103) {
                if (i10 == 2106) {
                    this.A02.A01(null);
                } else if (i10 == 2110) {
                    this.A01.AF9();
                } else if (i10 != 2010) {
                    String[] strArr = A05;
                    if (strArr[6].length() == strArr[7].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A05;
                    strArr2[6] = "eimvHB";
                    strArr2[7] = "9nAYjps8XJWkdVKe7ORqJ";
                }
            }
            if (this.A02.A04 == null) {
                return;
            }
            int i11 = message.what;
            if (i11 == 2100) {
                this.A02.A04.onAdLoaded(adA00);
                return;
            }
            if (i11 != 2110) {
                switch (i11) {
                    case 2104:
                        this.A02.A04.onAdClicked(adA00);
                        return;
                    case 2105:
                        this.A02.A04.onLoggingImpression(adA00);
                        return;
                    case 2106:
                        if (this.A02.A04 instanceof RewardedVideoAdExtendedListener) {
                            ((RewardedVideoAdExtendedListener) this.A02.A04).onRewardedVideoActivityDestroyed();
                            return;
                        }
                        return;
                    default:
                        switch (i11) {
                            case 3000:
                                this.A02.A04.onRewardedVideoCompleted();
                                return;
                            case 3001:
                                if (this.A02.A04 instanceof S2SRewardedVideoAdListener) {
                                    ((S2SRewardedVideoAdListener) this.A02.A04).onRewardServerSuccess();
                                    return;
                                }
                                return;
                            case PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED /* 3002 */:
                                if (this.A02.A04 instanceof S2SRewardedVideoAdListener) {
                                    ((S2SRewardedVideoAdListener) this.A02.A04).onRewardServerFailed();
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                }
            }
            this.A02.A04.onRewardedVideoClosed();
            return;
        }
        Bundle bundle2 = message.getData().getBundle(strA02);
        if (bundle2 != null) {
            int i12 = bundle2.getInt(A00(51, 18, 95));
            String errorMessage = bundle2.getString(A00(ShapeTypes.CORNER_TABS, 21, ShapeTypes.ELLIPSE_RIBBON_2));
            AdError adError = new AdError(i12, errorMessage);
            this.A01.AEv(adError);
            if (this.A02.A04 != null) {
                this.A02.A04.onError(adA00, adError);
            } else {
                Log.e(A00(34, 17, 59), errorMessage);
            }
        } else {
            this.A01.AEr(EnumC02931u.A05);
            this.A03.A07().A9C(strA00, C04347s.A0V, new C04357t(A00(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 27, 49), strA01 + message));
        }
        AnonymousClass24 anonymousClass24 = this.A02;
        String[] strArr3 = A05;
        String str = strArr3[1];
        String str2 = strArr3[2];
        int errorCode = str.length();
        if (errorCode != str2.length()) {
            String[] strArr4 = A05;
            strArr4[3] = "9bbWCvtTNy4UVYSvKE";
            strArr4[4] = "MUJHaNV8";
            anonymousClass24.A01(null);
            return;
        }
        String[] strArr5 = A05;
        strArr5[6] = "1K6GDc";
        strArr5[7] = "I0Fko4DemMWRrizY9fBW0";
        anonymousClass24.A01(null);
    }
}
