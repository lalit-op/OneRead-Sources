package com.facebook.ads.redexgen.X;

import android.content.pm.PackageManager;
import android.util.Base64;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0963Th extends K1 {
    public static byte[] A02;
    public static String[] A03 = {"jAsZfZwQ15YE1xm95Uum6vWOaDH1Az8A", "fi77qJmjg5Rwb", "EORDPJJatEjTyV", "9q4WoxWSHvvys", "ZnqFv4LDFQ916SUcrxzb43hFVVFJOLFp", "nu1Fhr1q5Uq1RKDrD4GP42DLl0Uj", "wJhiR1cxoop1phUk5wYOXEGX7ooerIC3", "cvoiCCK"};
    public final /* synthetic */ C0703Ja A00;
    public final /* synthetic */ C0705Jd A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{10, Field.MERGESEQ, Field.AUTOTEXTLIST, Field.INCLUDETEXT, Field.FORMCHECKBOX, Field.NOTEREF, Field.NOTEREF, Field.INCLUDEPICTURE, Field.ADVANCE, Field.AUTOTEXTLIST, 77, Field.INCLUDEPICTURE, Field.SHAPE, 101, Field.INCLUDETEXT, 11, Field.FILESIZE, 78, Field.SHAPE, Field.BIDIOUTLINE, Field.INCLUDETEXT, Field.AUTOTEXTLIST, 64, 11, Field.NOTEREF, Field.INCLUDETEXT, Field.FILESIZE, Field.FILESIZE, 78, Field.NOTEREF, Field.SHAPE, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.FILESIZE};
    }

    static {
        A02();
    }

    public C0963Th(C0705Jd c0705Jd, C0703Ja c0703Ja) {
        this.A01 = c0705Jd;
        this.A00 = c0703Ja;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (LA.A00(this.A01.A04) != L9.A07) {
            AnonymousClass81.A08(this.A01.A04);
            C03985y.A07(this.A01.A04);
            boolean z10 = true;
            Map<String, String> mapA08 = this.A00.A08(C8N.A00().A01(this.A01.A04, true).A6d());
            this.A01.A02 = mapA08;
            try {
                PackageManager packageManager = this.A01.A04.getPackageManager();
                if (packageManager != null) {
                    mapA08.put(A00(1, 12, ShapeTypes.BORDER_CALLOUT_3), new String(Base64.encode((this.A01.A04.getPackageName() + A00(0, 1, 93) + packageManager.getInstallerPackageName(this.A01.A04.getPackageName())).getBytes(), 2)));
                }
            } catch (Exception unused) {
            }
            try {
                if (this.A00.A05() != JF.A03 && this.A00.A05() != JF.A05 && this.A00.A05() != JF.A04 && this.A00.A05() != null) {
                    z10 = false;
                }
                QG qgA02 = QY.A02(z10, this.A01.A04);
                String str = this.A01.A06;
                QU qu = new QU();
                Map<String, String> adRequestParameters = this.A01.A02;
                qgA02.ADU(str, qu.A05(adRequestParameters).A08(), this.A01.A03(LC.A00(), this.A00));
                return;
            } catch (Exception e4) {
                AdErrorType adRequestFailed = AdErrorType.AD_REQUEST_FAILED;
                String message = e4.getMessage();
                C0R c0rA0E = this.A01.A04.A0E();
                if (A03[5].length() == 14) {
                    throw new RuntimeException();
                }
                String[] strArr = A03;
                strArr[3] = "KP51TgwZ8p9oo";
                strArr[2] = "i0Q8y5VFLDaPT7";
                c0rA0E.A2k(LC.A01(this.A01.A00), adRequestFailed.getErrorCode(), message, adRequestFailed.isPublicError());
                this.A01.A0D(JA.A01(adRequestFailed, message));
                return;
            }
        }
        this.A01.A09();
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = A00(13, 21, 92);
        this.A01.A04.A0E().A2k(LC.A01(this.A01.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A01.A0D(new JA(adErrorType, errorMessage));
    }
}
