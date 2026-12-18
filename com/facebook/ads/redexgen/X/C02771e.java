package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(16)
public final class C02771e extends C3M implements HT {
    public static byte[] A0E;
    public static String[] A0F = {"2QlMa6qwn7PgdSN4l85jvs7nWajl1MES", "7IDLWOxlh1sFSIB31zRzFYQ7PMnWp72Y", "sIqK", "BoflpFUQeBwwM6pd17Qd", "rQg4TubfQMsXj8fsx3Kc9qFAo71Wl6cI", "0mBM", "Xb0wUTlMwSXhcbJOEuklFsawZUYnk", "6gVYRFlBQUgMJoz7eJC1LBuasB8Ybt5d"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final AL A0C;
    public final AR A0D;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{Field.PAGEREF, Field.FILLIN, Field.GOTOBUTTON, Field.INCLUDETEXT, Field.SYMBOL, Field.GLOSSARY, 41, Field.INCLUDETEXT, 11, 11, 9, Field.INCLUDETEXT, 14, 15, 9, 6, 4, 17, 103, Field.DDEAUTO, Field.ASK, Field.ASK, Field.DDEAUTO, Field.PAGEREF, 44, 103, 59, Field.DATA, Field.USERADDRESS, 103, Field.DDE, 44, 42, Field.ASK, Field.DDE, 44, 59, 111, 96, 106, 124, 97, 103, 106, 32, 125, 97, 104, 122, 121, 111, 124, 107, 32, 98, 107, 111, 96, 108, 111, 109, 101, 108, 120, 105, 100, 98, 34, 127, 108, 122, 61, Field.AUTONUM, Field.BARCODE, 48, 48, 59, Field.GOTOBUTTON, 115, 61, Field.EQ, 43, 48, 42, 59, Field.AUTONUM, 33, 60, Field.BARCODE, Field.FILLIN, Field.AUTONUM, 13, 0, 23, 10, 20, 9, 17, 0, 82, Field.GREETINGLINE, Field.FORMCHECKBOX, 18, 86, Field.ADDIN, Field.AUTOTEXT, 74, Field.MERGESEQ, 18, 76, 86, Field.FILESIZE, Field.LISTNUM, 3, 7, 3, 11, Field.GLOSSARY, Field.DDE, Field.AUTONUM, 48, Field.DDE, Field.AUTONUM, 43, Field.ASK, 125, 111, 99, 126, 98, 107, Field.QUOTE, 124, 111, 122, 107, 29, 15, 3, 29, Field.NUMWORDS, 0, 9, Field.NOTEREF, Field.CONTROL, 64, Field.ADDRESSBLOCK, Field.ADVANCE, Field.GREETINGLINE, Field.FORMTEXT, Field.CONTROL};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C02771e(Context context, Cz cz, @Nullable BF<C1031Wa> bf2, boolean z10, @Nullable Handler handler, @Nullable AM am, @Nullable A7 a10, AE... aeArr) {
        this(context, cz, bf2, z10, handler, am, new C1044Wn(a10, aeArr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C02771e(Context context, Cz cz, @Nullable BF<C1031Wa> bf2, boolean z10, @Nullable Handler handler, @Nullable AM am, AR ar) {
        super(1, cz, bf2, z10);
        this.A0B = context.getApplicationContext();
        this.A0D = ar;
        this.A0C = new AL(handler, am);
        ar.AEy(new C1042Wl(this));
    }

    private int A00(C0551Ct c0551Ct, Format format) {
        PackageManager packageManager;
        if (C0671Hs.A02 < 24) {
            if (A04(15, 22, 10).equals(c0551Ct.A02)) {
                boolean z10 = true;
                if (C0671Hs.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null) {
                    boolean needsRawDecoderWorkaround = packageManager.hasSystemFeature(A04(37, 25, 77));
                    if (needsRawDecoderWorkaround) {
                        z10 = false;
                    }
                }
                if (z10) {
                    return -1;
                }
            }
        }
        return format.A09;
    }

    private final int A01(C0551Ct c0551Ct, Format format, Format[] formatArr) {
        int maxInputSize = A00(c0551Ct, format);
        return maxInputSize;
    }

    @SuppressLint({"InlinedApi"})
    private final MediaFormat A02(Format format, String str, int i10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(ShapeTypes.BORDER_CALLOUT_3, 4, 45), str);
        mediaFormat.setInteger(A04(71, 13, 29), format.A05);
        mediaFormat.setInteger(A04(ShapeTypes.ELLIPSE_RIBBON_2, 11, 77), format.A0C);
        D5.A06(mediaFormat, format.A0P);
        D5.A04(mediaFormat, A04(99, 14, ShapeTypes.ELLIPSE_RIBBON), i10);
        if (C0671Hs.A02 >= 23) {
            mediaFormat.setInteger(A04(ShapeTypes.WEDGE_RECT_CALLOUT, 8, 28), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long jA6M = this.A0D.A6M(A8h());
        if (jA6M != Long.MIN_VALUE) {
            if (!this.A08) {
                long newCurrentPositionUs = this.A05;
                jA6M = Math.max(newCurrentPositionUs, jA6M);
            }
            this.A05 = jA6M;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (C0671Hs.A02 < 24 && A04(0, 15, 41).equals(str)) {
            if (A04(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 7, 45).equals(C0671Hs.A05)) {
                if (!C0671Hs.A03.startsWith(A04(ShapeTypes.FLOW_CHART_CONNECTOR, 8, ShapeTypes.BORDER_CALLOUT_3)) && !C0671Hs.A03.startsWith(A04(84, 7, 16))) {
                    boolean zStartsWith = C0671Hs.A03.startsWith(A04(91, 8, 38));
                    if (A0F[0].charAt(11) == 'E') {
                        throw new RuntimeException();
                    }
                    A0F[7] = "opGrTNmI0QvRBzLgsKXfoISibxDPDheH";
                    if (zStartsWith) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int iA00 = HV.A00(str);
        return iA00 != 0 && this.A0D.A8g(iA00);
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A12() {
        try {
            this.A0D.AE4();
            try {
                super.A12();
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                String[] strArr = A0F;
                if (strArr[5].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                A0F[0] = "oD9vMZ2y7vvHJ8P8Vn8jWHJMMQFHYWzQ";
            } catch (Throwable th2) {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                super.A12();
                throw th3;
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A13() {
        super.A13();
        this.A0D.ADW();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A15(long j10, boolean z10) throws C9F {
        super.A15(j10, z10);
        this.A0D.reset();
        this.A05 = j10;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A16(boolean z10) throws C9F {
        super.A16(z10);
        this.A0C.A05(this.A0U);
        int i10 = A11().A00;
        if (i10 != 0) {
            this.A0D.A5E(i10);
        } else {
            this.A0D.A4r();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1A(MediaCodec mediaCodec, C0551Ct c0551Ct, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[PHI: r1
  0x00bd: PHI (r1v7 'tunnelingSupport' int) = (r1v5 'tunnelingSupport' int), (r1v10 'tunnelingSupport' int) binds: [B:61:0x00db, B:48:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1B(Cz cz, BF<C1031Wa> bf2, Format format) throws D2 {
        int tunnelingSupport;
        String str = format.A0O;
        boolean z10 = false;
        if (!HV.A09(str)) {
            return 0;
        }
        int i10 = C0671Hs.A02 >= 21 ? 32 : 0;
        boolean zA0x = AbstractC0560Dh.A0x(bf2, format.A0H);
        int i11 = 4;
        if (zA0x) {
            boolean supportsFormatDrm = A09(str);
            if (A0F[0].charAt(11) == 69) {
                throw new RuntimeException();
            }
            A0F[7] = "6sleKLNQpbvHoKVWyK7EUP7qImvC8hiJ";
            if (supportsFormatDrm && cz.A7J() != null) {
                return i10 | 8 | 4;
            }
        }
        String mimeType = A04(62, 9, 78);
        if ((mimeType.equals(str) && !this.A0D.A8g(format.A0A)) || !this.A0D.A8g(2)) {
            return 1;
        }
        boolean requiresSecureDecryption = false;
        DrmInitData drmInitData = format.A0H;
        if (drmInitData != null) {
            for (int tunnelingSupport2 = 0; tunnelingSupport2 < drmInitData.A01; tunnelingSupport2++) {
                requiresSecureDecryption |= drmInitData.A01(tunnelingSupport2).A03;
            }
        }
        C0551Ct c0551CtA6T = cz.A6T(str, requiresSecureDecryption);
        if (c0551CtA6T == null) {
            return (!requiresSecureDecryption || cz.A6T(str, false) == null) ? 1 : 2;
        }
        if (!zA0x) {
            return 2;
        }
        if (C0671Hs.A02 >= 21) {
            int i12 = format.A0C;
            if (A0F[7].charAt(27) != 51) {
                String[] strArr = A0F;
                strArr[6] = "YbsTws3ypMFNM7ai4KKw1OCVUgQ1r";
                strArr[3] = "Svs1q3oiD8cOh72XtRNv";
                tunnelingSupport = -1;
                if (i12 != -1) {
                    if (c0551CtA6T.A0G(format.A0C)) {
                    }
                }
            } else {
                tunnelingSupport = -1;
                if (i12 != -1) {
                    if (c0551CtA6T.A0G(format.A0C)) {
                    }
                }
            }
            if (format.A05 == tunnelingSupport || c0551CtA6T.A0F(format.A05)) {
                z10 = true;
            }
        } else {
            z10 = true;
        }
        if (!z10) {
            i11 = 3;
        }
        return i10 | 8 | i11;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final C0551Ct A1E(Cz cz, Format format, boolean z10) throws D2 {
        C0551Ct passthroughDecoderInfo;
        if (A09(format.A0O) && (passthroughDecoderInfo = cz.A7J()) != null) {
            return passthroughDecoderInfo;
        }
        return super.A1E(cz, format, z10);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1H() throws C9F {
        try {
            this.A0D.ADX();
        } catch (AQ e4) {
            throw C9F.A01(e4, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C9F {
        int i10;
        int[] iArr;
        int encoding;
        MediaFormat mediaFormat2 = this.A06;
        if (mediaFormat2 != null) {
            String string = mediaFormat2.getString(A04(ShapeTypes.BORDER_CALLOUT_3, 4, 45));
            String[] strArr = A0F;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[5] = "rkxX";
            strArr2[2] = "9ODr";
            i10 = HV.A00(string);
            mediaFormat = this.A06;
        } else {
            i10 = this.A04;
        }
        int integer = mediaFormat.getInteger(A04(71, 13, 29));
        int integer2 = mediaFormat.getInteger(A04(ShapeTypes.ELLIPSE_RIBBON_2, 11, 77));
        if (this.A09 && integer == 6 && (encoding = this.A00) < 6) {
            iArr = new int[encoding];
            for (int i11 = 0; i11 < encoding; i11++) {
                iArr[i11] = i11;
            }
        } else {
            iArr = null;
        }
        try {
            this.A0D.A49(i10, integer, integer2, 0, iArr, this.A02, this.A03);
        } catch (AN e4) {
            throw C9F.A01(e4, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1L(Format format) throws C9F {
        int i10;
        super.A1L(format);
        this.A0C.A03(format);
        if (A04(62, 9, 78).equals(format.A0O)) {
            i10 = format.A0A;
        } else {
            i10 = 2;
        }
        this.A04 = i10;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1M(C1037Wg c1037Wg) {
        if (this.A07 && !c1037Wg.A03()) {
            if (Math.abs(c1037Wg.A00 - this.A05) > 500000) {
                this.A05 = c1037Wg.A00;
            }
            this.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1N(C0551Ct c0551Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c0551Ct, format, A19());
        this.A09 = A08(c0551Ct.A02);
        this.A0A = c0551Ct.A04;
        MediaFormat mediaFormatA02 = A02(format, c0551Ct.A01 == null ? A04(62, 9, 78) : c0551Ct.A01, this.A01);
        mediaCodec.configure(mediaFormatA02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = mediaFormatA02;
            MediaFormat mediaFormat = this.A06;
            String str = format.A0O;
            String codecMimeType = A04(ShapeTypes.BORDER_CALLOUT_3, 4, 45);
            mediaFormat.setString(codecMimeType, str);
            return;
        }
        this.A06 = null;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1O(String str, long j10, long j11) {
        this.A0C.A06(str, j10, j11);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final boolean A1P(long j10, long j11, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i10, int i11, long j12, boolean z10) throws Exception {
        if (this.A0A && (i11 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i10, false);
            return true;
        }
        if (z10) {
            mediaCodec.releaseOutputBuffer(i10, false);
            this.A0U.A08++;
            this.A0D.A8B();
            return true;
        }
        try {
            if (!this.A0D.A88(byteBuffer, j12)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i10, false);
            this.A0U.A06++;
            return true;
        } catch (AO | AQ e4) {
            throw C9F.A01(e4, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh, com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final HT A74() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C04679a A7O() {
        return this.A0D.A7O();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final long A7R() {
        if (A7i() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh, com.facebook.ads.redexgen.X.InterfaceC04779k
    public final void A8C(int i10, Object obj) throws C9F {
        if (i10 == 2) {
            this.A0D.setVolume(((Float) obj).floatValue());
        } else if (i10 != 3) {
            super.A8C(i10, obj);
        } else {
            this.A0D.AEo((A6) obj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8h() {
        return super.A8h() && this.A0D.A8h();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8r() {
        return this.A0D.A8G() || super.A8r();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C04679a AF4(C04679a c04679a) {
        return this.A0D.AF4(c04679a);
    }
}
