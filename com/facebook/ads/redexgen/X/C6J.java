package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C6J implements Callable<Boolean> {
    public static byte[] A02;
    public static String[] A03 = {"4L70rbdc", "PBHhMXx0npnpwTY", "91GJPzFmEyeOW3DYeKz29HPCrWXW0gNC", "umTRidE45okZulrVlJrHIV8", "kRbho3HgdeG0CdJ8rA209tRImftPXEnI", "60YY30c8MY", "ZuHjaYDngPTOcLYvMZdLe8TI8ruUn8GD", "lL0vcWHD5F"};
    public final C6I A00;
    public final /* synthetic */ C6M A01;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{114, 126, 109, 116, 106, 111, 43, Field.AUTONUMOUT, Field.SYMBOL, 56, Field.GOTOBUTTON};
        if (A03[1].length() != 15) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[7] = "XFV0lH04tD";
        strArr[5] = "8rdCtS3Igw";
    }

    static {
        A02();
    }

    public C6J(C6M c6m, C6I c6i) {
        this.A01 = c6m;
        this.A00 = c6i;
    }

    private final Boolean A00() throws Throwable {
        String strA01;
        if (C0720Jt.A02(this)) {
            return null;
        }
        try {
            TrafficStats.setThreadStatsTag(RecordTypes.EscherClientTextbox);
            if (this.A00.A04) {
                strA01 = A01(0, 6, 63);
            } else {
                strA01 = A01(6, 5, ShapeTypes.ELLIPSE_RIBBON_2);
            }
            String str = this.A00.A08;
            String creativeType = this.A00.A07;
            AnonymousClass06 anonymousClass06 = new AnonymousClass06(str, creativeType, this.A00.A06, strA01, this.A00.A02, this.A00.A05);
            anonymousClass06.A04 = this.A00.A03;
            anonymousClass06.A02 = this.A00.A01;
            anonymousClass06.A05 = this.A00.A04;
            if (C6P.A06(this.A01.A04)) {
                C6M.A0F.put(this.A00.A08, anonymousClass06);
            }
            return Boolean.valueOf(C6M.A03(this.A01.A04.A01()).AEP(anonymousClass06) != null);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
            return null;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (C0720Jt.A02(this)) {
            return null;
        }
        try {
            return A00();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
            return null;
        }
    }
}
