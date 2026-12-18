package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U8 implements QH {
    public static byte[] A01;
    public static String[] A02 = {"XEdsDf1ZbmPdObC9OTEW2z8", "P58GYLlTlw8ULSmid4", "Mge4MDnEmweXwYPX4YofvB", "Ml9Qgu3DLJEhAVMYvCD1k2vZQtwOfhBB", "E1ltw8QxIeAvk6pflmFLXm8YnaEq6i", "JKuYCHjaj2TXENBLxEiyXLq9QhlooG47", "FRLGU9mx00WiiljPewQioxO6UtPhxOrA", "0cr7cMD0TGsotYn7hqiGPP2awzQMRhBn"};
    public final /* synthetic */ C7N A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = (bArrCopyOfRange[i13] - i12) - 117;
            String[] strArr = A02;
            if (strArr[3].charAt(0) == strArr[6].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "sKECfnlovjgTE3hUnC6hiyxfwSx6iZYU";
            strArr2[6] = "FWGh7KUlNSgjRKrBTTVWdRGVuB2lw617";
            bArrCopyOfRange[i13] = (byte) i14;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-12, 18, 31, -40, Field.PAGEREF, -47, 21, 26, 36, 33, 18, Field.PAGEREF, 20, 25, -47, 20, 32, Field.ASK, 31, Field.PAGEREF, 22, Field.QUOTE, 36, -33, 1, Field.ASK, 48, Field.DDE, 30, Field.EQ, 32, Field.PAGEREF, 34, 33, -35, 32, 44, Field.GOTOBUTTON, 43, Field.EQ, 34, Field.GLOSSARY, 48, -21, -35, 15, 34, 48, Field.DDE, 44, 43, 48, 34, -9, -35};
    }

    static {
        A01();
    }

    public U8(C7N c7n) {
        this.A00 = c7n;
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAZ(QF qf2) {
        if (this.A00.A04().A8f() && qf2 != null) {
            String str = A00(24, 31, 72) + qf2.A5s();
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAw(Exception exc) {
        if (this.A00.A04().A8f()) {
            Log.e(C0688Il.A00(), A00(0, 24, 60), exc);
        }
    }
}
