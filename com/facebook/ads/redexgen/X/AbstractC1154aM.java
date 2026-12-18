package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1154aM extends AbstractC02530f {
    public static String A03;
    public static String A04;
    public static String A05;
    public static byte[] A06;
    public static String[] A07 = {"1", "OJ2IOsbUnCKybSqk53zM3JXcifahO", "e4RldewFXKwYCBzcZ5CwWZ5XjhlRHNiJ", "729G42gqUNiz5ZAUAxRhvFZ2YWMhTd0L", "J1Ql0tv9onNfDvsMKNTgjNyaDa6Pnzub", "9fBm", "mbPUpspz4Nj5AFGqwEe2w9x9WWs", "2uSYGuFAJgr"};
    public final boolean A00;

    @Nullable
    public final C02590m A01;
    public final boolean A02;

    public static String A0A(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 30);
            if (A07[3].charAt(0) != '7') {
                throw new RuntimeException();
            }
            A07[5] = "PWjD";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A06 = new byte[]{Field.ADDRESSBLOCK, 114, 119, 125, 117, Field.USERADDRESS, 114, 113, 121, 121, 123, 122, Field.INCLUDETEXT, Field.MERGESEQ, Field.SECTION, Field.CONTROL, 74, 76, Field.SECTION, 11, 76, Field.MERGESEQ, Field.ADDIN, 64, Field.MERGESEQ, Field.ADDIN, 11, Field.INCLUDETEXT, Field.FORMTEXT, Field.ADDIN, 76, 74, Field.MERGESEQ, 11, 115, 108, 96, 114, 24, Field.NUMWORDS, 25, 17, Field.PAGEREF, 14, 19, 23, 31, Field.DDEAUTO, Field.FILLIN, Field.QUOTE, Field.AUTONUMOUT, Field.FILLIN, 29, Field.AUTONUM, 43, Field.GLOSSARY, Field.FILLIN, 11, 17, 16, 7, 11, 9, 1, Field.PAGEREF, Field.QUOTE, Field.AUTONUMLGL, Field.AUTONUMLGL, Field.MACROBUTTON, Field.PAGEREF, Field.PAGEREF, 76, Field.CONTROL, 80, Field.AUTOTEXT, Field.BIDIOUTLINE, Field.MERGESEQ, 74, Field.HYPERLINK, Field.DOCPROPERTY, 102, Field.DOCPROPERTY, 80, Field.CONTROL, 82, Field.AUTOTEXTLIST, Field.SHAPE, Field.TOA, Field.GREETINGLINE, 115, Field.HYPERLINK, Field.GREETINGLINE, 77, Field.AUTOTEXT, Field.FORMCHECKBOX, Field.TOA, Field.GREETINGLINE, 115, Field.FILESIZE, Field.SHAPE, 115, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.HYPERLINK, 115, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 64, 64, Field.MERGESEQ, Field.ADDRESSBLOCK, Field.NOTEREF, Field.SHAPE, Field.ADVANCE, 99, Field.ADDRESSBLOCK, 82, Field.HYPERLINK, 99, Field.GREETINGLINE, 78, Field.FORMDROPDOWN, Field.MERGESEQ, Field.AUTOTEXT, Field.AUTOTEXTLIST};
    }

    public abstract void A0D();

    static {
        A0B();
        A03 = A0A(64, 7, 72);
        A04 = A0A(85, 24, 50);
        A05 = A0A(109, 16, 34);
    }

    public AbstractC1154aM(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, @Nullable C02590m c02590m, boolean z10) {
        this(c1059Xc, interfaceC0677Ia, str, c02590m, z10, false);
    }

    public AbstractC1154aM(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, @Nullable C02590m c02590m, boolean z10, boolean z11) {
        super(c1059Xc, interfaceC0677Ia, str);
        this.A01 = c02590m;
        this.A02 = z10;
        this.A00 = z11;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02530f
    public final void A0C() {
        C02590m c02590m = this.A01;
        if (c02590m != null) {
            c02590m.A07(super.A02);
        }
        A0D();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    public final void A0E(Map<String, String> extraData, @Nullable EnumC02520e enumC02520e) {
        C02590m c02590m;
        if (!TextUtils.isEmpty(super.A02)) {
            if (this instanceof FE) {
                super.A01.A9Y(super.A02, extraData);
            } else {
                InterfaceC0677Ia interfaceC0677Ia = super.A01;
                String str = super.A02;
                if (A07[6].length() != 8) {
                    A07[5] = "D2ZF";
                    interfaceC0677Ia.A9K(str, extraData);
                } else {
                    interfaceC0677Ia.A9K(str, extraData);
                }
            }
            boolean zA02 = EnumC02520e.A02(enumC02520e);
            if (A07[1].length() == 32) {
                throw new RuntimeException();
            }
            A07[0] = "X";
            boolean z10 = this.A01 != null;
            boolean isError = IK.A1p(super.A00);
            if (isError) {
                Map<String, String> navigationDataMap = new HashMap<>();
                boolean isError2 = !zA02;
                navigationDataMap.put(A03, Boolean.toString(isError2));
                navigationDataMap.put(A04, Boolean.toString(z10));
                String str2 = A05;
                boolean isError3 = this.A00;
                navigationDataMap.put(str2, Boolean.toString(isError3));
                super.A01.A9L(super.A02, navigationDataMap);
            }
            C02590m c02590m2 = this.A01;
            if (c02590m2 != null) {
                c02590m2.A06(enumC02520e);
                if (A07[6].length() != 8) {
                    A07[6] = "4hYdj7INWre5bef3R1byHGHBMmQCX";
                    if (zA02) {
                        c02590m = this.A01;
                        if (A07[6].length() != 8) {
                            String[] strArr = A07;
                            strArr[2] = "42brCgECckKxVuTsLxKp6fXlInYi7mUj";
                            strArr[4] = "SJ7s8Rg0tKhfkKPQamVQVBa2w2xrx0QV";
                            c02590m.A05();
                        } else {
                            c02590m.A05();
                        }
                    }
                } else {
                    A07[5] = "IMSq";
                    if (zA02) {
                        c02590m = this.A01;
                        if (A07[6].length() != 8) {
                            String[] strArr2 = A07;
                            strArr2[2] = "42brCgECckKxVuTsLxKp6fXlInYi7mUj";
                            strArr2[4] = "SJ7s8Rg0tKhfkKPQamVQVBa2w2xrx0QV";
                            c02590m.A05();
                        } else {
                            c02590m.A05();
                        }
                    }
                }
            } else {
                HashMap map = new HashMap();
                map.put(A0A(47, 10, 92), Long.toString(-1L));
                map.put(A0A(38, 9, 100), Long.toString(-1L));
                map.put(A0A(57, 7, ShapeTypes.RIBBON), EnumC02520e.A03.name());
                super.A01.A9b(super.A02, map);
            }
        }
        KZ.A02(super.A00, A0A(0, 12, 0));
    }

    public final boolean A0F(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter(A0A(71, 14, 39));
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            String universalLink = A0A(12, 26, 59);
            Intent launchIntent = new Intent(universalLink, KT.A00(queryParameter));
            launchIntent.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 30) {
                launchIntent.addFlags(1024);
            }
            boolean redirectedToApp = KG.A0B(super.A00, launchIntent);
            return redirectedToApp;
        } catch (KE unused) {
            return false;
        }
    }
}
