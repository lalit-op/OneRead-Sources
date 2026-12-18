package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.redexgen.X.BG;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(18)
public final class C1033Wc<T extends BG> implements BF<T>, InterfaceC0514Aw<T> {
    public static byte[] A0D;
    public static String[] A0E = {"ANYLgz", "oJggquXjFajkvVakw", "NhfBTMehdsUwmjJG25", "fCdIhqwNOTcaInr5tUyGNlroBtV", "OEWoY1V4f4faBwRg332bHxVOSHWwx21M", "QEXYlj0kmMt4ztT6jdLWJjem", "2UI8DlmhQXrJ84vyuAUmahlNAt", "mJ2nqf9sK7no"};
    public int A00;
    public Looper A01;
    public byte[] A02;
    public final int A03;
    public final B2 A04;
    public final BM<T> A05;
    public final BQ A06;
    public final HashMap<String, String> A07;
    public final List<C1034Wd<T>> A08;
    public final List<C1034Wd<T>> A09;
    public final UUID A0A;
    public final boolean A0B;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/Wc<TT;>.MediaDrmHandler; */
    public volatile B5 A0C;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            String[] strArr = A0E;
            if (strArr[1].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0E[4] = "NBGjCtubpQRAXyW4McbyIV8QsblEY4y1";
            bArrCopyOfRange[i13] = (byte) (i14 ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{105, Field.NOTEREF, Field.MERGESEQ, 76, Field.HYPERLINK, Field.SECTION, Field.AUTOTEXTLIST, 105, Field.SHAPE, 64, 126, Field.NOTEREF, Field.GREETINGLINE, Field.GREETINGLINE, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 96, 74, Field.SHAPE, Field.AUTONUMLGL, 3, Field.NUMCHARS, 56, 31, 24, 5, Field.AUTONUMLGL, 16, 5, 16, Field.ADDIN, 30, 31, 29, 8, Field.ADDIN, 18, 30, 31, 5, 16, 24, 31, 2, Field.ADDIN, 18, 30, Field.NUMCHARS, Field.NUMCHARS, 30, 31, Field.ADDIN, 33, 34, 34, Field.SYMBOL, Field.ADDIN, 34, 18, 25, 20, Field.NUMCHARS, 20, Field.AUTONUMLGL, 16, 5, 16, Field.SHAPE, Field.ADDIN, 48, 2, 2, 4, Field.NUMCHARS, 24, 31, 22, Field.ADDIN, 2, 4, 1, 1, 30, 3, 5, Field.ADDIN, 23, 30, 3, Field.MERGESEQ, Field.ADDIN, 31, 30, 31, 77, 119, 118, 119, 103, 48, Field.AUTONUM, 61, 48, 98, 100, 111, 114};
    }

    static {
        A03();
    }

    public static DrmInitData.SchemeData A00(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.A01);
        int i10 = 0;
        while (true) {
            boolean z11 = false;
            if (i10 >= drmInitData.A01) {
                break;
            }
            DrmInitData.SchemeData schemeDataA01 = drmInitData.A01(i10);
            if (schemeDataA01.A02(uuid) || (AnonymousClass99.A01.equals(uuid) && schemeDataA01.A02(AnonymousClass99.A02))) {
                z11 = true;
            }
            if (z11 && (schemeDataA01.A04 != null || z10)) {
                arrayList.add(schemeDataA01);
            }
            i10++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (AnonymousClass99.A05.equals(uuid)) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i11);
                int iA00 = schemeData.A01() ? CE.A00(schemeData.A04) : -1;
                if (C0671Hs.A02 < 23 && iA00 == 0) {
                    return schemeData;
                }
                if (C0671Hs.A02 >= 23 && iA00 == 1) {
                    return schemeData;
                }
            }
        }
        return (DrmInitData.SchemeData) arrayList.get(0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    public final void A04(Handler handler, B3 b10) {
        this.A04.A03(handler, b10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.facebook.ads.redexgen.X.BF
    public final BE<T> A2Q(Looper looper, DrmInitData drmInitData) {
        Looper looper2 = this.A01;
        HD.A04(looper2 == null || looper2 == looper);
        if (this.A09.isEmpty()) {
            this.A01 = looper;
            if (this.A0C == null) {
                this.A0C = new B5(this, looper);
            }
        }
        DrmInitData.SchemeData schemeDataA00 = null;
        C1034Wd<T> c1034Wd = null;
        if (this.A02 == null && (schemeDataA00 = A00(drmInitData, this.A0A, false)) == null) {
            B6 b10 = new B6(this.A0A);
            this.A04.A04(b10);
            return new C1032Wb(new BC(b10));
        }
        if (!this.A0B) {
            if (!this.A09.isEmpty()) {
                c1034Wd = this.A09.get(0);
            }
        } else {
            byte[] bArr = schemeDataA00 != null ? schemeDataA00.A04 : null;
            if (A0E[7].length() == 0) {
                throw new RuntimeException();
            }
            A0E[7] = "zebyso9QALf6mFi2tznux8P";
            Iterator<C1034Wd<T>> it = this.A09.iterator();
            while (true) {
                if (it.hasNext()) {
                    C1034Wd<T> next = it.next();
                    if (next.A0M(bArr)) {
                        c1034Wd = next;
                        break;
                    }
                } else {
                    c1034Wd = null;
                    break;
                }
            }
        }
        if (c1034Wd == null) {
            c1034Wd = new C1034Wd<>(this.A0A, this.A05, this, schemeDataA00, this.A00, this.A02, this.A07, this.A06, looper, this.A04, this.A03);
            this.A09.add(c1034Wd);
        }
        c1034Wd.A0G();
        return c1034Wd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (r4.equals(r5) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
    
        if (r4.equals(r5) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
    
        return true;
     */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    @Override // com.facebook.ads.redexgen.X.BF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A3y(@androidx.annotation.NonNull com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r7) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1033Wc.A3y(com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData):boolean");
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Aw
    public final void ACE() {
        for (C1034Wd<T> c1034Wd : this.A08) {
            String[] strArr = A0E;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            A0E[4] = "E3b0MKGlV7Qlh8NFsi3ziriRt4u9XqXm";
            c1034Wd.A0H();
        }
        this.A08.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Aw
    public final void ACF(Exception exc) {
        Iterator<C1034Wd<T>> it = this.A08.iterator();
        while (it.hasNext()) {
            it.next().A0K(exc);
        }
        this.A08.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Aw
    public final void ADi(C1034Wd<T> c1034Wd) {
        this.A08.add(c1034Wd);
        if (this.A08.size() == 1) {
            c1034Wd.A0I();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BE != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BG> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BG> */
    @Override // com.facebook.ads.redexgen.X.BF
    public final void AEA(BE<T> be2) {
        if (be2 instanceof C1032Wb) {
            return;
        }
        C1034Wd<T> c1034Wd = (C1034Wd) be2;
        if (c1034Wd.A0L()) {
            this.A09.remove(c1034Wd);
            if (this.A08.size() > 1 && this.A08.get(0) == c1034Wd) {
                List<C1034Wd<T>> list = this.A08;
                if (A0E[7].length() == 0) {
                    throw new RuntimeException();
                }
                String[] strArr = A0E;
                strArr[1] = "8HEKS9j6P5APhESSR";
                strArr[3] = "SFo7ZRHt72jFDiQQTk8v57UjUPr";
                list.get(1).A0I();
            }
            this.A08.remove(c1034Wd);
        }
    }
}
