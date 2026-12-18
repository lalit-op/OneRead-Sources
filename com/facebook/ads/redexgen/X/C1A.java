package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(16)
public final class C1A extends C3M {
    public static boolean A0b;
    public static boolean A0c;
    public static byte[] A0d;
    public static String[] A0e = {"1acRM6Cf6EhxOJODmj0H0eP8VC35ZmTt", "cV9GjlkLQwwiHa", "i1c6IC1hwgIn8DthxqNi0XpoGO8BN4qE", "gFn4mUSFpSKHUauCdH5nTsZh8y8bn5UZ", "9nkQNk0PAkkX03QPU4alH8fTsKo9h28D", "s2uNxYIY6duU338ylAtcR72UhbPyFCsP", "VOm8bC2ft6X0ZlQ", "HWs0n0OHt4vGmZ"};
    public static final int[] A0f;
    public I3 A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public Surface A0N;
    public Surface A0O;
    public I2 A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final int A0T;
    public final long A0U;
    public final Context A0V;
    public final I6 A0W;
    public final IF A0X;
    public final boolean A0Y;
    public final long[] A0Z;
    public final long[] A0a;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Point A02(C0551Ct c0551Ct, Format format) throws D2 {
        boolean z10 = format.A08 > format.A0F;
        int i10 = z10 ? format.A08 : format.A0F;
        int i11 = z10 ? format.A0F : format.A08;
        float f10 = i11 / i10;
        for (int i12 : A0f) {
            int i13 = (int) (i12 * f10);
            if (i12 <= i10 || i13 <= i11) {
                return null;
            }
            if (C0671Hs.A02 >= 21) {
                int i14 = z10 ? i13 : i12;
                if (!z10) {
                    i12 = i13;
                }
                Point pointA0E = c0551Ct.A0E(i14, i12);
                if (c0551Ct.A0H(pointA0E.x, pointA0E.y, format.A01)) {
                    return pointA0E;
                }
            } else {
                int iA04 = C0671Hs.A04(i12, 16) * 16;
                int iA05 = C0671Hs.A04(i13, 16) * 16;
                if (iA04 * iA05 <= D4.A00()) {
                    int i15 = z10 ? iA05 : iA04;
                    if (!z10) {
                        iA04 = iA05;
                    }
                    return new Point(i15, iA04);
                }
            }
        }
        return null;
    }

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0d, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0d = new byte[]{10, 13, 11, 10, Field.ADDRESSBLOCK, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.SHAPE, 112, 118, 112, 117, 6, 118, 119, 106, 112, 119, 1, 108, Field.NUMCHARS, Field.NUMWORDS, 29, Field.NUMCHARS, 126, 13, 15, 14, 9, Field.GREETINGLINE, 11, 15, 76, 58, 61, 61, 61, 32, 108, Field.EQ, Field.FORMCHECKBOX, 64, 64, 64, 0, Field.NUMCHARS, 5, 3, 64, Field.AUTONUM, Field.EQ, 48, Field.EQ, 96, Field.AUTONUMLGL, Field.SYMBOL, 64, Field.AUTONUM, Field.EQ, Field.MACROBUTTON, Field.EQ, 96, Field.AUTONUMLGL, Field.SYMBOL, Field.ADDIN, 86, Field.INCLUDETEXT, Field.ADDIN, 82, Field.DOCPROPERTY, Field.FORMCHECKBOX, Field.ADDRESSBLOCK, Field.HYPERLINK, Field.SHAPE, 77, 74, 74, 102, 106, 113, 100, 101, 24, Field.DATA, 44, 56, 9, Field.AUTONUM, Field.DDEAUTO, 60, 43, 20, 80, 100, 99, 112, 78, Field.SHAPE, 126, 101, 116, 78, Field.QUOTE, 9, 7, 10, 8, 0, 102, 122, 19, Field.QUOTE, Field.MACROBUTTON, 32, Field.IMPORT, Field.DATA, 32, Field.SECTION, Field.DOCPROPERTY, 42, Field.SECTION, Field.FORMDROPDOWN, Field.ADDIN, 80, Field.ADVANCE, 61, Field.DDE, Field.USERADDRESS, 41, Field.AUTONUM, Field.USERADDRESS, 32, Field.USERADDRESS, 43, 41, 77, Field.MACROBUTTON, Field.SECTION, Field.IMPORT, 36, 76, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.SECTIONPAGES, 43, 61, Field.INCLUDETEXT, Field.FORMTEXT, 103, 116, 108, 21, 18, 20, 29, Field.DOCPROPERTY, Field.FORMTEXT, Field.AUTOTEXT, Field.DDEAUTO, Field.PAGEREF, Field.TOA, Field.SHAPE, Field.ASK, Field.ASK, Field.ADDIN, 125, 118, 119, 113, Field.GOTOBUTTON, 127, 115, 106, Field.GOTOBUTTON, 96, 119, 97, 125, 126, 103, 102, 123, 125, 124, Field.GOTOBUTTON, 115, 118, 120, 103, 97, 102, 119, 118, Field.GOTOBUTTON, 102, 125, Field.DATA, Field.GOTOBUTTON, 104, Field.INCLUDETEXT, Field.FORMTEXT, Field.SECTIONPAGES, Field.INCLUDETEXT, 120, 26, 15, 127, 124, 126, 121, 122, 115, 106, 120, 126, 96, 126, 12, 96, 111, 77, 80, 124, 117, 108, 126, 120, 102, 119, 86, 77, Field.BIDIOUTLINE, 43, 34, 59, 41, Field.GLOSSARY, Field.EQ, Field.USERADDRESS, Field.NUMCHARS, 7, 3, 44, Field.PAGEREF, 60, Field.DDEAUTO, Field.DATA, Field.AUTONUM, 59, 8, 16, Field.AUTONUM, Field.EQ, Field.INCLUDEPICTURE, 112, 99, 116, Field.DOCPROPERTY, 114, 103, 116, Field.AUTOTEXTLIST, Field.DOCPROPERTY, 30, 107, 105, 105, 105, 43, Field.GREETINGLINE, Field.BIDIOUTLINE, Field.BIDIOUTLINE, Field.GREETINGLINE, 11, 126, 124, 124, 123, 127, 10, 11, 8, 8, 64, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.IMPORT, Field.AUTONUMLGL, Field.LISTNUM, Field.GLOSSARY, Field.DDEAUTO, Field.DDE, 41, 30, 107, 107, 105, 105, 25, Field.USERADDRESS, Field.MACROBUTTON, 44, 58, Field.NUMCHARS, Field.IMPORT, 58, 60, Field.AUTONUMOUT, 127, 4, Field.MACROBUTTON, 58, 56, Field.USERADDRESS, 60, Field.ASK, 25, Field.DDE, Field.USERADDRESS, Field.GOTOBUTTON, 58, 12, Field.AUTONUM, Field.PAGEREF, 58, 115, 127, Field.DATA, Field.ASK, 32, 33, 42, 42, 48, Field.DATA, Field.DDE, Field.QUOTE, Field.HYPERLINK, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.SHAPE, 42, 36, 34, Field.QUOTE, Field.DATA, Field.DATA, Field.GOTOBUTTON, Field.USERADDRESS, 58, 58, Field.BIDIOUTLINE, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.ADVANCE, 33, Field.GLOSSARY, 41, Field.DATA, Field.QUOTE, Field.QUOTE, Field.SYMBOL, Field.AUTONUMLGL, Field.EQ, Field.EQ, Field.CONTROL, 80, Field.ADVANCE, Field.ADDIN, 22, 24, 30, 31, 20, 20, 14, 2, 6, 6, 96, 103, 98, 96, Field.ADVANCE, Field.LISTNUM, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 86, 86, 76, Field.INCLUDETEXT, Field.ADDIN, Field.SHAPE, Field.ASK, 36, Field.QUOTE, 43, 127, 113, 119, 118, 125, 125, 103, 111, 122, 116, 15, 11, 14, 13, 58, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.MACROBUTTON, 56, 56, 34, 42, Field.BARCODE, Field.EQ, 74, Field.NOTEREF, 76, Field.INCLUDETEXT, 12, 34, 4, 5, 14, 14, 20, 8, 9, 7, 124, 126, 122, 120, Field.MERGESEQ, 101, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.TOA, Field.TOA, Field.FORMDROPDOWN, Field.MERGESEQ, 78, 64, 59, Field.BARCODE, 61, Field.AUTONUMLGL, 44, Field.MACROBUTTON, Field.ASK, Field.DATA, 42, Field.TOA, 44, 97, 126, 106, 104, 100, 4, 97, 9, 22, 23, 15, 18, 108, 9, 119, 80, Field.HYPERLINK, Field.CONTROL, 80, Field.CONTROL, Field.FORMTEXT, 19, 102, 11, 9, 12, 0, 13, 16, Field.NOTEREF, Field.AUTONUM, Field.MACROBUTTON, 98, Field.IMPORT, Field.MACROBUTTON, 22, Field.NUMWORDS, 14, 18, 10, 20, 4, Field.NUMWORDS, 101, 125, 120, 121, 127, 8, 112, Field.ASK, Field.USERADDRESS, Field.AUTONUM, 58, 41, Field.ASK, 44, Field.USERADDRESS, Field.FORMTEXT, 76, Field.AUTOTEXTLIST, Field.IMPORT, Field.AUTONUMLGL, 29, Field.NUMCHARS, 17, 25, 59, 23, Field.NUMCHARS, 29, Field.NUMWORDS, Field.DDEAUTO, 17, Field.NUMCHARS, 29, 23, 42, 29, 22, Field.NUMCHARS, 29, 10, 29, 10, 114, 106, 117, 120, 117, 125, 30, 8, 101, 100, 97, 26, 115, 101, 8, 10, 14, 119, Field.DATA, 42, Field.BARCODE, Field.TOA, 0, 8, 8, 0, 11, 2, 44, 13, 6, Field.MACROBUTTON, 15, 22, 16, 86, Field.IMPORT, 41, Field.AUTOTEXT, Field.SECTION, Field.NOTEREF, 96, 8, 5, Field.GOTOBUTTON, 32, 80, Field.AUTOTEXT, Field.ADVANCE, Field.DOCPROPERTY, 82, Field.GLOSSARY, Field.QUOTE, Field.AUTONUMOUT, 61, Field.FORMTEXT, Field.SECTION, Field.MERGESEQ, 42, 61, Field.AUTONUMOUT, 76, Field.MERGESEQ, 74, Field.IMPORT, 32, 41, Field.ADDIN, 86, 86, Field.FILESIZE, Field.AUTOTEXTLIST, 80, 124, 126, 99, Field.NUMWORDS, 127, 16, Field.DATA, 33, Field.DDEAUTO, Field.AUTONUMOUT, Field.GLOSSARY, Field.DDE, 118, Field.HYPERLINK, 97, 112, 97, 60, Field.PAGEREF, Field.BARCODE, Field.CONTROL, 59, Field.AUTOTEXT, Field.DDE, 20, 5, 20, Field.NOTEREF, 80, 76, 77, 34, Field.TOA, 58, 3, 97, 103, 98, 109, 8, 14, 10, 12, Field.AUTONUMOUT, Field.ADDIN, Field.CONTROL, 82, 120, 29, 26, 24, 25, 119, 19, Field.ADDIN, 77, Field.EQ, Field.AUTONUM, Field.HYPERLINK, Field.FILESIZE, Field.SHAPE, Field.DOCPROPERTY, 25, 16, 121, 118, Field.SECTION, Field.CONTROL, Field.MERGESEQ, Field.NOTEREF, Field.ADDIN, 80, 77, Field.MERGESEQ, 74, Field.CONTROL, 4, Field.ADDIN, 74, Field.AUTOTEXT, 74, Field.MERGESEQ, Field.FORMDROPDOWN, 74, 10, 4, 103, Field.MERGESEQ, 64, Field.SECTION, Field.FORMCHECKBOX, 4, Field.TOA, Field.FILESIZE, Field.BIDIOUTLINE, 4, 86, Field.SECTION, Field.CONTROL, Field.MERGESEQ, Field.NOTEREF, Field.ADDIN, 80, 77, Field.MERGESEQ, 74, 30, 4, Field.NUMWORDS, 30, 24, 101, 12, Field.NUMCHARS, 30, 121, 125, Field.INCLUDETEXT, 123, 118, 99, 114, Field.NOTEREF, Field.FORMCHECKBOX, 101, 120, 107, 125, 12, 18, 8, 12, 15, 121, 1, 23, 102, 120, 98, 102, 101, 13, Field.MACROBUTTON, Field.PAGEREF, Field.ADVANCE, 74, Field.SHAPE, 82, Field.CONTROL, 33, Field.INCLUDETEXT, 82, Field.QUOTE, 61, Field.DATA, Field.PAGEREF, 32, Field.ADDRESSBLOCK, 15, Field.AUTONUMOUT, Field.AUTONUMOUT, 123, Field.AUTONUM, 58, Field.AUTONUMLGL, 34, 123, Field.DATA, Field.GLOSSARY, 41, Field.USERADDRESS, 58, Field.AUTONUM, 123, 56, Field.MACROBUTTON, 58, Field.AUTONUMLGL, 60, Field.USERADDRESS, Field.DATA, 119, 123, Field.DATA, Field.AUTONUMOUT, 123, Field.BARCODE, 41, Field.AUTONUMOUT, 43, 43, Field.GOTOBUTTON, Field.AUTONUMLGL, 60, 123, Field.AUTONUMOUT, 61, 61, Field.DATA, Field.USERADDRESS, Field.GLOSSARY, 97, 123, Field.INCLUDEPICTURE, 36, 64, 36, Field.PAGEREF, Field.ADDIN, Field.ADVANCE, Field.IMPORT, Field.ADVANCE, 44, Field.FORMCHECKBOX, 43, 60, Field.BARCODE, 12, 17, 102, 12, Field.NUMWORDS, 23, 114, 117, 117, 112, 86, 61, Field.USERADDRESS, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.GREETINGLINE, Field.INCLUDEPICTURE, 14, 108, 100, 25, Field.ADDRESSBLOCK, 32, Field.HTMLCONTROL, Field.SECTIONPAGES, 86, Field.FORMCHECKBOX, 74, 76, 14, 80, Field.FORMTEXT, 80, 80, 74, 76, 77, 14, 74, Field.FORMCHECKBOX, 9, 29, Field.NUMCHARS, 7, Field.FILESIZE, 14, 26, 11, 29, 12, 17, 14, Field.FORMDROPDOWN, Field.NUMCHARS, 17, 10, 10, 17, 19, 11, 26, 7, 24, Field.FILESIZE, 4, 13, 14, Field.NUMCHARS, 32, Field.EQ, 44, Field.MACROBUTTON, 110, Field.EQ, 42, 36, 43, Field.IMPORT, Field.SHAPE, 78, Field.FORMDROPDOWN, 76, 17, Field.NOTEREF, Field.FORMDROPDOWN, 76, 103, 114, Field.AUTONUMLGL, 58, Field.GLOSSARY, 106, 30, 31, 24, 96, 118, 107, 116, 82, 109, 96, 97, 107, Field.FORMTEXT, 113, 98, 98, 97, 118, 107, 97, 98, 10, 3, 31, 24, 9, 30, Field.DDE, Field.SYMBOL, 42, Field.ASK, Field.DDEAUTO, 102, Field.SYMBOL, 42, Field.BARCODE, Field.DDEAUTO, 126, 107, 112, 127, 127, 112, 119, 43, Field.ASK, 42, 36, 43, Field.IMPORT, Field.AUTONUM, 42, 61, 1, 59, 107, 104, Field.MACROBUTTON, Field.GOTOBUTTON, 1, 58, 42, 43, Field.GOTOBUTTON, 59, 36, 18, 31, 22, 126, Field.NUMWORDS, 120, 115, 
        112, 125, 125, 41, Field.ASK, 34, 36, 78, Field.DATA, 41, 33, Field.FILLIN, Field.ADVANCE, Field.AUTOTEXT, Field.ADVANCE, 78, 11, 13, 13, 16, 1, 8, 59, Field.IMPORT, 80, Field.DOCPROPERTY, 64, 24, 82, Field.FORMTEXT, Field.GREETINGLINE, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.AUTOTEXTLIST, 111, 102, Field.BIDIOUTLINE, 123, Field.AUTONUMLGL, Field.IMPORT, 59, Field.AUTONUMOUT, Field.AUTONUMOUT, Field.MACROBUTTON, Field.AUTONUMOUT, 61, 123, 119, 100, 127, 120, 121, Field.TOA, 112, Field.SYMBOL, Field.AUTONUMLGL, 44, 121, 60, Field.EQ, 61, Field.MACROBUTTON, 60, 32, 19, 31, 6, Field.FORMDROPDOWN, 23, 16, 14, 11, 10, Field.FORMDROPDOWN, 13, 23, 4, Field.NUMWORDS, Field.DDE, 33, 56, 109, Field.IMPORT, 41, 36, Field.AUTONUMOUT, Field.DATA, Field.AUTONUM, Field.MACROBUTTON, 109, 105, 100, 111, 76, Field.NOTEREF, 76, Field.INCLUDETEXT, 96, 111, 99, 111, 122, 102, 18, 21, 31, 23, 16, 29, 9, 15, Field.QUOTE, 26, Field.AUTOTEXT, 13, 14, 13, 56, 41, Field.ASK, Field.DDE, 36, 36, 23, 44, Field.GOTOBUTTON, Field.QUOTE, 44, Field.FILLIN, Field.DDEAUTO, Field.DDEAUTO, 29, Field.ASK, Field.DDEAUTO, Field.LISTNUM, Field.MERGESEQ, Field.INCLUDETEXT, Field.AUTOTEXT, Field.FORMTEXT, Field.FORMTEXT, 117, 78, Field.AUTOTEXTLIST, 112, 97, 110, 101, 108, 108, Field.SHAPE, 100, 116, Field.FORMDROPDOWN, Field.ADDIN, 74, 76, Field.ADDIN, 74, Field.CONTROL, Field.LISTNUM, Field.FORMTEXT, Field.ADDIN, Field.HYPERLINK, Field.ADDIN, Field.DOCPROPERTY, Field.FORMCHECKBOX, Field.ADDIN, 123, Field.SECTION, 64, Field.INCLUDETEXT, Field.SECTION, 64, 118, Field.SECTION, 82, 82, Field.ADDIN, Field.FORMTEXT, Field.NUMWORDS, 6, 29, 8, 29, 0, 6, 7, Field.INCLUDETEXT, 13, 12, 14, Field.NUMWORDS, 12, 12, 26, 113, 59, Field.GOTOBUTTON, Field.IMPORT, 122, Field.GOTOBUTTON, Field.MACROBUTTON, 58, Field.SECTION, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.FORMTEXT, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, Field.HTMLCONTROL, 110, 118, 116, 109, Field.MERGESEQ, 116, 121, 120, 114, Field.SHAPE, 104, 123, 123, 120, 111, Field.FORMCHECKBOX, 82, Field.LISTNUM, Field.CONTROL, Field.BIDIOUTLINE, 108, Field.SECTION, Field.BIDIOUTLINE, Field.INCLUDETEXT, 74, Field.ADDRESSBLOCK, 82, 97, Field.HTMLCONTROL, Field.MERGESEQ, 12, 13, 22, 22, 29, 20, 29, Field.NUMCHARS, Field.DOCPROPERTY, 8, 20, 25, 1, 26, 25, Field.NUMWORDS, 19, 29, 14, 25, 5, 14, 14, Field.AUTONUMOUT, Field.ASK, Field.GREETINGLINE, Field.USERADDRESS, 33, 44, Field.DDE, Field.FILLIN, 103, 123, Field.GLOSSARY, 56, 56, Field.IMPORT, Field.DATA, Field.PAGEREF, 36, Field.DDEAUTO, 110, 32, Field.IMPORT, 34, 0, 31, 18, 19, 25, Field.AUTOTEXTLIST, 30, 19, 0, 21, Field.ASK, Field.SYMBOL, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.BARCODE, 127, 61, 32, 100, Field.ASK, 125, Field.AUTONUMLGL, Field.QUOTE, Field.INCLUDETEXT, Field.HTMLCONTROL, 86, Field.CONTROL, Field.ADDRESSBLOCK, 29, 74, 31, Field.INCLUDETEXT, Field.BIDIOUTLINE, 86, Field.NUMCHARS, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, 0, Field.NUMCHARS, Field.INCLUDETEXT, Field.SECTIONPAGES, 10, Field.GOTOBUTTON, Field.DDE, 32, 33, 43, 107, 60, 105, Field.GOTOBUTTON, 42, 32, 106, 43, 42, 118, 106, Field.GOTOBUTTON, Field.AUTONUMOUT, 125, 97, 119, 98, 101, 121, 120, 110, 113, 96, 107, 124, 125, 61, Field.QUOTE, Field.DDEAUTO, Field.USERADDRESS, 34, 15, 23, 23, Field.NUMCHARS, 11, Field.FILLIN, 30, 115, 107, 107, 96, 119, Field.HTMLCONTROL, 98, 106, Field.INCLUDEPICTURE};
    }

    static {
        A0D();
        A0f = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C1A(Context context, Cz cz, long j10, @Nullable BF<C1031Wa> bf2, boolean z10, @Nullable Handler handler, @Nullable IG ig2, int i10) {
        super(2, cz, bf2, z10);
        this.A0U = j10;
        this.A0T = i10;
        this.A0V = context.getApplicationContext();
        this.A0W = new I6(this.A0V);
        this.A0X = new IF(handler, ig2);
        this.A0Y = A0M();
        this.A0Z = new long[10];
        this.A0a = new long[10];
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0J = -9223372036854775807L;
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0F = 1;
        A07();
    }

    public static int A00(C0551Ct c0551Ct, Format format) {
        if (format.A09 != -1) {
            int i10 = 0;
            int i11 = format.A0P.size();
            for (int initializationDataCount = 0; initializationDataCount < i11; initializationDataCount++) {
                int totalInitializationDataSize = format.A0P.get(initializationDataCount).length;
                i10 += totalInitializationDataSize;
            }
            int i12 = format.A09;
            int initializationDataCount2 = A0e[4].charAt(25);
            if (initializationDataCount2 == 101) {
                throw new RuntimeException();
            }
            A0e[5] = "PFjSJxahL7zuosjl0ltO07DmFDIUFrxC";
            return i12 + i10;
        }
        return A01(c0551Ct, format.A0O, format.A0F, format.A08);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        if (r9.A05 != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A01(com.facebook.ads.redexgen.X.C0551Ct r9, java.lang.String r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A01(com.facebook.ads.redexgen.X.Ct, java.lang.String, int, int):int");
    }

    @SuppressLint({"InlinedApi"})
    private final MediaFormat A03(Format format, I2 i10, boolean z10, int i11) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A05(1094, 4, ShapeTypes.CLOUD_CALLOUT), format.A0O);
        mediaFormat.setInteger(A05(1359, 5, 19), format.A0F);
        mediaFormat.setInteger(A05(971, 6, 26), format.A08);
        D5.A06(mediaFormat, format.A0P);
        D5.A03(mediaFormat, A05(954, 10, 18), format.A01);
        D5.A04(mediaFormat, A05(1180, 16, 48), format.A0B);
        D5.A02(mediaFormat, format.A0J);
        mediaFormat.setInteger(A05(1079, 9, 25), i10.A02);
        mediaFormat.setInteger(A05(1055, 10, 13), i10.A00);
        D5.A04(mediaFormat, A05(1065, 14, 39), i10.A01);
        if (C0671Hs.A02 >= 23) {
            mediaFormat.setInteger(A05(1153, 8, ShapeTypes.RIBBON), 0);
        }
        if (z10) {
            String strA05 = A05(875, 8, 49);
            if (A0e[5].charAt(18) != 't') {
                throw new RuntimeException();
            }
            A0e[5] = "LIFMuRLmQz6XdmDBeptCblAg9hMw0FnF";
            mediaFormat.setInteger(strA05, 0);
        }
        if (i11 != 0) {
            A0K(mediaFormat, i11);
        }
        return mediaFormat;
    }

    private final I2 A04(C0551Ct c0551Ct, Format format, Format[] formatArr) throws D2 {
        int iMax = format.A0F;
        int iMax2 = format.A08;
        int iA00 = A00(c0551Ct, format);
        int maxHeight = formatArr.length;
        if (maxHeight == 1) {
            return new I2(iMax, iMax2, iA00);
        }
        boolean z10 = false;
        for (Format format2 : formatArr) {
            if (A0V(c0551Ct.A03, format, format2)) {
                z10 |= format2.A0F == -1 || format2.A08 == -1;
                iMax = Math.max(iMax, format2.A0F);
                iMax2 = Math.max(iMax2, format2.A08);
                iA00 = Math.max(iA00, A00(c0551Ct, format2));
            }
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(A05(683, 43, ShapeTypes.ELLIPSE_RIBBON_2));
            sb2.append(iMax);
            String strA05 = A05(1379, 1, 98);
            sb2.append(strA05);
            sb2.append(iMax2);
            String string = sb2.toString();
            String strA06 = A05(522, 23, 33);
            Log.w(strA06, string);
            Point pointA02 = A02(c0551Ct, format);
            if (pointA02 != null) {
                iMax = Math.max(iMax, pointA02.x);
                iMax2 = Math.max(iMax2, pointA02.y);
                iA00 = Math.max(iA00, A01(c0551Ct, format.A0O, iMax, iMax2));
                Log.w(strA06, A05(164, 34, 75) + iMax + strA05 + iMax2);
            }
        }
        return new I2(iMax, iMax2, iA00);
    }

    private void A06() {
        MediaCodec mediaCodecA1C;
        this.A0R = false;
        if (C0671Hs.A02 >= 23 && this.A0S && (mediaCodecA1C = A1C()) != null) {
            this.A00 = new I3(this, mediaCodecA1C);
        }
    }

    private void A07() {
        this.A0E = -1;
        this.A0C = -1;
        this.A03 = -1.0f;
        this.A0D = -1;
    }

    private void A08() {
        if (this.A09 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long now = this.A0H;
            long elapsedMs = jElapsedRealtime - now;
            this.A0X.A02(this.A09, elapsedMs);
            this.A09 = 0;
            this.A0H = jElapsedRealtime;
        }
    }

    private void A09() {
        if (this.A08 == -1 && this.A06 == -1) {
            return;
        }
        if (this.A0E != this.A08 || this.A0C != this.A06 || this.A0D != this.A07 || this.A03 != this.A01) {
            this.A0X.A01(this.A08, this.A06, this.A07, this.A01);
            this.A0E = this.A08;
            this.A0C = this.A06;
            this.A0D = this.A07;
            this.A03 = this.A01;
        }
    }

    private void A0A() {
        if (this.A0R) {
            this.A0X.A03(this.A0O);
        }
    }

    private void A0B() {
        if (this.A0E == -1) {
            int i10 = this.A0C;
            String[] strArr = A0e;
            if (strArr[0].charAt(20) != strArr[2].charAt(20)) {
                throw new RuntimeException();
            }
            A0e[6] = "GSr0Qxmd2Qhu1M0N5tyB3p9H4Vler7W";
            if (i10 == -1) {
                return;
            }
        }
        this.A0X.A01(this.A0E, this.A0C, this.A0D, this.A03);
    }

    private void A0C() {
        long jElapsedRealtime;
        if (this.A0U > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() + this.A0U;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.A0J = jElapsedRealtime;
    }

    private final void A0E(int i10) {
        super.A0U.A02 += i10;
        this.A09 += i10;
        this.A05 += i10;
        super.A0U.A05 = Math.max(this.A05, super.A0U.A05);
        if (this.A09 >= this.A0T) {
            A08();
        }
    }

    private final void A0F(MediaCodec mediaCodec, int i10, long j10) {
        C0668Hp.A02(A05(930, 15, 93));
        mediaCodec.releaseOutputBuffer(i10, false);
        C0668Hp.A00();
        A0E(1);
    }

    private final void A0G(MediaCodec mediaCodec, int i10, long j10) {
        A09();
        C0668Hp.A02(A05(1161, 19, 109));
        mediaCodec.releaseOutputBuffer(i10, true);
        C0668Hp.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        super.A0U.A06++;
        this.A05 = 0;
        A1R();
    }

    private final void A0H(MediaCodec mediaCodec, int i10, long j10) {
        C0668Hp.A02(A05(1211, 15, 68));
        mediaCodec.releaseOutputBuffer(i10, false);
        C0668Hp.A00();
        super.A0U.A08++;
    }

    @TargetApi(21)
    private final void A0I(MediaCodec mediaCodec, int i10, long j10, long j11) {
        A09();
        C0668Hp.A02(A05(1161, 19, 109));
        mediaCodec.releaseOutputBuffer(i10, j11);
        C0668Hp.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        super.A0U.A06++;
        this.A05 = 0;
        A1R();
    }

    @TargetApi(23)
    public static void A0J(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    public static void A0K(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled(A05(1241, 17, 33), true);
        mediaFormat.setInteger(A05(859, 16, ShapeTypes.RIBBON), i10);
    }

    private void A0L(Surface surface) throws C9F {
        if (surface == null) {
            if (this.A0N != null) {
                surface = this.A0N;
            } else {
                C0551Ct c0551CtA1D = A1D();
                if (c0551CtA1D != null && A0T(c0551CtA1D)) {
                    this.A0N = DummySurface.A01(this.A0V, c0551CtA1D.A05);
                    surface = this.A0N;
                }
            }
        }
        if (this.A0O != surface) {
            this.A0O = surface;
            if (A0e[3].charAt(22) != 'Z') {
                throw new RuntimeException();
            }
            A0e[5] = "451d0u4cD9rJ2w2guGtx9AsvugCig8Nc";
            int iA7i = A7i();
            if (iA7i == 1 || iA7i == 2) {
                MediaCodec mediaCodecA1C = A1C();
                if (C0671Hs.A02 >= 23 && mediaCodecA1C != null && surface != null && !this.A0Q) {
                    A0J(mediaCodecA1C, surface);
                } else {
                    A1G();
                    A1I();
                }
            }
            if (surface != null && surface != this.A0N) {
                A0B();
                A06();
                if (iA7i == 2) {
                    A0C();
                    return;
                }
                return;
            }
            A07();
            if (A0e[5].charAt(18) != 't') {
                A06();
                return;
            } else {
                A0e[3] = "pSIGciD2qJewSpKsBqH446Zc9mkVUpAR";
                A06();
                return;
            }
        }
        if (surface != null) {
            Surface surface2 = this.A0N;
            String[] strArr = A0e;
            if (strArr[1].length() == strArr[7].length()) {
                String[] strArr2 = A0e;
                strArr2[1] = "4gXhdQ7K18codO";
                strArr2[7] = "dCZzuzcRJjaMd3";
                if (surface == surface2) {
                    return;
                }
            } else if (surface == surface2) {
                return;
            }
            A0B();
            A0A();
        }
    }

    public static boolean A0M() {
        if (C0671Hs.A02 <= 22) {
            if (A05(948, 6, 53).equals(C0671Hs.A03)) {
                if (A05(545, 6, 101).equals(C0671Hs.A05)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean A0N(long j10) {
        return j10 < -30000;
    }

    public static boolean A0O(long j10) {
        return j10 < -500000;
    }

    private final boolean A0P(long j10, long j11) {
        return A0O(j10);
    }

    private final boolean A0Q(long j10, long j11) {
        return A0N(j10);
    }

    private final boolean A0R(long j10, long j11) {
        return A0N(j10) && j11 > 100000;
    }

    private final boolean A0S(MediaCodec mediaCodec, int i10, long j10, long j11) throws C9F {
        int iA0z = A0z(j11);
        if (iA0z == 0) {
            return false;
        }
        C0507Ap c0507Ap = super.A0U;
        int droppedSourceBufferCount = c0507Ap.A03;
        c0507Ap.A03 = droppedSourceBufferCount + 1;
        int droppedSourceBufferCount2 = this.A04;
        A0E(droppedSourceBufferCount2 + iA0z);
        A1F();
        return true;
    }

    private boolean A0T(C0551Ct c0551Ct) {
        return C0671Hs.A02 >= 23 && !this.A0S && !A0U(c0551Ct.A02) && (!c0551Ct.A05 || DummySurface.A05(this.A0V));
    }

    /* JADX WARN: Code duplicated, block: B:368:0x0905  */
    /* JADX WARN: Code duplicated, block: B:381:0x0930  */
    private final boolean A0U(String str) {
        int i10 = C0671Hs.A02;
        byte b10 = Field.NUMWORDS;
        byte b11 = 0;
        if (i10 >= 27 || str.startsWith(A05(563, 10, 62))) {
            return false;
        }
        synchronized (C1A.class) {
            if (!A0c) {
                String str2 = C0671Hs.A03;
                switch (str2.hashCode()) {
                    case -2144781245:
                        if (!str2.equals(A05(341, 14, 52))) {
                            b10 = -1;
                        } else {
                            b10 = Field.FILLIN;
                        }
                        break;
                    case -2144781185:
                        if (!str2.equals(A05(355, 14, 63))) {
                            b10 = -1;
                        } else {
                            b10 = Field.DATA;
                        }
                        break;
                    case -2144781160:
                        if (!str2.equals(A05(369, 14, 8))) {
                            b10 = -1;
                        } else {
                            b10 = 41;
                        }
                        break;
                    case -2097309513:
                        if (!str2.equals(A05(489, 6, 90))) {
                            b10 = -1;
                        } else {
                            b10 = Field.SYMBOL;
                        }
                        break;
                    case -2022874474:
                        if (!str2.equals(A05(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 10, 45))) {
                            b10 = -1;
                        } else {
                            b10 = 16;
                        }
                        break;
                    case -1978993182:
                        if (!str2.equals(A05(551, 6, 9))) {
                            b10 = -1;
                        } else {
                            b10 = Field.FILESIZE;
                        }
                        break;
                    case -1978990237:
                        if (!str2.equals(A05(557, 6, 100))) {
                            b10 = -1;
                        } else {
                            b10 = Field.FORMTEXT;
                        }
                        break;
                    case -1936688988:
                        if (!str2.equals(A05(597, 6, 42))) {
                            b10 = -1;
                        } else {
                            b10 = 80;
                        }
                        break;
                    case -1936688066:
                        if (!str2.equals(A05(603, 6, 35))) {
                            b10 = -1;
                        } else {
                            b10 = Field.ADDIN;
                        }
                        break;
                    case -1936688065:
                        if (!str2.equals(A05(609, 6, 62))) {
                            b10 = -1;
                        } else {
                            b10 = 82;
                        }
                        break;
                    case -1931988508:
                        if (!str2.equals(A05(82, 10, 0))) {
                            b10 = -1;
                        } else {
                            b10 = 10;
                        }
                        break;
                    case -1696512866:
                        if (!str2.equals(A05(839, 6, 26))) {
                            b10 = -1;
                        } else {
                            b10 = 115;
                        }
                        break;
                    case -1680025915:
                        if (!str2.equals(A05(198, 7, ShapeTypes.ACCENT_BORDER_CALLOUT_1))) {
                            b10 = -1;
                        } else {
                            b10 = 15;
                        }
                        break;
                    case -1615810839:
                        if (!str2.equals(A05(623, 8, 25))) {
                            b10 = -1;
                        } else {
                            b10 = Field.FORMDROPDOWN;
                        }
                        break;
                    case -1554255044:
                        if (!str2.equals(A05(Constants.CP_WINDOWS_1258, 9, 50))) {
                            b10 = -1;
                        } else {
                            b10 = 108;
                        }
                        break;
                    case -1481772737:
                        if (!str2.equals(A05(1126, 9, 27))) {
                            b10 = -1;
                        } else {
                            b10 = 76;
                        }
                        break;
                    case -1481772730:
                        if (!str2.equals(A05(1135, 9, ShapeTypes.ACCENT_BORDER_CALLOUT_2))) {
                            b10 = -1;
                        } else {
                            b10 = 77;
                        }
                        break;
                    case -1481772729:
                        if (!str2.equals(A05(1144, 9, 89))) {
                            b10 = -1;
                        } else {
                            b10 = 78;
                        }
                        break;
                    case -1320080169:
                        if (!str2.equals(A05(439, 14, 85))) {
                            b10 = -1;
                        } else {
                            b10 = Field.PAGEREF;
                        }
                        break;
                    case -1217592143:
                        if (!str2.equals(A05(ShapeTypes.ELLIPSE_RIBBON_2, 11, 38))) {
                            b10 = -1;
                        } else {
                            b10 = 13;
                        }
                        break;
                    case -1180384755:
                        if (!str2.equals(A05(1012, 6, 100))) {
                            b10 = -1;
                        } else {
                            b10 = Field.AUTONUMLGL;
                        }
                        break;
                    case -1139198265:
                        if (!str2.equals(A05(735, 9, 78))) {
                            b10 = -1;
                        } else {
                            b10 = 96;
                        }
                        break;
                    case -1052835013:
                        if (!str2.equals(A05(1098, 6, 87))) {
                            b10 = -1;
                        } else {
                            b10 = Field.INCLUDEPICTURE;
                        }
                        break;
                    case -993250464:
                        if (!str2.equals(A05(12, 7, 30))) {
                            b10 = -1;
                        } else {
                            b10 = 3;
                        }
                        break;
                    case -965403638:
                        if (!str2.equals(A05(1196, 8, 91))) {
                            b10 = -1;
                        } else {
                            b10 = 98;
                        }
                        break;
                    case -958336948:
                        if (!str2.equals(A05(242, 11, 48))) {
                            b10 = -1;
                        } else {
                            b10 = 26;
                        }
                        break;
                    case -879245230:
                        if (!str2.equals(A05(1235, 6, 103))) {
                            b10 = -1;
                        } else {
                            b10 = 104;
                        }
                        break;
                    case -842500323:
                        if (!str2.equals(A05(1104, 10, 37))) {
                            b10 = -1;
                        } else {
                            b10 = Field.INCLUDETEXT;
                        }
                        break;
                    case -821392978:
                        if (!str2.equals(A05(32, 7, 84))) {
                            b10 = -1;
                        } else {
                            b10 = 6;
                        }
                        break;
                    case -797483286:
                        if (!str2.equals(A05(726, 9, 17))) {
                            b10 = -1;
                        } else {
                            b10 = 97;
                        }
                        break;
                    case -794946968:
                        if (!str2.equals(A05(1347, 6, 79))) {
                            b10 = -1;
                        } else {
                            b10 = 109;
                        }
                        break;
                    case -788334647:
                        if (!str2.equals(A05(1353, 6, 64))) {
                            b10 = -1;
                        } else {
                            b10 = 110;
                        }
                        break;
                    case -782144577:
                        if (!str2.equals(A05(573, 9, 58))) {
                            b10 = -1;
                        } else {
                            b10 = Field.FORMCHECKBOX;
                        }
                        break;
                    case -575125681:
                        if (!str2.equals(A05(425, 14, 18))) {
                            b10 = -1;
                        } else {
                            b10 = 36;
                        }
                        break;
                    case -521118391:
                        if (!str2.equals(A05(327, 14, 54))) {
                            b10 = -1;
                        } else {
                            b10 = Field.ASK;
                        }
                        break;
                    case -430914369:
                        if (!str2.equals(A05(631, 10, 81))) {
                            b10 = -1;
                        } else {
                            b10 = Field.ADVANCE;
                        }
                        break;
                    case -290434366:
                        if (!str2.equals(A05(1226, 9, 106))) {
                            b10 = -1;
                        } else {
                            b10 = 99;
                        }
                        break;
                    case -282781963:
                        if (!str2.equals(A05(103, 8, 18))) {
                            b10 = -1;
                        } else {
                            b10 = 12;
                        }
                        break;
                    case -277133239:
                        if (!str2.equals(A05(845, 7, 85))) {
                            b10 = -1;
                        } else {
                            b10 = 116;
                        }
                        break;
                    case -173639913:
                        if (!str2.equals(A05(210, 12, 102))) {
                            b10 = -1;
                        } else {
                            b10 = 23;
                        }
                        break;
                    case -56598463:
                        if (!str2.equals(A05(1371, 8, 93))) {
                            b10 = -1;
                        } else {
                            b10 = 112;
                        }
                        break;
                    case 2126:
                        if (!str2.equals(A05(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 2, 41))) {
                            b10 = -1;
                        } else {
                            b10 = 14;
                        }
                        break;
                    case 2564:
                        if (!str2.equals(A05(670, 2, ShapeTypes.VERTICAL_SCROLL))) {
                            b10 = -1;
                        } else {
                            b10 = Field.BIDIOUTLINE;
                        }
                        break;
                    case 2715:
                        if (!str2.equals(A05(821, 2, 76))) {
                            b10 = -1;
                        } else {
                            b10 = 105;
                        }
                        break;
                    case 2719:
                        if (!str2.equals(A05(828, 2, 56))) {
                            b10 = -1;
                        } else {
                            b10 = 107;
                        }
                        break;
                    case 3483:
                        if (!str2.equals(A05(1088, 2, 2))) {
                            b10 = -1;
                        } else {
                            b10 = 64;
                        }
                        break;
                    case 73405:
                        if (!str2.equals(A05(486, 3, 19))) {
                            b10 = -1;
                        } else {
                            b10 = 56;
                        }
                        break;
                    case 75739:
                        if (!str2.equals(A05(508, 3, 28))) {
                            b10 = -1;
                        } else {
                            b10 = 60;
                        }
                        break;
                    case 76779:
                        if (!str2.equals(A05(519, 3, 88))) {
                            b10 = -1;
                        } else {
                            b10 = Field.SECTIONPAGES;
                        }
                        break;
                    case 78669:
                        if (!str2.equals(A05(586, 3, 105))) {
                            b10 = -1;
                        } else {
                            b10 = 74;
                        }
                        break;
                    case 79305:
                        if (!str2.equals(A05(615, 3, 76))) {
                            b10 = -1;
                        } else {
                            b10 = 86;
                        }
                        break;
                    case 80618:
                        if (!str2.equals(A05(680, 3, 17))) {
                            b10 = -1;
                        } else {
                            b10 = Field.GREETINGLINE;
                        }
                        break;
                    case 88274:
                        if (!str2.equals(A05(852, 3, 13))) {
                            b10 = -1;
                        } else {
                            b10 = 117;
                        }
                        break;
                    case 98846:
                        if (!str2.equals(A05(921, 3, 93))) {
                            b10 = -1;
                        } else {
                            b10 = 19;
                        }
                        break;
                    case 98848:
                        if (!str2.equals(A05(924, 3, 0))) {
                            b10 = -1;
                        } else {
                            b10 = 20;
                        }
                        break;
                    case 99329:
                        if (!str2.equals(A05(927, 3, 35))) {
                            b10 = -1;
                        } else {
                            b10 = 21;
                        }
                        break;
                    case 101481:
                        if (!str2.equals(A05(945, 3, 84))) {
                            b10 = -1;
                        } else {
                            b10 = Field.QUOTE;
                        }
                        break;
                    case 1513190:
                        if (!str2.equals(A05(0, 4, 98))) {
                            b10 = -1;
                        } else {
                            b10 = 0;
                        }
                        break;
                    case 1514184:
                        if (!str2.equals(A05(4, 4, 53))) {
                            b10 = -1;
                        } else {
                            b10 = 1;
                        }
                        break;
                    case 1514185:
                        if (!str2.equals(A05(8, 4, 24))) {
                            b10 = -1;
                        } else {
                            b10 = 2;
                        }
                        break;
                    case 2436959:
                        if (!str2.equals(A05(582, 4, 32))) {
                            b10 = -1;
                        } else {
                            b10 = Field.TOA;
                        }
                        break;
                    case 2463773:
                        if (!str2.equals(A05(652, 4, 11))) {
                            b10 = -1;
                        } else {
                            b10 = Field.HYPERLINK;
                        }
                        break;
                    case 2464648:
                        if (!str2.equals(A05(661, 4, 60))) {
                            b10 = -1;
                        } else {
                            b10 = Field.LISTNUM;
                        }
                        break;
                    case 2689555:
                        if (!str2.equals(A05(835, 4, 13))) {
                            b10 = -1;
                        } else {
                            b10 = 114;
                        }
                        break;
                    case 3351335:
                        if (!str2.equals(A05(1090, 4, 89))) {
                            b10 = -1;
                        } else {
                            b10 = Field.SECTION;
                        }
                        break;
                    case 3386211:
                        if (!str2.equals(A05(1114, 4, 102))) {
                            b10 = -1;
                        } else {
                            b10 = Field.NOTEREF;
                        }
                        break;
                    case 41325051:
                        if (!str2.equals(A05(511, 8, 42))) {
                            b10 = -1;
                        } else {
                            b10 = Field.BARCODE;
                        }
                        break;
                    case 55178625:
                        if (!str2.equals(A05(92, 11, 72))) {
                            b10 = -1;
                        } else {
                            b10 = 11;
                        }
                        break;
                    case 61542055:
                        if (!str2.equals(A05(19, 5, ShapeTypes.ACCENT_BORDER_CALLOUT_3))) {
                            b10 = -1;
                        } else {
                            b10 = 4;
                        }
                        break;
                    case 65355429:
                        if (!str2.equals(A05(205, 5, 19))) {
                            b10 = -1;
                        } else {
                            b10 = 22;
                        }
                        break;
                    case 66214468:
                        if (!str2.equals(A05(263, 5, 1))) {
                            b10 = -1;
                        } else {
                            b10 = Field.NUMCHARS;
                        }
                        break;
                    case 66214470:
                        if (!str2.equals(A05(268, 5, 52))) {
                            b10 = -1;
                        } else {
                            b10 = 29;
                        }
                        break;
                    case 66214473:
                        if (!str2.equals(A05(273, 5, 20))) {
                            b10 = -1;
                        } else {
                            b10 = 30;
                        }
                        break;
                    case 66215429:
                        if (!str2.equals(A05(278, 5, 96))) {
                            b10 = -1;
                        } else {
                            b10 = 31;
                        }
                        break;
                    case 66215431:
                        if (!str2.equals(A05(283, 5, 95))) {
                            b10 = -1;
                        } else {
                            b10 = 32;
                        }
                        break;
                    case 66215433:
                        if (!str2.equals(A05(288, 5, 69))) {
                            b10 = -1;
                        } else {
                            b10 = 33;
                        }
                        break;
                    case 66216390:
                        if (!str2.equals(A05(293, 5, 1))) {
                            b10 = -1;
                        } else {
                            b10 = 34;
                        }
                        break;
                    case 76402249:
                        if (!str2.equals(A05(618, 5, ShapeTypes.WEDGE_RECT_CALLOUT))) {
                            b10 = -1;
                        } else {
                            b10 = Field.CONTROL;
                        }
                        break;
                    case 76404105:
                        if (!str2.equals(A05(656, 5, 101))) {
                            b10 = -1;
                        } else {
                            b10 = Field.AUTOTEXTLIST;
                        }
                        break;
                    case 76404911:
                        if (!str2.equals(A05(665, 5, ShapeTypes.BORDER_CALLOUT_2))) {
                            b10 = -1;
                        } else {
                            b10 = Field.HTMLCONTROL;
                        }
                        break;
                    case 80963634:
                        if (!str2.equals(A05(823, 5, 79))) {
                            b10 = -1;
                        } else {
                            b10 = 106;
                        }
                        break;
                    case 82882791:
                        if (!str2.equals(A05(830, 5, 45))) {
                            b10 = -1;
                        } else {
                            b10 = 113;
                        }
                        break;
                    case 102844228:
                        if (!str2.equals(A05(1035, 5, 90))) {
                            b10 = -1;
                        } else {
                            b10 = 58;
                        }
                        break;
                    case 165221241:
                        if (!str2.equals(A05(24, 8, 102))) {
                            b10 = -1;
                        } else {
                            b10 = 5;
                        }
                        break;
                    case 182191441:
                        if (!str2.equals(A05(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 9, 79))) {
                            b10 = -1;
                        } else {
                            b10 = 18;
                        }
                        break;
                    case 245388979:
                        if (!str2.equals(A05(1047, 8, 79))) {
                            b10 = -1;
                        } else {
                            b10 = Field.USERADDRESS;
                        }
                        break;
                    case 287431619:
                        if (!str2.equals(A05(964, 7, 64))) {
                            b10 = -1;
                        } else {
                            b10 = Field.DDE;
                        }
                        break;
                    case 307593612:
                        if (!str2.equals(A05(48, 8, 88))) {
                            b10 = -1;
                        } else {
                            b10 = 8;
                        }
                        break;
                    case 308517133:
                        if (!str2.equals(A05(56, 8, 88))) {
                            b10 = -1;
                        } else {
                            b10 = 9;
                        }
                        break;
                    case 316215098:
                        if (!str2.equals(A05(744, 8, 102))) {
                            b10 = -1;
                        } else {
                            b10 = 100;
                        }
                        break;
                    case 316215116:
                        if (!str2.equals(A05(752, 8, 12))) {
                            b10 = -1;
                        } else {
                            b10 = 101;
                        }
                        break;
                    case 316246811:
                        if (!str2.equals(A05(760, 8, 62))) {
                            b10 = -1;
                        } else {
                            b10 = 102;
                        }
                        break;
                    case 316246818:
                        if (!str2.equals(A05(768, 8, 73))) {
                            b10 = -1;
                        } else {
                            b10 = 103;
                        }
                        break;
                    case 407160593:
                        if (!str2.equals(A05(641, 11, 36))) {
                            b10 = -1;
                        } else {
                            b10 = Field.DOCPROPERTY;
                        }
                        break;
                    case 507412548:
                        if (!str2.equals(A05(672, 8, 89))) {
                            b10 = -1;
                        } else {
                            b10 = Field.ADDRESSBLOCK;
                        }
                        break;
                    case 793982701:
                        if (!str2.equals(A05(383, 14, 74))) {
                            b10 = -1;
                        } else {
                            b10 = 42;
                        }
                        break;
                    case 794038622:
                        if (!str2.equals(A05(397, 14, 97))) {
                            b10 = -1;
                        } else {
                            b10 = 43;
                        }
                        break;
                    case 794040393:
                        if (!str2.equals(A05(411, 14, 36))) {
                            b10 = -1;
                        } else {
                            b10 = 44;
                        }
                        break;
                    case 835649806:
                        if (!str2.equals(A05(1040, 7, 3))) {
                            b10 = -1;
                        } else {
                            b10 = 61;
                        }
                        break;
                    case 917340916:
                        if (!str2.equals(A05(39, 9, 41))) {
                            b10 = -1;
                        } else {
                            b10 = 7;
                        }
                        break;
                    case 958008161:
                        if (!str2.equals(A05(1026, 9, ShapeTypes.ACCENT_BORDER_CALLOUT_2))) {
                            b10 = -1;
                        } else {
                            b10 = Field.IMPORT;
                        }
                        break;
                    case 1060579533:
                        if (!str2.equals(A05(1118, 8, 17))) {
                            b10 = -1;
                        } else {
                            b10 = Field.MERGESEQ;
                        }
                        break;
                    case 1150207623:
                        if (!str2.equals(A05(501, 7, 17))) {
                            b10 = -1;
                        } else {
                            b10 = 59;
                        }
                        break;
                    case 1176899427:
                        if (!str2.equals(A05(1018, 8, 61))) {
                            b10 = -1;
                        } else {
                            b10 = Field.AUTONUM;
                        }
                        break;
                    case 1280332038:
                        if (!str2.equals(A05(991, 7, 10))) {
                            b10 = -1;
                        } else {
                            b10 = Field.GLOSSARY;
                        }
                        break;
                    case 1306947716:
                        if (!str2.equals(A05(253, 10, 95))) {
                            b10 = -1;
                        }
                        break;
                    case 1349174697:
                        if (!str2.equals(A05(977, 14, 7))) {
                            b10 = -1;
                        } else {
                            b10 = Field.DDEAUTO;
                        }
                        break;
                    case 1522194893:
                        if (!str2.equals(A05(1364, 7, 33))) {
                            b10 = -1;
                        } else {
                            b10 = 111;
                        }
                        break;
                    case 1691543273:
                        if (!str2.equals(A05(148, 7, ShapeTypes.ELLIPSE_RIBBON_2))) {
                            b10 = -1;
                        } else {
                            b10 = 17;
                        }
                        break;
                    case 1709443163:
                        if (!str2.equals(A05(998, 14, 72))) {
                            b10 = -1;
                        } else {
                            b10 = Field.MACROBUTTON;
                        }
                        break;
                    case 1865889110:
                        if (!str2.equals(A05(1204, 7, 107))) {
                            b10 = -1;
                        } else {
                            b10 = Field.SHAPE;
                        }
                        break;
                    case 1906253259:
                        if (!str2.equals(A05(589, 8, 59))) {
                            b10 = -1;
                        } else {
                            b10 = Field.AUTOTEXT;
                        }
                        break;
                    case 1977196784:
                        if (!str2.equals(A05(474, 12, 103))) {
                            b10 = -1;
                        } else {
                            b10 = Field.AUTONUMOUT;
                        }
                        break;
                    case 2029784656:
                        if (!str2.equals(A05(453, 7, 61))) {
                            b10 = -1;
                        } else {
                            b10 = 48;
                        }
                        break;
                    case 2030379515:
                        if (!str2.equals(A05(460, 7, ShapeTypes.BORDER_CALLOUT_2))) {
                            b10 = -1;
                        } else {
                            b10 = Field.EQ;
                        }
                        break;
                    case 2047190025:
                        if (!str2.equals(A05(222, 10, 96))) {
                            b10 = -1;
                        } else {
                            b10 = 24;
                        }
                        break;
                    case 2047252157:
                        if (!str2.equals(A05(232, 10, 55))) {
                            b10 = -1;
                        } else {
                            b10 = 25;
                        }
                        break;
                    case 2048319463:
                        if (!str2.equals(A05(467, 7, 24))) {
                            b10 = -1;
                        } else {
                            b10 = Field.GOTOBUTTON;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case 73:
                    case 74:
                    case 75:
                    case 76:
                    case 77:
                    case 78:
                    case 79:
                    case 80:
                    case 81:
                    case 82:
                    case 83:
                    case 84:
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    case ShapeTypes.RIGHT_BRACE /* 93 */:
                    case ShapeTypes.BRACKET_PAIR /* 94 */:
                    case ShapeTypes.BRACE_PAIR /* 95 */:
                    case 96:
                    case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                    case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                    case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                    case 100:
                    case 101:
                    case 102:
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                    case 110:
                    case 111:
                    case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                    case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                    case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                    case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                    case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                    case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                        A0b = true;
                        break;
                }
                String str3 = C0671Hs.A06;
                int iHashCode = str3.hashCode();
                if (iHashCode != 2006354) {
                    if (iHashCode == 2006367 && str3.equals(A05(68, 4, 74))) {
                        b11 = 1;
                    } else {
                        b11 = -1;
                    }
                } else if (!str3.equals(A05(64, 4, 73))) {
                    b11 = -1;
                }
                if (b11 == 0 || b11 == 1) {
                    A0b = true;
                }
                A0c = true;
            }
        }
        return A0b;
    }

    public static boolean A0V(boolean z10, Format format, Format format2) {
        return format.A0O.equals(format2.A0O) && format.A0B == format2.A0B && (z10 || (format.A0F == format2.A0F && format.A08 == format2.A08)) && C0671Hs.A0g(format.A0J, format2.A0J);
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A12() {
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0A = 0;
        A07();
        A06();
        this.A0W.A08();
        this.A00 = null;
        this.A0S = false;
        try {
            super.A12();
        } finally {
            super.A0U.A00();
            this.A0X.A05(super.A0U);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A13() {
        super.A13();
        this.A09 = 0;
        this.A0H = SystemClock.elapsedRealtime();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A14() {
        this.A0J = -9223372036854775807L;
        A08();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A15(long j10, boolean z10) throws C9F {
        super.A15(j10, z10);
        A06();
        this.A0I = -9223372036854775807L;
        this.A05 = 0;
        this.A0K = -9223372036854775807L;
        int i10 = this.A0A;
        if (i10 != 0) {
            this.A0M = this.A0Z[i10 - 1];
            this.A0A = 0;
        }
        if (z10) {
            A0C();
        } else {
            this.A0J = -9223372036854775807L;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A16(boolean z10) throws C9F {
        super.A16(z10);
        this.A0G = A11().A00;
        this.A0S = this.A0G != 0;
        this.A0X.A06(super.A0U);
        this.A0W.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A17(Format[] formatArr, long j10) throws C9F {
        if (this.A0M == -9223372036854775807L) {
            this.A0M = j10;
        } else {
            int i10 = this.A0A;
            if (i10 == this.A0Z.length) {
                Log.w(A05(522, 23, 33), A05(776, 45, 2) + this.A0Z[this.A0A - 1]);
            } else {
                int i11 = i10 + 1;
                String[] strArr = A0e;
                if (strArr[1].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0e[4] = "ShVF99lXvOUYr05H2Tvsc9mrs3vvqIZt";
                this.A0A = i11;
            }
            long[] jArr = this.A0Z;
            int i12 = this.A0A;
            jArr[i12 - 1] = j10;
            this.A0a[i12 - 1] = this.A0K;
        }
        super.A17(formatArr, j10);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1A(MediaCodec mediaCodec, C0551Ct c0551Ct, Format format, Format format2) {
        if (A0V(c0551Ct.A03, format, format2) && format2.A0F <= this.A0P.A02 && format2.A08 <= this.A0P.A00 && A00(c0551Ct, format2) <= this.A0P.A01) {
            if (format.A0K(format2)) {
                return 1;
            }
            return 3;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1B(Cz cz, BF<C1031Wa> bf2, Format format) throws D2 {
        String str = format.A0O;
        if (!HV.A0B(str)) {
            return 0;
        }
        boolean z10 = false;
        DrmInitData drmInitData = format.A0H;
        if (drmInitData != null) {
            for (int i10 = 0; i10 < drmInitData.A01; i10++) {
                z10 |= drmInitData.A01(i10).A03;
            }
        }
        C0551Ct c0551CtA6T = cz.A6T(str, z10);
        boolean z11 = true;
        if (c0551CtA6T == null) {
            if (z10) {
                C0551Ct c0551CtA6T2 = cz.A6T(str, false);
                if (A0e[4].charAt(25) == 'e') {
                    throw new RuntimeException();
                }
                A0e[4] = "FpKuVec84vIeJrb9OhgIMf2bfNz9gMiE";
                if (c0551CtA6T2 != null) {
                    return 2;
                }
            }
            return 1;
        }
        if (!AbstractC0560Dh.A0x(bf2, drmInitData)) {
            return 2;
        }
        String mimeType = format.A0K;
        boolean zA0I = c0551CtA6T.A0I(mimeType);
        if (zA0I && format.A0F > 0 && format.A08 > 0) {
            if (C0671Hs.A02 >= 21) {
                zA0I = c0551CtA6T.A0H(format.A0F, format.A08, format.A01);
            } else {
                int i11 = format.A0F * format.A08;
                if (A0e[3].charAt(22) != 'Z') {
                    A0e[5] = "UMjIK9RMnUz7WxxIT7tVkIDt0MZGN20Y";
                    if (i11 > D4.A00()) {
                        z11 = false;
                    }
                } else {
                    A0e[6] = "1pvxbUpXZPSG1GOfk2zj";
                    if (i11 > D4.A00()) {
                        z11 = false;
                    }
                }
                zA0I = z11;
                if (!zA0I) {
                    StringBuilder sb2 = new StringBuilder();
                    String mimeType2 = A05(298, 29, 6);
                    sb2.append(mimeType2);
                    sb2.append(format.A0F);
                    String mimeType3 = A05(1379, 1, 98);
                    sb2.append(mimeType3);
                    sb2.append(format.A08);
                    String mimeType4 = A05(856, 3, 89);
                    sb2.append(mimeType4);
                    String mimeType5 = C0671Hs.A04;
                    sb2.append(mimeType5);
                    String mimeType6 = A05(855, 1, 29);
                    sb2.append(mimeType6);
                    sb2.toString();
                }
            }
        }
        return (c0551CtA6T.A03 ? 16 : 8) | (c0551CtA6T.A06 ? 32 : 0) | (zA0I ? 4 : 3);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1F() throws C9F {
        super.A1F();
        this.A04 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1G() {
        try {
            super.A1G();
            this.A04 = 0;
            Surface surface = this.A0N;
            if (surface != null) {
                Surface surface2 = this.A0O;
                String[] strArr = A0e;
                if (strArr[1].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0e[5] = "XHzJ2HWKwUKgXdkRP5t1s0JJnuLP0pfM";
                if (surface2 == surface) {
                    this.A0O = null;
                }
                this.A0N.release();
                this.A0N = null;
            }
        } catch (Throwable th2) {
            this.A04 = 0;
            Surface surface3 = this.A0N;
            if (surface3 != null) {
                if (this.A0O == surface3) {
                    this.A0O = null;
                }
                this.A0N.release();
                this.A0N = null;
            }
            throw th2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1J(long j10) {
        this.A04--;
        while (true) {
            int i10 = this.A0A;
            if (i10 == 0) {
                return;
            }
            long j11 = this.A0a[0];
            if (A0e[4].charAt(25) == 'e') {
                throw new RuntimeException();
            }
            A0e[6] = "welnO5ckQSDvaPJP3GxM6gJ3";
            if (j10 >= j11) {
                long[] jArr = this.A0Z;
                this.A0M = jArr[0];
                this.A0A = i10 - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.A0A);
                long[] jArr2 = this.A0a;
                System.arraycopy(jArr2, 1, jArr2, 0, this.A0A);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        String strA05 = A05(903, 10, 26);
        boolean zContainsKey = mediaFormat.containsKey(strA05);
        String strA06 = A05(913, 8, 101);
        String strA07 = A05(883, 11, 39);
        String strA08 = A05(894, 9, 49);
        boolean z10 = zContainsKey && mediaFormat.containsKey(strA08) && mediaFormat.containsKey(strA07) && mediaFormat.containsKey(strA06);
        if (z10) {
            integer = (mediaFormat.getInteger(strA05) - mediaFormat.getInteger(strA08)) + 1;
        } else {
            integer = mediaFormat.getInteger(A05(1359, 5, 19));
        }
        this.A08 = integer;
        if (z10) {
            integer2 = (mediaFormat.getInteger(strA07) - mediaFormat.getInteger(strA06)) + 1;
        } else {
            integer2 = mediaFormat.getInteger(A05(971, 6, 26));
        }
        this.A06 = integer2;
        this.A01 = this.A02;
        if (C0671Hs.A02 >= 21) {
            int i10 = this.A0B;
            if (i10 == 90) {
                int i11 = this.A08;
                int rotatedHeight = this.A06;
                this.A08 = rotatedHeight;
                this.A06 = i11;
                this.A01 = 1.0f / this.A01;
            } else {
                if (A0e[6].length() == 11) {
                    throw new RuntimeException();
                }
                A0e[4] = "tMLsScMJVvSfEldK2kkn5FelCETUa7Eh";
                if (i10 == 270) {
                    int i12 = this.A08;
                    int rotatedHeight2 = this.A06;
                    this.A08 = rotatedHeight2;
                    this.A06 = i12;
                    this.A01 = 1.0f / this.A01;
                }
            }
        } else {
            int i13 = this.A0B;
            if (A0e[4].charAt(25) != 'e') {
                A0e[5] = "YnEjoYuo9QDNkry4zztMBrHkotN6qawB";
                this.A07 = i13;
            } else {
                this.A07 = i13;
            }
        }
        int rotatedHeight3 = this.A0F;
        mediaCodec.setVideoScalingMode(rotatedHeight3);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1L(Format format) throws C9F {
        super.A1L(format);
        this.A0X.A04(format);
        this.A02 = format.A02;
        this.A0B = format.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1M(C1037Wg c1037Wg) {
        this.A04++;
        this.A0K = Math.max(c1037Wg.A00, this.A0K);
        if (C0671Hs.A02 < 23 && this.A0S) {
            A1R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1N(C0551Ct c0551Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws D2 {
        this.A0P = A04(c0551Ct, format, A19());
        MediaFormat mediaFormatA03 = A03(format, this.A0P, this.A0Y, this.A0G);
        if (this.A0O == null) {
            HD.A04(A0T(c0551Ct));
            if (this.A0N == null) {
                this.A0N = DummySurface.A01(this.A0V, c0551Ct.A05);
            }
            this.A0O = this.A0N;
        }
        mediaCodec.configure(mediaFormatA03, this.A0O, mediaCrypto, 0);
        if (C0671Hs.A02 >= 23 && this.A0S) {
            this.A00 = new I3(this, mediaCodec);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1O(String str, long j10, long j11) {
        this.A0X.A07(str, j10, j11);
        this.A0Q = A0U(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (A0R(r8, r19 - r4) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r9 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        if (r9 != false) goto L45;
     */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A1P(long r32, long r34, android.media.MediaCodec r36, java.nio.ByteBuffer r37, int r38, int r39, long r40, boolean r42) throws com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A1P(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean):boolean");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final boolean A1Q(C0551Ct c0551Ct) {
        return this.A0O != null || A0T(c0551Ct);
    }

    public final void A1R() {
        if (!this.A0R) {
            this.A0R = true;
            this.A0X.A03(this.A0O);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh, com.facebook.ads.redexgen.X.InterfaceC04779k
    public final void A8C(int i10, Object obj) throws C9F {
        if (i10 == 1) {
            A0L((Surface) obj);
            return;
        }
        if (i10 == 4) {
            this.A0F = ((Integer) obj).intValue();
            MediaCodec mediaCodecA1C = A1C();
            if (mediaCodecA1C == null) {
                return;
            }
            int i11 = this.A0F;
            if (A0e[6].length() == 11) {
                throw new RuntimeException();
            }
            A0e[4] = "ynW9njiEKJeSgaNYH6SlaayD7qz19oDR";
            mediaCodecA1C.setVideoScalingMode(i11);
            return;
        }
        super.A8C(i10, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r9.A0S == false) goto L20;
     */
    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC1051Wu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A8r() {
        /*
            r9 = this;
            boolean r0 = super.A8r()
            r8 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L3f
            boolean r0 = r9.A0R
            if (r0 != 0) goto L36
            android.view.Surface r1 = r9.A0N
            if (r1 == 0) goto L18
            android.view.Surface r0 = r9.A0O
            if (r0 == r1) goto L36
        L18:
            android.media.MediaCodec r3 = r9.A1C()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C1A.A0e
            r0 = 6
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 11
            if (r1 == r0) goto L39
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1A.A0e
            java.lang.String r1 = "3hQTJaHLIy4JZfUSwiFMMfqMh"
            r0 = 6
            r2[r0] = r1
            if (r3 == 0) goto L36
            boolean r0 = r9.A0S
            if (r0 == 0) goto L3f
        L36:
            r9.A0J = r5
            return r8
        L39:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L3f:
            long r1 = r9.A0J
            r7 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L47
            return r7
        L47:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r1 = r9.A0J
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L52
            return r8
        L52:
            r9.A0J = r5
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A8r():boolean");
    }
}
