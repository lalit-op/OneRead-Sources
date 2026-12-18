package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.64, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass64 {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"o8zuart55Bmx3Pw0EGryupigSLJoPiZx", "bq35BXrVyo2MmN2pvK0AAoIbsBJXmHFn", "Ag4UQwTEuL9TJhKNxG6", "PmxOul6ExA7xevKGmIJ7", "bJjslG0QPgIDYXjJzGe0RXJuWF5PAt6I", "GLZoSVJacutm5kJ9CSmVpuybEaBnhneX", "dIwLXajRtHFv7I4e8IdUhcaSFtkhp8vw", "TtnuuoV6cihzxwpt43jVepBLS"};
    public static final String A03;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {112, 82, Field.ADDRESSBLOCK, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, Field.FORMCHECKBOX, 19, Field.ADVANCE, 86, Field.FORMCHECKBOX, 19, 82, Field.CONTROL, Field.FILESIZE, 86, Field.SECTION, Field.FORMCHECKBOX, Field.LISTNUM, 64, Field.LISTNUM, Field.ADDRESSBLOCK, Field.ADVANCE, 19, Field.LISTNUM, Field.ADDRESSBLOCK, Field.DOCPROPERTY, Field.BIDIOUTLINE, 19, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 19, Field.GREETINGLINE, 82, Field.LISTNUM, Field.ADDRESSBLOCK, 19, Field.FORMCHECKBOX, Field.HTMLCONTROL, Field.SECTION, 86, 82, Field.CONTROL, 29, Field.HTMLCONTROL, Field.CONTROL, Field.DOCPROPERTY, 22, Field.SHAPE, Field.CONTROL, Field.CONTROL, Field.SHAPE, Field.ADVANCE, Field.ADDRESSBLOCK, 22, Field.AUTOTEXTLIST, 86, Field.BIDIOUTLINE, 74, Field.CONTROL, Field.ADDIN, Field.BIDIOUTLINE, 22, Field.SHAPE, Field.DOCPROPERTY, Field.MERGESEQ, 82, Field.GREETINGLINE, Field.BIDIOUTLINE, 31, 86, Field.GREETINGLINE, Field.GREETINGLINE, 86, Field.ADDRESSBLOCK, Field.ADVANCE, 31, 80, Field.SHAPE, Field.DOCPROPERTY, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.HYPERLINK, Field.DOCPROPERTY, 31, 86, Field.BIDIOUTLINE, Field.SECTIONPAGES, 31, 80, Field.DOCPROPERTY, Field.SECTIONPAGES, 31, Field.HYPERLINK, Field.DOCPROPERTY, Field.ADVANCE, Field.SHAPE, Field.FILESIZE, Field.HYPERLINK, Field.CONTROL, Field.HYPERLINK, Field.ADVANCE, Field.INCLUDEPICTURE, 31, 112, Field.DOCPROPERTY, Field.FORMCHECKBOX, Field.ADVANCE, Field.INCLUDEPICTURE, Field.FILESIZE, Field.HYPERLINK, Field.SECTIONPAGES, Field.HYPERLINK, Field.SHAPE, 86, 120, Field.DOCPROPERTY, 114, Field.ADDRESSBLOCK, Field.HYPERLINK, Field.ADVANCE, Field.SHAPE, Field.FILESIZE, 109, 97, 99, 32, 105, 97, 97, 105, 98, 107, 32, 111, 96, 106, 124, 97, 103, 106, 32, 105, 99, 125, 32, 111, 106, 125, 32, 103, 106, 107, 96, 122, 103, 104, 103, 107, 124, 32, 125, 107, 124, 120, 103, 109, 107, 32, Field.ADDRESSBLOCK, Field.LISTNUM, Field.AUTOTEXT, Field.BIDIOUTLINE, Field.LISTNUM, 18, 30, Field.NUMCHARS, Field.SHAPE, 22, 30, 30, 22, 29, 20, Field.SHAPE, 16, 31, 21, 3, 30, 24, 21, Field.SHAPE, 22, Field.NUMCHARS, 2, Field.SHAPE, 18, 30, Field.NUMCHARS, Field.NUMCHARS, 30, 31, Field.SHAPE, Field.AUTONUM, 30, 30, 22, 29, 20, 33, 29, 16, 8, 34, 20, 3, 7, 24, 18, 20, 2, 36, 5, 24, 29, Field.INCLUDEPICTURE, Field.SECTION, 74, Field.SECTION, 86, 77, Field.FORMCHECKBOX, 106, 104, 121, 76, 105, 123, 104, 127, 121, 100, 126, 100, 99, 106, Field.INCLUDETEXT, 105, Field.INCLUDETEXT, 99, 107, 98, 123, 121, 104, Field.DOCPROPERTY, 120, 33, 59, 15, Field.FILLIN, Field.FILLIN, Field.GLOSSARY, 36, Field.DDE, 24, 36, 41, Field.EQ, Field.NUMWORDS, Field.DDE, 58, Field.USERADDRESS, 33, 43, Field.DDE, 59, 9, Field.USERADDRESS, 41, 33, 36, 41, 42, 36, Field.DDE, 43, Field.EQ, 14, 43, Field.GLOSSARY, 43, Field.AUTONUM, 3, Field.ASK, 22, 48, Field.QUOTE, 33, 41, 43, 44, Field.PAGEREF, 7, 44, Field.QUOTE, 32, Field.DDEAUTO, Field.FILLIN, Field.ASK};
        if (A02[0].charAt(25) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[7] = "5c2qL4dH8BvO0Uzn9h0t1hzuT";
        strArr[3] = "iopOujFX2mYmGwDZvEry";
        A01 = bArr;
    }

    static {
        A05();
        A03 = C03965w.class.getSimpleName();
        A00 = A04(ShapeTypes.GEAR_6, 52, 75);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    @Nullable
    public static C03965w A00(C7N c7n) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C03965w c03965wA01 = A01(c7n);
            if (c03965wA01 != null) {
                boolean zIsEmpty = TextUtils.isEmpty(c03965wA01.A03());
                if (A02[0].charAt(25) != 'L') {
                    throw new RuntimeException();
                }
                A02[4] = "uy9l7RLQ2P1HyKRuXc5qKTdvpqbxTZwF";
                if (zIsEmpty) {
                    c03965wA01 = A02(c7n);
                }
            } else {
                c03965wA01 = A02(c7n);
            }
            if (c03965wA01 == null || TextUtils.isEmpty(c03965wA01.A03())) {
                return A03(c7n);
            }
            return c03965wA01;
        }
        throw new IllegalStateException(A04(0, 43, 9));
    }

    @Nullable
    @VisibleForTesting
    public static C03965w A01(C7N c7n) {
        C7R adId = c7n.A04().A7W();
        if (adId != null) {
            return new C03965w(adId.getId(), adId.A8n(), EnumC03955v.A03);
        }
        return null;
    }

    @Nullable
    @VisibleForTesting
    public static C03965w A02(C7N c7n) {
        Object objA00;
        Method methodA02;
        Object objA01;
        Method methodA03 = AnonymousClass65.A02(A00, A04(257, 29, ShapeTypes.ACCENT_BORDER_CALLOUT_1), Context.class);
        if (methodA03 == null || (objA00 = AnonymousClass65.A00(null, methodA03, c7n)) == null || ((Integer) objA00).intValue() != 0 || (methodA02 = AnonymousClass65.A02(A04(65, 57, 11), A04(232, 20, 55), Context.class)) == null || (objA01 = AnonymousClass65.A00(null, methodA02, c7n)) == null) {
            return null;
        }
        Method methodA01 = AnonymousClass65.A01(objA01.getClass(), A04(252, 5, 38), new Class[0]);
        Method methodA04 = AnonymousClass65.A01(objA01.getClass(), A04(286, 24, ShapeTypes.CLOUD_CALLOUT), new Class[0]);
        if (methodA01 == null || methodA04 == null) {
            return null;
        }
        String str = (String) AnonymousClass65.A00(objA01, methodA01, new Object[0]);
        Boolean bool = (Boolean) AnonymousClass65.A00(objA01, methodA04, new Object[0]);
        if (str != null) {
            return new C03965w(str, bool != null && bool.booleanValue(), EnumC03955v.A07);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo] */
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    @VisibleForTesting
    public static C03965w A03(C7N c7n) {
        AnonymousClass63 anonymousClass63 = new AnonymousClass63();
        Intent intent = new Intent(A04(ShapeTypes.RIBBON, 51, 52));
        intent.setPackage(A04(43, 22, 2));
        if (c7n.bindService(intent, anonymousClass63, 1)) {
            try {
                final IBinder iBinderA02 = anonymousClass63.A02();
                ?? r0 = new IInterface(iBinderA02) { // from class: com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo
                    public static byte[] A01;
                    public static String[] A02 = {"", "dlCQJjSx2v0yIAE7uR5", "YVJONne7N3U8xm", "", "eKTK4BSI8P33PVYq98zfXeBzSnXDY", "", "Oc9p6kWmaRe51UGQv0AehnzsYEIJ", "vamZVSY5oxMc9Fm9XA4FwhL"};
                    public IBinder A00;

                    public static String A00(int i10, int i11, int i12) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                        int i13 = 0;
                        while (true) {
                            int length = bArrCopyOfRange.length;
                            String[] strArr = A02;
                            if (strArr[5].length() != strArr[0].length()) {
                                throw new RuntimeException();
                            }
                            A02[3] = "";
                            if (i13 >= length) {
                                return new String(bArrCopyOfRange);
                            }
                            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 80);
                            i13++;
                        }
                    }

                    public static void A01() {
                        A01 = new byte[]{42, Field.AUTONUM, Field.AUTONUMOUT, -11, Field.DDEAUTO, Field.AUTONUM, Field.AUTONUM, Field.DDEAUTO, Field.MACROBUTTON, 44, -11, Field.DATA, Field.AUTONUMLGL, 43, Field.SYMBOL, Field.AUTONUM, 48, 43, -11, Field.DDEAUTO, Field.AUTONUMOUT, 58, -11, Field.DATA, 43, 58, -11, 48, 43, 44, Field.AUTONUMLGL, 59, 48, Field.DDE, 48, 44, Field.SYMBOL, -11, 48, Field.AUTONUMLGL, 59, 44, Field.SYMBOL, Field.AUTONUMLGL, Field.DATA, Field.MACROBUTTON, -11, 16, 8, 43, 61, 44, Field.SYMBOL, 59, 48, 58, 48, Field.AUTONUMLGL, Field.DDEAUTO, 16, 43, 26, 44, Field.SYMBOL, 61, 48, 42, 44};
                    }

                    static {
                        A01();
                    }

                    {
                        this.A00 = iBinderA02;
                    }

                    public final String A02() throws RemoteException {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(A00(0, 68, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
                            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            String string = parcelObtain2.readString();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return string != null ? string : A00(0, 0, 88);
                        } catch (Throwable th2) {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            throw th2;
                        }
                    }

                    public final boolean A03() throws RemoteException {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(A00(0, 68, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
                            boolean z10 = true;
                            parcelObtain.writeInt(1);
                            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() == 0) {
                                z10 = false;
                            }
                            return z10;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.A00;
                    }
                };
                C03965w c03965w = new C03965w(r0.A02(), r0.A03(), EnumC03955v.A08);
                c7n.unbindService(anonymousClass63);
                return c03965w;
            } catch (Throwable th2) {
                try {
                    c7n.A07().A9C(A04(225, 7, 30), C04347s.A1Q, new C04357t(th2));
                } finally {
                    c7n.unbindService(anonymousClass63);
                }
            }
        }
        return null;
    }
}
