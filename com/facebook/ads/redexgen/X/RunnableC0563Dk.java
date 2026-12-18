package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0563Dk implements Runnable {
    public static byte[] A01;
    public static String[] A02 = {"trtHxdWfI8aUUasJnLCFOWNhTEgT5SfR", "ildDLLQ3Py5XZqRSamTTI6YoT50zpskF", "dVw5UxmZMKob3SUb3uvB6OES0lFAFJfM", "IR8fXYoB6j0jxnrkbU78JZ5o5XE94BNQ", "b3RCFjVWO3b8eRQaxF9", "jCTIeE11ZTJ65IoFy1xYkV7ELZ3vCqIN", "TgSfnKfrSSedvNLmmcoIbwvrw3BnVtDY", "eNW8IuS2yi6nO7dU30TIFIzk8f1M77f"};
    public final /* synthetic */ C0572Dt A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = (bArrCopyOfRange[i13] ^ i12) ^ 26;
            if (A02[0].charAt(19) == 't') {
                throw new RuntimeException();
            }
            A02[6] = "Wfj4XOUJd4uRzIFmDg2tyEJWBqTNOatQ";
            bArrCopyOfRange[i13] = (byte) i14;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{76, 110, 121, 100, 98, 99, Field.DDE, 107, 100, 97, 104, Field.DDE, 97, 98, 108, 105, 100, 99, 106, Field.DDE, 107, 108, 100, 97, 104, 105, Field.QUOTE, 12, Field.FILLIN, Field.BARCODE, Field.ASK, 36, Field.FILLIN, 41, 44, 5, 41, Field.ASK, 41, Field.GLOSSARY, Field.DDE, 58};
    }

    static {
        A01();
    }

    public RunnableC0563Dk(C0572Dt c0572Dt) {
        this.A00 = c0572Dt;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        DownloadAction[] actions;
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            try {
                actions = this.A00.A09.A03(this.A00.A0E);
            } catch (Throwable th2) {
                Log.e(A00(27, 15, 82), A00(0, 27, 23), th2);
                actions = new DownloadAction[0];
            }
            this.A00.A07.post(new RunnableC0562Dj(this, actions));
        } catch (Throwable th3) {
            C0720Jt.A00(th3, this);
        }
    }
}
