package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(16)
public abstract class C3M extends AbstractC0560Dh {
    public static byte[] A0d;
    public static String[] A0e = {"el1NIdjJdnQk8rQ7yI3DLJMJGUNGpsaL", "cMnDkAErKs2M6cVzDcwdPqTaRDuVL2G6", "3Ljz1yFix4teFI07gFBJ1ZVJZ4Elk", "rfweshkfyu7YGNu9gmTN5aJbUxr0jD44", "UwDJ5OwzyxxJZbvw2og9SG", "E", "kELoxR7DFwuexd5ZjpenISH", "LMGopoJZLCWwOw1IQPtLBjMdbqq8sxxW"};
    public static final byte[] A0f;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaCodec A06;
    public Format A07;
    public BE<C1031Wa> A08;
    public BE<C1031Wa> A09;
    public C0551Ct A0A;
    public ByteBuffer A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public ByteBuffer[] A0S;
    public ByteBuffer[] A0T;
    public C0507Ap A0U;
    public final MediaCodec.BufferInfo A0V;
    public final C9S A0W;
    public final C1037Wg A0X;
    public final C1037Wg A0Y;

    @Nullable
    public final BF<C1031Wa> A0Z;
    public final Cz A0a;
    public final List<Long> A0b;
    public final boolean A0c;

