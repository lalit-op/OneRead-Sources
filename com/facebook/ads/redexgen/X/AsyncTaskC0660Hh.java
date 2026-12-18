package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC0660Hh extends AsyncTask<QS, Void, QF> implements QP {
    public static byte[] A04;
    public QH A00;
    public HO A01;
    public Exception A02;
    public Executor A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final QF A00(QS... qsArr) throws Throwable {
        if (C0720Jt.A02(this)) {
            return null;
        }
        try {
            if (qsArr != null) {
                try {
                    if (qsArr.length > 0) {
                        QF qfA0J = this.A01.A0J(qsArr[0]);
                        if (this.A01.A0K().A04() && qfA0J != null) {
                            String.format(Locale.US, A01(108, 21, 6), Integer.valueOf(qfA0J.A7m()), qfA0J.getUrl(), qfA0J.A5s());
                        }
                        if (qfA0J != null) {
                            return qfA0J;
                        }
                        throw new IllegalStateException(A01(87, 21, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
                    }
                } catch (Exception e4) {
                    this.A02 = e4;
                    if (this.A01.A0K().A04()) {
                        String.format(Locale.US, A01(64, 23, 98), e4.getMessage());
                    }
                    cancel(true);
                    return null;
                }
            }
            throw new IllegalArgumentException(A01(0, 64, 69));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
            return null;
        }
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-18, 25, -14, 30, 30, 26, -4, 15, Field.NUMWORDS, 31, 15, 29, 30, -2, 11, 29, 21, -54, 30, 11, 21, 15, 29, -54, 15, 34, 11, 13, 30, 22, Field.QUOTE, -54, 25, 24, 15, -54, 11, Field.NUMCHARS, 17, 31, 23, 15, 24, 30, -54, 25, 16, -54, 30, Field.QUOTE, 26, 15, -54, -14, 30, 30, 26, -4, 15, Field.NUMWORDS, 31, 15, 29, 30, 15, Field.NUMWORDS, Field.NUMWORDS, 23, -25, Field.SYMBOL, 44, 56, 60, 44, 58, 59, -25, Field.DDE, Field.DATA, 48, Field.MACROBUTTON, 44, 43, 1, -25, -20, 58, 36, 80, 80, 76, -4, 78, Field.SECTION, Field.AUTOTEXT, 76, Field.MERGESEQ, 74, Field.AUTOTEXT, Field.SECTION, -4, Field.FILESIZE, Field.AUTOTEXT, -4, 74, Field.ADDIN, Field.NOTEREF, Field.NOTEREF, -67, -48, -34, -37, -38, -39, -34, -48, -91, -117, -112, -49, -117, -109, -112, -34, -108, -91, 117, -112, -34};
    }

    public AsyncTaskC0660Hh(HO ho, QH qh2, Executor executor) {
        this.A01 = ho;
        this.A00 = qh2;
        this.A03 = executor;
    }

    private final void A03(QF result) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.AAZ(result);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QP
    public final void A5K(QS qs) {
        super.executeOnExecutor(this.A03, qs);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ QF doInBackground(QS[] qsArr) throws Throwable {
        if (C0720Jt.A02(this)) {
            return null;
        }
        try {
            return A00(qsArr);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.AAw(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(QF qf2) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            A03(qf2);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
