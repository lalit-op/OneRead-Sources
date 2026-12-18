package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0564Dl implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ C0572Dt A00;
    public final /* synthetic */ DownloadAction[] A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.LEFT_RIGHT_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{30, Field.AUTONUMLGL, Field.DDE, Field.AUTONUMOUT, Field.AUTONUM, Field.AUTONUMLGL, 59, Field.USERADDRESS, 23, 59, Field.AUTONUMOUT, 59, 61, Field.BARCODE, Field.DATA, 105, Field.BIDIOUTLINE, Field.MERGESEQ, 74, 80, 74, 77, 80, Field.CONTROL, Field.GREETINGLINE, 25, Field.HYPERLINK, Field.LISTNUM, 77, 80, 86, Field.CONTROL, 74, 25, Field.SHAPE, Field.HYPERLINK, 80, Field.DOCPROPERTY, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 23};
    }

    public RunnableC0564Dl(C0572Dt c0572Dt, DownloadAction[] downloadActionArr) {
        this.A00 = c0572Dt;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.A09.A02(this.A01);
            } catch (IOException e4) {
                Log.e(A00(0, 15, 36), A00(15, 26, 71), e4);
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
