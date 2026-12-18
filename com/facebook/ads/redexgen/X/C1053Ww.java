package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ww, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1053Ww implements InterfaceC04829p {
    public static byte[] A04;
    public final int A00;
    public final long A01;
    public final Context A02;

    @Nullable
    public final BF<C1031Wa> A03;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{113, 80, Field.FORMDROPDOWN, Field.ADVANCE, 64, Field.AUTOTEXTLIST, Field.SECTION, 103, 80, Field.HTMLCONTROL, Field.ADDIN, 80, Field.FORMCHECKBOX, 80, Field.FORMCHECKBOX, Field.FORMTEXT, 115, Field.ADVANCE, 86, Field.SECTION, Field.LISTNUM, Field.FORMCHECKBOX, 76, 127, Field.NOTEREF, Field.NOTEREF, Field.DOCPROPERTY, Field.NOTEREF, 26, Field.FORMDROPDOWN, Field.ADVANCE, Field.TOA, 78, Field.HTMLCONTROL, Field.ADVANCE, 78, Field.FORMDROPDOWN, Field.HTMLCONTROL, 78, Field.FORMDROPDOWN, Field.ADVANCE, Field.ADDRESSBLOCK, 26, 124, 124, Field.CONTROL, 74, Field.SHAPE, Field.ADDRESSBLOCK, 26, Field.SHAPE, Field.SECTIONPAGES, 78, Field.SHAPE, Field.ADVANCE, Field.TOA, Field.FORMDROPDOWN, Field.DOCPROPERTY, Field.ADVANCE, 60, 11, 11, 22, 11, Field.AUTOTEXTLIST, 16, 23, 10, 13, 24, 23, 13, 16, 24, 13, 16, 23, 30, Field.AUTOTEXTLIST, Field.BARCODE, Field.AUTONUMLGL, 56, 58, Field.AUTOTEXTLIST, Field.NUMCHARS, 1, 13, Field.NUMCHARS, 23, 10, 16, 22, 23, 59, 12, 12, 17, 12, Field.GREETINGLINE, 23, 16, 13, 10, 31, 16, 10, 23, 31, 10, 23, 16, 25, Field.GREETINGLINE, Field.EQ, 14, 11, 13, Field.GREETINGLINE, Field.NUMWORDS, 6, 10, Field.NUMWORDS, 16, 13, 23, 17, 16, 24, Field.GLOSSARY, Field.GLOSSARY, Field.GOTOBUTTON, Field.GLOSSARY, 125, Field.AUTONUMOUT, Field.MACROBUTTON, Field.DDEAUTO, 41, 60, Field.MACROBUTTON, 41, Field.AUTONUMOUT, 60, 41, Field.AUTONUMOUT, Field.MACROBUTTON, 58, 125, 11, 13, 100, 125, 56, Field.PAGEREF, 41, 56, Field.MACROBUTTON, Field.DDEAUTO, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.MACROBUTTON, Field.ADDRESSBLOCK, 126, 112, 117, 116, 117, Field.EQ, Field.CONTROL, 119, 124, 97, 116, 118, 80, 100, 117, 120, 126, Field.INCLUDEPICTURE, 116, 127, 117, 116, 99, 116, 99, Field.BARCODE, Field.ADDIN, 114, 124, 121, 120, 121, 61, Field.ADDIN, 116, 127, 123, 113, 124, 126, Field.BIDIOUTLINE, 104, 121, 116, 114, Field.AUTOTEXT, 120, 115, 121, 120, 111, 120, 111, Field.MACROBUTTON, Field.DDE, 14, 0, 5, 4, 5, Field.SECTION, Field.DDE, 8, 3, 14, 17, 20, 18, 32, 20, 5, 8, 14, Field.MACROBUTTON, 4, 15, 5, 4, 19, 4, 19, Field.AUTOTEXT, Field.AUTONUM, 21, Field.NUMWORDS, 30, 31, 30, Field.LISTNUM, Field.AUTONUM, 19, 24, 12, 10, 2, 44, 19, 30, 31, 21, Field.DATA, 31, 20, 30, 31, 8, 31, 8, Field.ADVANCE, Field.MERGESEQ, Field.FORMCHECKBOX, Field.FILESIZE, 6, 78, Field.TOA, Field.MERGESEQ, 77, 74, Field.FORMCHECKBOX, Field.FORMCHECKBOX, Field.INCLUDEPICTURE, 6, Field.TOA, 76, Field.HTMLCONTROL, 6, Field.SECTION, Field.FORMTEXT, Field.BIDIOUTLINE, 77, Field.LISTNUM, Field.FORMTEXT, Field.TOA, Field.INCLUDETEXT, 6, 77, 80, Field.FORMCHECKBOX, Field.HYPERLINK, Field.INCLUDETEXT, Field.TOA, Field.ADDIN, 77, Field.LISTNUM, 26, 6, 77, 80, Field.BIDIOUTLINE, 6, 78, 78, Field.FILESIZE, Field.HYPERLINK, 77, Field.AUTOTEXT, 6, 110, 78, Field.FILESIZE, Field.HYPERLINK, 77, Field.AUTOTEXT, 105, Field.ADDRESSBLOCK, 76, Field.SECTION, Field.FORMCHECKBOX, 122, 77, Field.FORMTEXT, 76, 77, Field.LISTNUM, 77, Field.LISTNUM, Field.ADVANCE, Field.HYPERLINK, Field.LISTNUM, 25, Field.ADDIN, 86, Field.ADVANCE, 82, Field.DOCPROPERTY, Field.HYPERLINK, Field.HYPERLINK, Field.BIDIOUTLINE, 25, 86, Field.FORMDROPDOWN, Field.INCLUDETEXT, 25, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, 82, Field.FILESIZE, Field.AUTOTEXTLIST, 86, Field.HTMLCONTROL, 25, 82, Field.AUTOTEXT, Field.HYPERLINK, Field.FORMCHECKBOX, Field.HTMLCONTROL, 86, 78, 82, Field.FILESIZE, 5, 25, 82, Field.AUTOTEXT, Field.INCLUDEPICTURE, 25, Field.ADDIN, Field.HTMLCONTROL, 86, Field.ADVANCE, 25, 123, Field.GREETINGLINE, Field.DOCPROPERTY, Field.ADDIN, Field.HTMLCONTROL, 86, Field.ADVANCE, 118, Field.SECTIONPAGES, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.HYPERLINK, 101, 82, Field.AUTOTEXTLIST, Field.FORMDROPDOWN, 82, Field.FILESIZE, 82, Field.FILESIZE, Field.CONTROL, Field.HTMLCONTROL, Field.AUTOTEXTLIST, 26, 82, Field.DOCPROPERTY, Field.CONTROL, Field.ADDIN, 86, Field.HTMLCONTROL, Field.HTMLCONTROL, Field.SHAPE, 26, Field.DOCPROPERTY, 80, Field.FORMCHECKBOX, 26, Field.ADDRESSBLOCK, Field.LISTNUM, 64, Field.ADDIN, Field.FORMTEXT, Field.LISTNUM, Field.DOCPROPERTY, Field.HYPERLINK, 26, Field.ADDIN, 76, Field.HTMLCONTROL, Field.INCLUDETEXT, Field.HYPERLINK, Field.DOCPROPERTY, 77, Field.ADDIN, Field.FORMTEXT, 6, 26, Field.ADDIN, 76, 64, 26, Field.HTMLCONTROL, Field.INCLUDETEXT, Field.SECTION, Field.FORMCHECKBOX, 26, 120, Field.ADDRESSBLOCK, 86, Field.HTMLCONTROL, Field.INCLUDETEXT, Field.SECTION, Field.FORMCHECKBOX, 117, Field.SECTION, 80, Field.ADDRESSBLOCK, Field.HTMLCONTROL, 102, Field.ADDIN, Field.LISTNUM, 80, Field.ADDIN, Field.FORMTEXT, Field.ADDIN, Field.FORMTEXT, 60, 48, Field.GOTOBUTTON, 113, Field.SYMBOL, Field.USERADDRESS, 60, 58, 61, 48, 48, Field.AUTONUMOUT, 113, Field.USERADDRESS, 59, 44, 113, Field.AUTONUM, Field.EQ, 43, 58, Field.DDE, Field.EQ, Field.USERADDRESS, Field.MACROBUTTON, 113, 58, Field.FILLIN, 48, Field.GLOSSARY, Field.MACROBUTTON, Field.USERADDRESS, Field.ASK, 58, Field.DDE, 109, 113, 58, Field.FILLIN, 43, 113, 41, Field.GLOSSARY, 102, 113, 19, Field.AUTONUM, 61, 41, Field.GLOSSARY, Field.FILLIN, 9, Field.AUTONUM, 59, 58, 48, 13, 58, Field.EQ, 59, 58, Field.DDE, 58, Field.DDE};
    }

    public C1053Ww(Context context) {
        this(context, 0);
    }

    public C1053Ww(Context context, int i10) {
        this(context, null, i10, 5000L);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Deprecated
    public C1053Ww(Context context, @Nullable BF<C1031Wa> bf2, int i10, long j10) {
        this.A02 = context;
        this.A00 = i10;
        this.A01 = j10;
        this.A03 = bf2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A02(Context context, @Nullable BF<C1031Wa> bf2, long j10, Handler handler, IG ig2, int extensionRendererIndex, ArrayList<InterfaceC1051Wu> arrayList) throws Exception {
        arrayList.add(new C1A(context, Cz.A00, j10, bf2, false, handler, ig2, 50));
        if (extensionRendererIndex == 0) {
            return;
        }
        int size = arrayList.size();
        if (extensionRendererIndex == 2) {
            size--;
        }
        try {
            try {
                Class<?> cls = Class.forName(A00(469, 64, 11));
                Class<?> clazz = Boolean.TYPE;
                Class<?> clazz2 = Long.TYPE;
                Class<?> clazz3 = Integer.TYPE;
                try {
                    arrayList.add(size, (InterfaceC1051Wu) cls.getConstructor(clazz, clazz2, Handler.class, IG.class, clazz3).newInstance(true, Long.valueOf(j10), handler, ig2, 50));
                    Log.i(A00(0, 23, 97), A00(243, 27, 46));
                } catch (Exception e4) {
                    e = e4;
                    throw new RuntimeException(A00(ShapeTypes.VERTICAL_SCROLL, 33, 9), e);
                }
            } catch (ClassNotFoundException unused) {
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A03(Context context, @Nullable BF<C1031Wa> bf2, AE[] aeArr, Handler handler, AM am, int i10, ArrayList<InterfaceC1051Wu> arrayList) throws Exception {
        int extensionRendererIndex;
        int i11;
        String strA00 = A00(0, 23, 97);
        arrayList.add(new C02771e(context, Cz.A00, bf2, false, handler, am, A7.A00(context), aeArr));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            extensionRendererIndex = size + 1;
            try {
                arrayList.add(size, (InterfaceC1051Wu) Class.forName(A00(403, 66, 96)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
                Log.i(strA00, A00(215, 28, 53));
            } catch (ClassNotFoundException unused) {
            } catch (Exception e4) {
                e = e4;
                throw new RuntimeException(A00(93, 34, 42), e);
            }
        } catch (ClassNotFoundException unused2) {
            extensionRendererIndex = size;
        } catch (Exception e10) {
            e = e10;
        }
        try {
            i11 = extensionRendererIndex + 1;
            try {
                arrayList.add(extensionRendererIndex, (InterfaceC1051Wu) Class.forName(A00(337, 66, 99)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
                Log.i(strA00, A00(ShapeTypes.CHART_PLUS, 28, 73));
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e11) {
                e = e11;
                throw new RuntimeException(A00(59, 34, 45), e);
            }
        } catch (ClassNotFoundException unused4) {
            i11 = extensionRendererIndex;
        } catch (Exception e12) {
            e = e12;
        }
        try {
            try {
                try {
                    arrayList.add(i11, (InterfaceC1051Wu) Class.forName(A00(270, 67, ShapeTypes.ELLIPSE_RIBBON)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
                    Log.i(strA00, A00(160, 27, 69));
                } catch (Exception e13) {
                    e = e13;
                    throw new RuntimeException(A00(23, 36, 110), e);
                }
            } catch (ClassNotFoundException unused5) {
            }
        } catch (Exception e14) {
            e = e14;
        }
    }

    private final void A04(Context context, DC dc2, Looper looper, int i10, ArrayList<InterfaceC1051Wu> arrayList) {
        arrayList.add(new C3B(dc2, looper));
    }

    private final void A05(Context context, FU fu, Looper looper, int i10, ArrayList<InterfaceC1051Wu> arrayList) {
        arrayList.add(new AnonymousClass39(fu, looper));
    }

    private final AE[] A06() {
        return new AE[0];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC04829p
    public final InterfaceC1051Wu[] A4U(Handler handler, IG ig2, AM am, FU fu, DC dc2, @Nullable BF<C1031Wa> bf2) throws Exception {
        BF<C1031Wa> bf3 = bf2;
        if (bf3 == null) {
            bf3 = this.A03;
        }
        ArrayList<InterfaceC1051Wu> arrayList = new ArrayList<>();
        A02(this.A02, bf3, this.A01, handler, ig2, this.A00, arrayList);
        A03(this.A02, bf3, A06(), handler, am, this.A00, arrayList);
        A05(this.A02, fu, handler.getLooper(), this.A00, arrayList);
        A04(this.A02, dc2, handler.getLooper(), this.A00, arrayList);
        return (InterfaceC1051Wu[]) arrayList.toArray(new InterfaceC1051Wu[arrayList.size()]);
    }
}