    public static String A0Z(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0d, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = (bArrCopyOfRange[i13] ^ i12) ^ 57;
            if (A0e[5].length() == 20) {
                throw new RuntimeException();
            }
            A0e[0] = "GT4OiQXgMfCUtJ1QRZ1mZZkQ0KPtv7dD";
            bArrCopyOfRange[i13] = (byte) i14;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0j() {
        A0d = new byte[]{Field.DOCPROPERTY, Field.AUTOTEXTLIST, Field.NUMWORDS, 12, 13, Field.AUTOTEXTLIST, 23, 22, Field.AUTOTEXTLIST, 10, Field.NUMCHARS, 26, 12, 11, Field.NUMCHARS, Field.AUTOTEXTLIST, 29, Field.NUMCHARS, 26, 22, 29, Field.NUMCHARS, 11, Field.AUTOTEXTLIST, 24, 15, 24, 16, 21, 24, Field.NUMWORDS, 21, Field.NUMCHARS, Field.CONTROL, Field.AUTOTEXTLIST, Field.DDE, 11, 0, 16, 23, 30, Field.AUTOTEXTLIST, 13, 22, Field.AUTOTEXTLIST, 9, 11, 22, 26, Field.NUMCHARS, Field.NUMCHARS, 29, Field.AUTOTEXTLIST, 14, 16, 13, 17, Field.AUTOTEXTLIST, 19, 106, 106, 106, 106, 106, 107, 108, 109, 110, 104, 25, 106, 106, 24, 30, Field.NUMWORDS, 104, 111, 99, 106, 106, 106, 106, 106, 106, 107, 108, 98, 25, 31, 106, Field.NUMCHARS, 107, 105, 104, 106, 106, 106, 106, 106, 106, 107, 108, 111, 98, 98, 98, 110, 106, 30, 25, 31, 109, 107, 107, 98, Field.NUMWORDS, 106, 106, 106, 104, Field.NUMCHARS, 24, Field.NUMCHARS, 107, 25, 105, 107, 25, 105, 104, 109, 111, 30, 109, 98, 107, 108, 126, 104, 3, 4, 22, 15, Field.HYPERLINK, Field.SHAPE, 77, 74, 23, 59, Field.IMPORT, 44, Field.SYMBOL, 56, 0, Field.AUTONUM, 41, 100, Field.IMPORT, 33, Field.IMPORT, Field.IMPORT, Field.DDE, 43, 42, 100, Field.AUTONUM, 33, Field.AUTONUMLGL, Field.EQ, Field.DDE, Field.AUTONUM, 33, Field.IMPORT, 100, Field.IMPORT, 33, Field.FILLIN, Field.EQ, Field.AUTONUM, 33, 100, 32, 33, Field.FILLIN, 43, 32, 33, Field.AUTONUM, 100, 34, 43, Field.AUTONUM, 100, Field.FORMCHECKBOX, 111, 110, 99, 107, 42, 120, 111, 123, 127, 99, 120, 111, 121, 42, 107, 42, 78, 120, 103, Field.AUTOTEXTLIST, 111, 121, 121, 99, 101, 100, Field.FORMCHECKBOX, 107, 100, 107, 109, 111, 120, 34, 10, 11, 6, 14, 44, 0, 11, 10, 12, 61, 10, 1, 11, 10, 29, 10, 29, 42, Field.DATA, 61, Field.MERGESEQ, 32, 29, Field.NUMCHARS, 11, 10, 22, Field.MERGESEQ, 4, 19, 6, Field.MERGESEQ, 1, 0, 6, 80, 82, Field.FORMCHECKBOX, Field.EQ, Field.LISTNUM, 103, 102, 113, 112, 108, Field.EQ, 126, 105, 124, Field.EQ, 123, 122, 124, Field.EQ, 108, 122, 124, 106, 109, 122, 36, Field.ASK, Field.MACROBUTTON, Field.FILESIZE, Field.ASK, Field.BARCODE, 32, Field.FILESIZE, 42, Field.USERADDRESS, Field.GLOSSARY, 34, 36, Field.FILESIZE, Field.GLOSSARY, Field.DDEAUTO, Field.DATA, 36, Field.GLOSSARY, Field.DDEAUTO, Field.SYMBOL, Field.FILESIZE, Field.ASK, 59, Field.HYPERLINK, Field.BARCODE, 61, Field.DATA, Field.GREETINGLINE, 61, 36, 59, Field.GREETINGLINE, Field.ASK, Field.SYMBOL, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.BARCODE, Field.GREETINGLINE, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.MACROBUTTON, Field.BARCODE, Field.AUTONUMOUT, Field.AUTONUMLGL, 34, Field.GREETINGLINE, Field.EQ, Field.ASK, Field.MACROBUTTON, 14, 12, 25, 111, 15, Field.IMPORT, Field.DATA, Field.PAGEREF, Field.DATA, 32, 111, 41, 115, 119, 117, 111, Field.PAGEREF, 36, 34, Field.DDEAUTO, Field.PAGEREF, 36, 4, 6, 19, 101, 5, 61, 34, Field.GLOSSARY, 34, 42, 101, Field.QUOTE, 121, 125, 127, 101, Field.GLOSSARY, Field.DDEAUTO, Field.DATA, 36, Field.GLOSSARY, Field.DDEAUTO, 101, 56, Field.DDEAUTO, Field.DATA, Field.USERADDRESS, Field.SYMBOL, Field.DDEAUTO, 4, 6, 19, 101, 24, 14, 8, 101, 42, 61, Field.DATA, 101, Field.GLOSSARY, Field.DDEAUTO, Field.DATA, Field.MERGESEQ, Field.TOA, Field.BIDIOUTLINE, 42, Field.CONTROL, Field.SECTION, Field.FORMCHECKBOX, 42, 101, 114, 103, 42, 96, 97, 103, 42, 119, 97, 103, 113, 118, 97, 110, 108, 121, 15, 64, 77, 77, 86, Field.NOTEREF, Field.AUTOTEXT, Field.AUTOTEXT, Field.INCLUDETEXT, Field.FORMDROPDOWN, 15, Field.CONTROL, Field.NOTEREF, Field.FILESIZE, Field.INCLUDETEXT, 78, 15, Field.FILESIZE, Field.INCLUDETEXT, Field.SECTIONPAGES, 78, Field.FILESIZE, Field.INCLUDETEXT, Field.FORMDROPDOWN, 15, 64, Field.CONTROL, Field.SECTIONPAGES, Field.CONTROL, Field.DOCPROPERTY, 64, Field.AUTONUM, 121, 117, 116, 119, 127, 113, 123, Field.AUTONUM, 121, 110, 123, Field.AUTONUM, 124, 125, 123, 119, 124, 125, 106, Field.AUTONUM, 121, 111, 125, 107, 119, 117, 125, 114, 112, 101, 19, Field.BIDIOUTLINE, 80, Field.ADDIN, 82, Field.LISTNUM, Field.ADVANCE, Field.GREETINGLINE, 19, Field.BIDIOUTLINE, Field.MERGESEQ, Field.GREETINGLINE, 19, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.GREETINGLINE, 82, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.AUTOTEXT, 19, Field.BIDIOUTLINE, 74, Field.HYPERLINK, 78, 82, 80, Field.HYPERLINK, 19, 78, Field.HYPERLINK, Field.GREETINGLINE, Field.NOTEREF, Field.AUTOTEXT, Field.HYPERLINK, 123, 121, 108, 26, Field.FORMDROPDOWN, Field.HTMLCONTROL, Field.HTMLCONTROL, Field.FORMDROPDOWN, Field.HYPERLINK, Field.ADDIN, 26, Field.DOCPROPERTY, Field.DOCPROPERTY, Field.CONTROL, 26, 80, Field.ADDIN, Field.CONTROL, Field.HTMLCONTROL, 80, Field.ADDIN, Field.FORMTEXT, Field.SHAPE, Field.ADDRESSBLOCK, Field.NOTEREF, Field.USERADDRESS, 119, 127, 127, 119, 124, 117, Field.USERADDRESS, 102, 127, 98, 114, 121, 99, Field.USERADDRESS, 116, 117, 115, 127, 116, 117, 98, Field.ASK, 36, Field.EQ, Field.FORMCHECKBOX, Field.NUMWORDS, 2, Field.FORMCHECKBOX, 31, 0, 13, 12, 6, Field.AUTONUM, 13, 12, 10, 6, 13, 12, Field.NUMWORDS, Field.FORMCHECKBOX, 8, 31, 10, Field.SYMBOL, Field.FILLIN, Field.FORMCHECKBOX, 43, Field.SHAPE, Field.HTMLCONTROL, Field.LISTNUM, 11, 21, 117, 25, 109, 106, 104, 105, 119, 23, 125, 2, 10, 10, Field.LISTNUM, Field.INCLUDETEXT, 36, Field.INCLUDEPICTURE, Field.USERADDRESS, Field.SYMBOL, Field.SYMBOL, 76, 82, Field.GOTOBUTTON, Field.MERGESEQ, 42, Field.FILLIN, 42, 11, 0, 9, 6, 6, 13, 4, Field.FILESIZE, 11, 7, 29, 6, Field.NUMCHARS, 4, 8, 9, 1, 14, 0, 18, 21, 2, 36, 8, 3, 2, 4, 125, 108, 123, 127, 106, 123, Field.ADDRESSBLOCK, 113, 122, 123, 125, 36, Field.NUMCHARS, 10, 25, 17, 22, Field.SYMBOL, 22, Field.NUMCHARS, Field.USERADDRESS, 29, 29, Field.NUMCHARS, Field.SYMBOL, Field.MACROBUTTON, 48, 42, Field.EQ, 59, 58, Field.DDE, 106, 96, 99, 121, 98, 104, 105, 126, Field.FORMDROPDOWN, 96, 120, 105, 1, 20, 9, 19, 22, 3, 20, 64, 74, 26, 24, 24, 24, Field.USERADDRESS, Field.MACROBUTTON, Field.BARCODE, Field.EQ, Field.USERADDRESS, 34, 125, 122, 111, 124, 122, 77, 97, 106, 107, 109, Field.SECTIONPAGES, Field.SHAPE, Field.LISTNUM, Field.CONTROL, Field.FORMTEXT, Field.SHAPE, Field.CONTROL, Field.MACROBUTTON, Field.DDE, 32, 48, 44};
    }

    public abstract int A1B(Cz cz, BF<C1031Wa> bf2, Format format) throws D2;

    public abstract void A1N(C0551Ct c0551Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws D2;

    public abstract boolean A1P(long j10, long j11, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i10, int i11, long j12, boolean z10) throws C9F;

    static {
        A0j();
        A0f = C0671Hs.A0h(A0Z(59, 76, 99));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C3M(int i10, Cz cz, @Nullable BF<C1031Wa> bf2, boolean z10) {
        super(i10);
        HD.A04(C0671Hs.A02 >= 16);
        this.A0a = (Cz) HD.A01(cz);
        this.A0Z = bf2;
        this.A0c = z10;
        this.A0X = new C1037Wg(0);
        this.A0Y = C1037Wg.A02();
        this.A0W = new C9S();
        this.A0b = new ArrayList();
        this.A0V = new MediaCodec.BufferInfo();
        this.A01 = 0;
        this.A02 = 0;
    }

    private int A0W(String str) {
        if (C0671Hs.A02 <= 25 && A0Z(263, 25, 38).equals(str) && (C0671Hs.A06.startsWith(A0Z(625, 7, 38)) || C0671Hs.A06.startsWith(A0Z(597, 7, 83)) || C0671Hs.A06.startsWith(A0Z(604, 7, 97)) || C0671Hs.A06.startsWith(A0Z(618, 7, 48)))) {
            return 2;
        }
        if (C0671Hs.A02 < 24) {
            if (A0Z(338, 22, ShapeTypes.CLOUD_CALLOUT).equals(str) || A0Z(360, 29, ShapeTypes.ACCENT_BORDER_CALLOUT_1).equals(str)) {
                if (!A0Z(683, 8, 102).equals(C0671Hs.A03)) {
                    if (!A0Z(691, 12, 53).equals(C0671Hs.A03)) {
                        if (!A0Z(703, 7, 95).equals(C0671Hs.A03)) {
                            if (A0Z(732, 7, 15).equals(C0671Hs.A03)) {
                                return 1;
                            }
                            return 0;
                        }
                        return 1;
                    }
                    return 1;
                }
                return 1;
            }
            return 0;
        }
        return 0;
    }

    private final long A0X() {
        return 0L;
    }

    public static MediaCodec.CryptoInfo A0Y(C1037Wg c1037Wg, int i10) {
        MediaCodec.CryptoInfo cryptoInfoA02 = c1037Wg.A02.A02();
        if (i10 == 0) {
            return cryptoInfoA02;
        }
        if (cryptoInfoA02.numBytesOfClearData == null) {
            cryptoInfoA02.numBytesOfClearData = new int[1];
        }
        int[] iArr = cryptoInfoA02.numBytesOfClearData;
        int i11 = iArr[0];
        if (A0e[2].length() == 1) {
            throw new RuntimeException();
        }
        String[] strArr = A0e;
        strArr[7] = "NOzrMPRB76F8DdbUb3OPVPb4rTNpEGvY";
        strArr[3] = "IDmZDsJhwqXuUzopfYWLVElAjmr2DtdU";
        iArr[0] = i11 + i10;
        return cryptoInfoA02;
    }

    private ByteBuffer A0a(int i10) {
        if (C0671Hs.A02 >= 21) {
            return this.A06.getInputBuffer(i10);
        }
        ByteBuffer byteBuffer = this.A0S[i10];
        String[] strArr = A0e;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[7] = "akmimywpCQzy2zgGqC6e1Zi0HtFx9MqZ";
        strArr2[3] = "4g16x1WFaX1F1Ai56lyJAgpz1Kjl0dDQ";
        return byteBuffer;
    }

    private ByteBuffer A0b(int i10) {
        if (C0671Hs.A02 >= 21) {
            return this.A06.getOutputBuffer(i10);
        }
        return this.A0T[i10];
    }

    private void A0c() {
        if (C0671Hs.A02 < 21) {
            this.A0S = this.A06.getInputBuffers();
            MediaCodec mediaCodec = this.A06;
            if (A0e[5].length() == 20) {
                throw new RuntimeException();
            }
            A0e[2] = "BQUwUvW99pDNY9ExELsrhPAvhUrne6";
            this.A0T = mediaCodec.getOutputBuffers();
        }
    }

    private void A0d() throws C9F {
        if (this.A02 == 2) {
            A1G();
            A1I();
        } else {
            this.A0N = true;
            A1H();
        }
    }

    private void A0e() {
        if (C0671Hs.A02 < 21) {
            this.A0T = this.A06.getOutputBuffers();
        }
    }

    private void A0f() throws C9F {
        MediaFormat outputFormat = this.A06.getOutputFormat();
        if (this.A00 != 0 && outputFormat.getInteger(A0Z(739, 5, ShapeTypes.ELLIPSE_RIBBON_2)) == 32 && outputFormat.getInteger(A0Z(716, 6, 111)) == 32) {
            this.A0O = true;
            return;
        }
        if (this.A0I) {
            outputFormat.setInteger(A0Z(632, 13, 81), 1);
        }
        A1K(this.A06, outputFormat);
    }

    private void A0g() {
        if (C0671Hs.A02 < 21) {
            this.A0S = null;
            this.A0T = null;
        }
    }

    private void A0h() {
        this.A03 = -1;
        this.A0X.A01 = null;
    }

    private void A0i() {
        this.A04 = -1;
        this.A0B = null;
    }

    private void A0k(C0552Cv c0552Cv) throws C9F {
        throw C9F.A01(c0552Cv, A0y());
    }

    private boolean A0l() {
        if (A0Z(ShapeTypes.FLOW_CHART_OR, 6, 111).equals(C0671Hs.A05)) {
            if (!A0Z(ShapeTypes.FLOW_CHART_TERMINATOR, 4, ShapeTypes.RIBBON_2).equals(C0671Hs.A06)) {
                if (A0Z(ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 4, 19).equals(C0671Hs.A06)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        A0d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0142, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014a, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r14.A0G == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        r14.A0K = true;
        r14.A06.queueInputBuffer(r14.A03, 0, 0, 0, 4);
        A0h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0163, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0164, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
    
        throw com.facebook.ads.redexgen.X.C9F.A01(r1, A0y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
        if (r8.A05() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        r14.A0X.A07();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0197, code lost:
    
        if (r14.A01 != 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0199, code lost:
    
        r14.A01 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x019b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ac, code lost:
    
        if (r8.A05() == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean A0m() throws com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C3M.A0m():boolean");
    }

    private boolean A0n() {
        return this.A04 >= 0;
    }

    private boolean A0o(long j10) {
        int size = this.A0b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.A0b.get(i10).longValue() == j10) {
                this.A0b.remove(i10);
                int i11 = A0e[1].charAt(18);
                if (i11 != 119) {
                    throw new RuntimeException();
                }
                A0e[5] = "GAQPkPxILqrNxqRn";
                return true;
            }
        }
        return false;
    }

    private boolean A0p(long j10, long j11) throws C9F {
        boolean processedOutputBuffer;
        int iDequeueOutputBuffer;
        if (!A0n()) {
            if (this.A0F && this.A0K) {
                try {
                    iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
                } catch (IllegalStateException unused) {
                    A0d();
                    if (this.A0N) {
                        A1G();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
            }
            if (iDequeueOutputBuffer >= 0) {
                if (this.A0O) {
                    this.A0O = false;
                    this.A06.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    return true;
                }
                int outputIndex = this.A0V.size;
                if (outputIndex == 0) {
                    int outputIndex2 = this.A0V.flags;
                    if ((outputIndex2 & 4) != 0) {
                        A0d();
                        return false;
                    }
                }
                this.A04 = iDequeueOutputBuffer;
                this.A0B = A0b(iDequeueOutputBuffer);
                ByteBuffer byteBuffer = this.A0B;
                if (byteBuffer != null) {
                    int outputIndex3 = this.A0V.offset;
                    byteBuffer.position(outputIndex3);
                    ByteBuffer byteBuffer2 = this.A0B;
                    int i10 = this.A0V.offset;
                    int outputIndex4 = this.A0V.size;
                    int i11 = i10 + outputIndex4;
                    if (A0e[2].length() != 1) {
                        String[] strArr = A0e;
                        strArr[4] = "FaJE2XiArfhYqeNyfkTyaQ";
                        strArr[6] = "HvmGKe0EFE5f200jghUPQNW";
                        byteBuffer2.limit(i11);
                    }
                }
                this.A0P = A0o(this.A0V.presentationTimeUs);
            } else if (A0e[5].length() != 20) {
                A0e[1] = "HT1pBWWLOYy8PEf8scwcSavywhmMK5P3";
                if (iDequeueOutputBuffer == -2) {
                    A0f();
                    String[] strArr2 = A0e;
                    String str = strArr2[4];
                    String str2 = strArr2[6];
                    int length = str.length();
                    int outputIndex5 = str2.length();
                    if (length == outputIndex5) {
                        return true;
                    }
                    A0e[5] = "todLl0dSZi0vPTtgICo1ottwNzErViL";
                    return true;
                }
                if (A0e[0].charAt(8) == 's') {
                    throw new RuntimeException();
                }
                A0e[5] = "4PVEqwR";
                if (iDequeueOutputBuffer == -3) {
                    A0e();
                    return true;
                }
                boolean z10 = this.A0G;
                if (A0e[0].charAt(8) == 's') {
                    throw new RuntimeException();
                }
                A0e[1] = "oPTnjsm2EBoNSW7B2QwBvulptlCCgQiW";
                if (z10 && (this.A0M || this.A02 == 2)) {
                    A0d();
                }
                return false;
            }
            throw new RuntimeException();
        }
        if (this.A0F && this.A0K) {
            try {
                processedOutputBuffer = A1P(j10, j11, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
            } catch (IllegalStateException unused2) {
                A0d();
                if (this.A0N) {
                    A1G();
                }
                return false;
            }
        } else {
            processedOutputBuffer = A1P(j10, j11, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
        }
        if (processedOutputBuffer) {
            A1J(this.A0V.presentationTimeUs);
            boolean processedOutputBuffer2 = (this.A0V.flags & 4) != 0;
            A0i();
            if (!processedOutputBuffer2) {
                return true;
            }
            A0d();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:12:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    public static boolean A0q(C0551Ct c0551Ct) {
        String str;
        String name;
        String str2;
        String name2;
        String name3;
        String str3 = c0551Ct.A02;
        if (C0671Hs.A02 <= 17) {
            String name4 = A0Z(573, 24, 80);
            if (!name4.equals(str3)) {
                String name5 = A0Z(426, 31, 24);
                if (!name5.equals(str3)) {
                    str = C0671Hs.A05;
                    name = A0Z(ShapeTypes.FLOW_CHART_OR, 6, 111);
                    if (name.equals(str)) {
                        str2 = C0671Hs.A06;
                        name2 = A0e[5];
                        if (name2.length() != 20) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0e;
                        strArr[4] = "ta8dfTbq5GbSxrQo9R7BCH";
                        strArr[6] = "TLzt7USKw6C8aMs6TrECz9n";
                        name3 = A0Z(ShapeTypes.FLOW_CHART_CONNECTOR, 4, 32);
                        if (name3.equals(str2) || !c0551Ct.A05) {
                        }
                    }
                    return false;
                }
            }
        } else {
            str = C0671Hs.A05;
            name = A0Z(ShapeTypes.FLOW_CHART_OR, 6, 111);
            if (name.equals(str)) {
                str2 = C0671Hs.A06;
                name2 = A0e[5];
                if (name2.length() != 20) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0e;
                strArr2[4] = "ta8dfTbq5GbSxrQo9R7BCH";
                strArr2[6] = "TLzt7USKw6C8aMs6TrECz9n";
                name3 = A0Z(ShapeTypes.FLOW_CHART_CONNECTOR, 4, 32);
                if (name3.equals(str2)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A0r(String str) {
        if (C0671Hs.A02 > 23 || !A0Z(548, 25, 41).equals(str)) {
            if (C0671Hs.A02 <= 19) {
                if (!A0Z(710, 6, 17).equals(C0671Hs.A03) || (!A0Z(457, 31, 33).equals(str) && !A0Z(488, 38, 4).equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A0s(String str) {
        return C0671Hs.A02 == 21 && A0Z(526, 22, 13).equals(str);
    }

    public static boolean A0t(String str) {
        return C0671Hs.A02 < 18 || (C0671Hs.A02 == 18 && (A0Z(389, 15, ShapeTypes.ACCENT_BORDER_CALLOUT_1).equals(str) || A0Z(404, 22, 61).equals(str))) || (C0671Hs.A02 == 19 && C0671Hs.A06.startsWith(A0Z(611, 7, 3)) && (A0Z(245, 18, 92).equals(str) || A0Z(263, 25, 38).equals(str)));
    }

    public static boolean A0u(String str, Format format) {
        return C0671Hs.A02 < 21 && format.A0P.isEmpty() && A0Z(313, 25, 73).equals(str);
    }

    public static boolean A0v(String str, Format format) {
        return C0671Hs.A02 <= 18 && format.A05 == 1 && A0Z(288, 25, 82).equals(str);
    }

    private boolean A0w(boolean z10) throws C9F {
        if (this.A08 == null || (!z10 && this.A0c)) {
            return false;
        }
        int iA7i = this.A08.A7i();
        if (iA7i != 1) {
            return iA7i != 4;
        }
        BC bcA6f = this.A08.A6f();
        int drmSessionState = A0y();
        throw C9F.A01(bcA6f, drmSessionState);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public void A12() {
        this.A07 = null;
        try {
            A1G();
            try {
                if (this.A08 != null) {
                    this.A0Z.AEA(this.A08);
                }
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    this.A08 = null;
                    this.A09 = null;
                    String[] strArr = A0e;
                    if (strArr[7].charAt(15) == strArr[3].charAt(15)) {
                        throw new RuntimeException();
                    }
                    A0e[0] = "7dwj0KBDIsFyzp5b78UdOB5dCWX1QTuU";
                } catch (Throwable th2) {
                    this.A08 = null;
                    this.A09 = null;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th3;
                } finally {
                    this.A08 = null;
                    this.A09 = null;
                }
            }
        } catch (Throwable th4) {
            try {
                if (this.A08 != null) {
                    this.A0Z.AEA(this.A08);
                }
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th4;
                } finally {
                    this.A08 = null;
                    this.A09 = null;
                }
            } catch (Throwable th5) {
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th5;
                } finally {
                    this.A08 = null;
                    this.A09 = null;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public void A13() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public void A14() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public void A15(long j10, boolean z10) throws C9F {
        this.A0M = false;
        this.A0N = false;
        if (this.A06 != null) {
            A1F();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public void A16(boolean z10) throws C9F {
        this.A0U = new C0507Ap();
    }

    public int A1A(MediaCodec mediaCodec, C0551Ct c0551Ct, Format format, Format format2) {
        return 0;
    }

    public final MediaCodec A1C() {
        return this.A06;
    }

    public final C0551Ct A1D() {
        return this.A0A;
    }

    public C0551Ct A1E(Cz cz, Format format, boolean z10) throws D2 {
        return cz.A6T(format.A0O, z10);
    }

    public void A1F() throws C9F {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        this.A0C = false;
        this.A0O = false;
        if (this.A0H || ((this.A0E && this.A0K) || this.A02 != 0)) {
            A1G();
            A1I();
        } else {
            this.A06.flush();
            this.A0J = false;
        }
        if (this.A0L && this.A07 != null) {
            this.A01 = 1;
        }
    }

    public void A1G() {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        A0g();
        this.A0A = null;
        this.A0L = false;
        this.A0J = false;
        this.A0D = false;
        this.A0H = false;
        this.A00 = 0;
        this.A0G = false;
        this.A0E = false;
        this.A0I = false;
        this.A0C = false;
        this.A0O = false;
        this.A0K = false;
        this.A01 = 0;
        this.A02 = 0;
        if (this.A06 != null) {
            this.A0U.A01++;
            try {
                this.A06.stop();
                try {
                    this.A06.release();
                    this.A06 = null;
                    BE<C1031Wa> be2 = this.A08;
                    if (be2 != null && this.A09 != be2) {
                        try {
                            this.A0Z.AEA(be2);
                        } finally {
                            this.A08 = null;
                        }
                    }
                } catch (Throwable th2) {
                    this.A06 = null;
                    BE<C1031Wa> be3 = this.A08;
                    if (A0e[1].charAt(18) != 'w') {
                        throw new RuntimeException();
                    }
                    A0e[1] = "xSjaYNEZ4qh1ZPx8xTwjTufaVWwElX5P";
                    if (be3 != null && this.A09 != be3) {
                        try {
                            this.A0Z.AEA(be3);
                        } finally {
                            this.A08 = null;
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    this.A06.release();
                    this.A06 = null;
                    BE<C1031Wa> be4 = this.A08;
                    if (be4 != null && this.A09 != be4) {
                        try {
                            this.A0Z.AEA(be4);
                        } finally {
                            this.A08 = null;
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    this.A06 = null;
                    BE<C1031Wa> be5 = this.A08;
                    if (be5 != null) {
                        BE<C1031Wa> be6 = this.A09;
                        if (A0e[1].charAt(18) != 'w') {
                            throw new RuntimeException();
                        }
                        A0e[0] = "vD6SaWSNQpnT2etBhelIXAl4LKAzAMEb";
                        if (be6 != be5) {
                            try {
                                this.A0Z.AEA(be5);
                            } finally {
                                this.A08 = null;
                            }
                        }
                    }
                    throw th4;
                }
            }
        }
    }

    public void A1H() throws C9F {
    }

    public final void A1I() throws C9F {
        Format format;
        long j10;
        if (this.A06 != null || (format = this.A07) == null) {
            return;
        }
        this.A08 = this.A09;
        String str = format.A0O;
        MediaCrypto mediaCryptoA00 = null;
        String[] strArr = A0e;
        if (strArr[7].charAt(15) == strArr[3].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[7] = "pTVSxclXptnWdkcsOldSnbHbt080oNsP";
        strArr2[3] = "3A2dqVKC7anzB9bdQIqtLGHUlM9PHMrl";
        boolean zA01 = false;
        BE<C1031Wa> be2 = this.A08;
        if (be2 != null) {
            C1031Wa c1031Wa = (C1031Wa) be2.A75();
            if (c1031Wa == null) {
                if (this.A08.A6f() == null) {
                    return;
                }
            } else {
                mediaCryptoA00 = c1031Wa.A00();
                zA01 = c1031Wa.A01(str);
            }
            if (A0l()) {
                int iA7i = this.A08.A7i();
                if (iA7i != 1) {
                    if (iA7i != 4) {
                        return;
                    }
                } else {
                    throw C9F.A01(this.A08.A6f(), A0y());
                }
            }
        }
        C0551Ct c0551Ct = this.A0A;
        String[] strArr3 = A0e;
        String str2 = strArr3[4];
        String mimeType = strArr3[6];
        if (str2.length() == mimeType.length()) {
            throw new RuntimeException();
        }
        A0e[5] = "oPP6wTkKkwktIyM";
        if (c0551Ct == null) {
            try {
                this.A0A = A1E(this.A0a, this.A07, zA01);
                if (this.A0A == null && zA01) {
                    this.A0A = A1E(this.A0a, this.A07, false);
                    if (this.A0A != null) {
                        String strA0Z = A0Z(227, 18, 86);
                        StringBuilder sb2 = new StringBuilder();
                        String mimeType2 = A0Z(153, 40, ShapeTypes.ELLIPSE_RIBBON_2);
                        sb2.append(mimeType2);
                        sb2.append(str);
                        String mimeType3 = A0Z(0, 58, 64);
                        sb2.append(mimeType3);
                        String mimeType4 = this.A0A.A02;
                        sb2.append(mimeType4);
                        String mimeType5 = A0Z(58, 1, 4);
                        sb2.append(mimeType5);
                        String mimeType6 = sb2.toString();
                        Log.w(strA0Z, mimeType6);
                    }
                }
            } catch (D2 e4) {
                A0k(new C0552Cv(this.A07, e4, zA01, -49998));
            }
            if (this.A0A == null) {
                A0k(new C0552Cv(this.A07, (Throwable) null, zA01, -49999));
            }
        }
        if (!A1Q(this.A0A)) {
            return;
        }
        String str3 = this.A0A.A02;
        this.A00 = A0W(str3);
        this.A0D = A0u(str3, this.A07);
        this.A0H = A0t(str3);
        this.A0G = A0q(this.A0A);
        this.A0E = A0r(str3);
        this.A0F = A0s(str3);
        this.A0I = A0v(str3, this.A07);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            StringBuilder sb3 = new StringBuilder();
            String mimeType7 = A0Z(659, 12, 39);
            sb3.append(mimeType7);
            sb3.append(str3);
            String mimeType8 = sb3.toString();
            C0668Hp.A02(mimeType8);
            this.A06 = MediaCodec.createByCodecName(str3);
            C0668Hp.A00();
            String mimeType9 = A0Z(645, 14, 94);
            C0668Hp.A02(mimeType9);
            A1N(this.A0A, this.A06, this.A07, mediaCryptoA00);
            C0668Hp.A00();
            String mimeType10 = A0Z(722, 10, 55);
            C0668Hp.A02(mimeType10);
            this.A06.start();
            C0668Hp.A00();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            A1O(str3, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            A0c();
        } catch (Exception e10) {
            A0k(new C0552Cv(this.A07, e10, zA01, str3));
        }
        if (A7i() == 2) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            String mimeType11 = A0e[5];
            if (mimeType11.length() == 20) {
                throw new RuntimeException();
            }
            A0e[0] = "PmY0JvPcAmgMlvk30PUrAfvygqaUDHom";
            j10 = jElapsedRealtime3 + 1000;
        } else {
            j10 = -9223372036854775807L;
        }
        this.A05 = j10;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0U.A00++;
    }

    public void A1J(long j10) {
    }

    public void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C9F {
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    public void A1L(Format format) throws C9F {
        DrmInitData drmInitData;
        MediaCodec mediaCodec;
        boolean z10;
        Format format2 = this.A07;
        this.A07 = format;
        Format oldFormat = this.A07;
        DrmInitData drmInitData2 = oldFormat.A0H;
        if (format2 == null) {
            drmInitData = null;
        } else {
            drmInitData = format2.A0H;
        }
        if (!C0671Hs.A0g(drmInitData2, drmInitData)) {
            Format oldFormat2 = this.A07;
            if (oldFormat2.A0H != null) {
                BF<C1031Wa> bf2 = this.A0Z;
                if (bf2 != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    Format oldFormat3 = this.A07;
                    this.A09 = bf2.A2Q(looperMyLooper, oldFormat3.A0H);
                    BE<C1031Wa> be2 = this.A09;
                    if (be2 == this.A08) {
                        this.A0Z.AEA(be2);
                    }
                } else {
                    throw C9F.A01(new IllegalStateException(A0Z(193, 34, 51)), A0y());
                }
            } else {
                this.A09 = null;
            }
        }
        boolean z11 = false;
        if (this.A09 == this.A08 && (mediaCodec = this.A06) != null) {
            C0551Ct c0551Ct = this.A0A;
            Format oldFormat4 = this.A07;
            int iA1A = A1A(mediaCodec, c0551Ct, format2, oldFormat4);
            if (iA1A != 0) {
                if (iA1A == 1) {
                    z11 = true;
                } else if (iA1A == 3) {
                    z11 = true;
                    this.A0L = true;
                    if (A0e[1].charAt(18) != 'w') {
                        throw new RuntimeException();
                    }
                    A0e[5] = "470Pj9QxuaVscsy8pk25MlpSOfE9YJj";
                    this.A01 = 1;
                    int i10 = this.A00;
                    if (i10 != 2) {
                        if (i10 == 1) {
                            Format oldFormat5 = this.A07;
                            if (oldFormat5.A0F == format2.A0F) {
                                Format oldFormat6 = this.A07;
                                z10 = oldFormat6.A08 == format2.A08;
                            }
                        }
                    }
                    this.A0C = z10;
                } else {
                    throw new IllegalStateException();
                }
            }
        }
        if (!z11) {
            if (this.A0J) {
                this.A02 = 1;
            } else {
                A1G();
                A1I();
            }
        }
    }

    public void A1M(C1037Wg c1037Wg) {
    }

    public void A1O(String str, long j10, long j11) {
    }

    public boolean A1Q(C0551Ct c0551Ct) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public boolean A8h() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public boolean A8r() {
        return (this.A07 == null || this.A0R || (!A18() && !A0n() && (this.A05 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.A05))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:0: B:20:0x0071->B:42:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:26:0x0084->B:44:?, LOOP_END, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AEH(long j10, long j11) throws C9F {
        int result;
        if (this.A0N) {
            A1H();
            String[] strArr = A0e;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A0e[0] = "lwFTUI1opuqPhbxVYngJAvB4EigDaO53";
            return;
        }
        if (this.A07 == null) {
            this.A0Y.A07();
            int result2 = A10(this.A0W, this.A0Y, true);
            if (result2 == -5) {
                A1L(this.A0W.A00);
            } else {
                if (result2 == -4) {
                    HD.A04(this.A0Y.A04());
                    this.A0M = true;
                    A0d();
                    return;
                }
                return;
            }
        }
        A1I();
        String[] strArr2 = A0e;
        if (strArr2[4].length() != strArr2[6].length()) {
            A0e[0] = "eroLcdOpjUP85EYGmYhVy7jJ6XqjjMHN";
            if (this.A06 != null) {
                C0668Hp.A02(A0Z(671, 12, 65));
                while (A0p(j10, j11)) {
                }
                while (A0m()) {
                }
                C0668Hp.A00();
            } else {
                this.A0U.A07 += A0z(j10);
                this.A0Y.A07();
                result = A10(this.A0W, this.A0Y, false);
                if (result == -5) {
                    A1L(this.A0W.A00);
                } else if (result == -4) {
                    HD.A04(this.A0Y.A04());
                    this.A0M = true;
                    A0d();
                }
            }
        } else {
            A0e[1] = "qeXDyPBokWYcVwHFGawdRvPvaKboAA5h";
            if (this.A06 != null) {
                C0668Hp.A02(A0Z(671, 12, 65));
                while (A0p(j10, j11)) {
                }
                while (A0m()) {
                }
                C0668Hp.A00();
            } else {
                this.A0U.A07 += A0z(j10);
                this.A0Y.A07();
                result = A10(this.A0W, this.A0Y, false);
                if (result == -5) {
                    A1L(this.A0W.A00);
                } else if (result == -4) {
                    HD.A04(this.A0Y.A04());
                    this.A0M = true;
                    A0d();
                }
            }
        }
        this.A0U.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04809n
    public final int AFY(Format format) throws C9F {
        try {
            return A1B(this.A0a, this.A0Z, format);
        } catch (D2 e4) {
            throw C9F.A01(e4, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh, com.facebook.ads.redexgen.X.InterfaceC04809n
    public final int AFa() {
        return 8;
    }
}
