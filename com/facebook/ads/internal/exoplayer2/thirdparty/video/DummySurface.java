package com.facebook.ads.internal.exoplayer2.thirdparty.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.redexgen.X.C0671Hs;
import com.facebook.ads.redexgen.X.HD;
import com.facebook.ads.redexgen.X.HandlerThreadC0676Hy;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(17)
public final class DummySurface extends Surface {
    public static int A03;
    public static boolean A04;
    public static byte[] A05;
    public boolean A00;
    public final boolean A01;
    public final HandlerThreadC0676Hy A02;

    static {
        A04();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{Field.MERGESEQ, Field.TOA, Field.SECTIONPAGES, Field.ADDIN, Field.MERGESEQ, 86, Field.LISTNUM, Field.ADDIN, 126, 124, 97, 122, 107, 109, 122, 107, 106, Field.ADDIN, 109, 97, 96, 122, 107, 96, 122, 9, 11, 0, 19, 7, 4, 30, 19, Field.BARCODE, Field.SYMBOL, Field.USERADDRESS, 42, Field.DDE, Field.GLOSSARY, 41, 32, 41, Field.BARCODE, Field.BARCODE, 19, Field.GLOSSARY, Field.QUOTE, 34, 56, 41, Field.AUTONUMOUT, 56, Field.DDEAUTO, 21, 8, 14, 11, 11, 20, 9, 15, 30, 31, Field.HTMLCONTROL, 11, 9, 18, 20, 9, Field.HTMLCONTROL, 15, 20, Field.HTMLCONTROL, 58, 43, Field.GOTOBUTTON, Field.HTMLCONTROL, 23, 30, 13, 30, 23, Field.HTMLCONTROL, 74, 76, Field.MACROBUTTON, Field.BARCODE, Field.LISTNUM, Field.ADDRESSBLOCK, Field.GREETINGLINE, Field.HTMLCONTROL, 19, Field.NUMCHARS, 22, 0, 29, Field.NUMWORDS, 22, Field.BIDIOUTLINE, 26, 19, 0, 22, 5, 19, 0, 23, Field.BIDIOUTLINE, 4, 0, Field.BIDIOUTLINE, 26, Field.NUMWORDS, 21, 26, Field.DDE, 2, 23, 0, 20, 29, 0, 31, 19, Field.NUMCHARS, 17, 23, 117, 103, 107, 117, 115, 104, 97};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static synchronized boolean A05(Context context) {
        boolean z10;
        z10 = true;
        if (!A04) {
            A03 = C0671Hs.A02 < 24 ? 0 : A00(context);
            A04 = true;
        }
        if (A03 == 0) {
            z10 = false;
        }
        return z10;
    }

    public DummySurface(HandlerThreadC0676Hy handlerThreadC0676Hy, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.A02 = handlerThreadC0676Hy;
        this.A01 = z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (A02(85, 6, androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes.CLOUD_CALLOUT).equals(com.facebook.ads.redexgen.X.C0671Hs.A06) != false) goto L8;
     */
    @android.annotation.TargetApi(24)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A00(android.content.Context r6) {
        /*
            int r0 = com.facebook.ads.redexgen.X.C0671Hs.A02
            r5 = 26
            r4 = 0
            if (r0 >= r5) goto L2a
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0671Hs.A05
            r2 = 127(0x7f, float:1.78E-43)
            r1 = 7
            r0 = 21
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L29
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0671Hs.A06
            r2 = 85
            r1 = 6
            r0 = 120(0x78, float:1.68E-43)
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L2a
        L29:
            return r4
        L2a:
            int r0 = com.facebook.ads.redexgen.X.C0671Hs.A02
            if (r0 >= r5) goto L43
            android.content.pm.PackageManager r3 = r6.getPackageManager()
            r2 = 91
            r1 = 36
            r0 = 97
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r3.hasSystemFeature(r0)
            if (r0 != 0) goto L43
            return r4
        L43:
            android.opengl.EGLDisplay r1 = android.opengl.EGL14.eglGetDisplay(r4)
            r0 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r3 = android.opengl.EGL14.eglQueryString(r1, r0)
            if (r3 != 0) goto L50
            return r4
        L50:
            r2 = 0
            r1 = 25
            r0 = 29
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L60
            return r4
        L60:
            r2 = 25
            r1 = 27
            r0 = 95
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L72
            r0 = 1
        L71:
            return r0
        L72:
            r0 = 2
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface.A00(android.content.Context):int");
    }

    public static DummySurface A01(Context context, boolean z10) {
        A03();
        HD.A04(!z10 || A05(context));
        return new HandlerThreadC0676Hy().A04(z10 ? A03 : 0);
    }

    public static void A03() {
        if (C0671Hs.A02 >= 17) {
        } else {
            throw new UnsupportedOperationException(A02(52, 33, 104));
        }
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.A02) {
            if (!this.A00) {
                this.A02.A05();
                this.A00 = true;
            }
        }
    }
}
