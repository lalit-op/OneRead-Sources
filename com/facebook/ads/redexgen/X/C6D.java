package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6D {
    public static byte[] A03;
    public static String[] A04 = {"fwnF9NqGlDDvd3tmLjHzlBLQ0vKEWHbi", "JyVh64c57ZQhNNoyVwIaBwBMCWCp47TX", "NiVjB9zhlvCIBmozr5iuMf4XPmRpTykj", "aMEAUKQnrJbxe7", "r8tEg4U8ig5A4Tipsx9WF382DZkzVk0N", "", "NXFd2c7X4J9ga52f6GNSRbndM6EeYerJ", "Iv2mUp4tdjLGTNz"};
    public static final AtomicBoolean A05;

    @Nullable
    public C1058Xb A00;

    @Nullable
    public String A01;

    @VisibleForTesting
    public final C0746Kw A02 = new C0746Kw(300000000000L, new C1066Xj(this));

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{114, 125, 114, 127, 124, 116, 42, 33, 48, Field.MACROBUTTON, 43, Field.AUTONUM, Field.GLOSSARY, 59, 48, 61, Field.AUTONUMOUT, 33, Field.MERGESEQ, Field.ADDRESSBLOCK, Field.MERGESEQ, Field.MERGESEQ, Field.ADDIN, Field.CONTROL, 86, Field.FORMCHECKBOX, 76, Field.ADDIN, Field.DOCPROPERTY, Field.ADDRESSBLOCK};
    }

    static {
        A04();
        A05 = new AtomicBoolean(false);
    }

    public static C8K A00(C1058Xb c1058Xb) {
        if (IK.A0z(c1058Xb)) {
            return C8L.A01(A01(0, 6, 104), A01(18, 12, 67), A01(6, 12, 63));
        }
        C8K c8kA00 = C8L.A00();
        String[] strArr = A04;
        if (strArr[2].charAt(0) != strArr[6].charAt(0)) {
            throw new RuntimeException();
        }
        A04[0] = "UkANKLN4N59lG96lj5R5seL3Uvk1PYyc";
        return c8kA00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C1058Xb c1058Xb;
        synchronized (this) {
            c1058Xb = this.A00;
        }
        if (c1058Xb == null) {
            return;
        }
        String strA7l = C8N.A00().A01(c1058Xb, true).A7l(A00(c1058Xb));
        synchronized (this) {
            this.A01 = strA7l;
        }
    }

    public static void A03() {
        A05.set(true);
    }

    public final synchronized String A06(C1058Xb c1058Xb) {
        this.A00 = c1058Xb;
        this.A00.A07().A9i();
        if (this.A00.A06().AFD() || ((A05.get() && IK.A1S(this.A00)) || this.A01 == null)) {
            A02();
            this.A02.A04().A03();
            A05.set(false);
        }
        this.A02.A06();
        return this.A01;
    }

    public final void A07() {
        this.A02.A05();
    }
}
