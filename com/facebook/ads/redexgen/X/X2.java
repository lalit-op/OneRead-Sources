package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.common.Preconditions;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X2 implements C8Z {
    public static byte[] A03;
    public static final String A04;
    public final C1058Xb A00;
    public final InterfaceC04518k<IX> A01;
    public final InterfaceC04518k<IX> A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{102, 100, 43, 34, 100, 48, 61, Field.AUTONUMOUT, 33, 126, 100, 24, 61, Field.NUMCHARS, Field.GLOSSARY, 60, Field.IMPORT, Field.DDE, 10, Field.DDE, Field.AUTONUM, 43, 56, Field.USERADDRESS, 60, 11, 60, 58, Field.AUTONUM, 43, 61, 29, 56, Field.DDE, 56, 59, 56, 42, 60, 105, Field.NOTEREF, Field.SECTION, Field.NOTEREF, Field.AUTOTEXTLIST, Field.NOTEREF, Field.TOA, 13, Field.NOTEREF, Field.HTMLCONTROL, Field.NOTEREF, Field.INCLUDEPICTURE, Field.AUTOTEXTLIST, 23, 13, 15, Field.SECTIONPAGES, 101, 109, 104, 97, 96, 36, 112, 107, 36, 103, 104, 97, 101, 118, 36, 97, 114, 97, 106, 112, 119, 36, 119, 112, 107, 118, 101, 99, 97, 97, Field.FORMTEXT, 78, Field.MERGESEQ, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 7, Field.FORMDROPDOWN, Field.NOTEREF, 7, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.ADVANCE, Field.SECTIONPAGES, Field.DOCPROPERTY, 78, Field.FORMTEXT, Field.MERGESEQ, 78, Field.ADDRESSBLOCK, Field.SECTIONPAGES, 7, Field.FORMTEXT, Field.TOA, 7, Field.SECTIONPAGES, Field.ADDIN, Field.SECTIONPAGES, Field.TOA, Field.FORMDROPDOWN, 7, Field.SECTION, Field.DOCPROPERTY, Field.NOTEREF, 74, 7, Field.INCLUDEPICTURE, Field.FORMTEXT, Field.FORMDROPDOWN, Field.FORMTEXT, Field.FILESIZE, Field.FORMTEXT, Field.ADVANCE, Field.SECTIONPAGES, 7, 107, 76, Field.INCLUDETEXT, Field.SECTION, Field.NOTEREF, Field.TOA, 13, Field.AUTOTEXTLIST, Field.SECTIONPAGES, 13, 64, Field.SECTIONPAGES, Field.HTMLCONTROL, Field.NOTEREF, 13, Field.NOTEREF, Field.HTMLCONTROL, Field.NOTEREF, Field.INCLUDEPICTURE, Field.AUTOTEXTLIST, Field.GREETINGLINE, 13, Field.MERGESEQ, Field.SHAPE, Field.SECTIONPAGES, 64, 13, Field.INCLUDETEXT, Field.INCLUDEPICTURE, 0, Field.MERGESEQ, Field.SECTION, Field.INCLUDETEXT, 74, Field.FILESIZE, Field.AUTOTEXTLIST, 13, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.SECTIONPAGES, Field.SHAPE, 76, 74, Field.NOTEREF, 13, Field.AUTOTEXT, 76, 78, Field.FORMTEXT, 13, Field.AUTOTEXTLIST, Field.SECTIONPAGES, 13, Field.NOTEREF, Field.HTMLCONTROL, Field.NOTEREF, Field.INCLUDEPICTURE, Field.AUTOTEXTLIST, Field.GREETINGLINE, 13, Field.TOA, 76, Field.AUTOTEXTLIST, 76, Field.AUTOTEXT, 76, Field.GREETINGLINE, Field.NOTEREF, 118, Field.ADDIN, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, Field.DOCPROPERTY, Field.ADVANCE, 16, Field.INCLUDETEXT, Field.SHAPE, 16, 64, Field.ADDIN, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.DOCPROPERTY, 16, Field.ADDIN, Field.GREETINGLINE, 16, Field.DOCPROPERTY, Field.FORMTEXT, Field.DOCPROPERTY, Field.GREETINGLINE, Field.INCLUDETEXT, 16, 86, Field.SECTIONPAGES, Field.SHAPE, Field.ADDRESSBLOCK, 16, Field.AUTOTEXTLIST, Field.GREETINGLINE, 29, 86, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.CONTROL, Field.HYPERLINK, Field.INCLUDETEXT, 16, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.SHAPE, Field.SECTIONPAGES, Field.ADDIN, Field.CONTROL, Field.DOCPROPERTY, 123, Field.BIDIOUTLINE, Field.ADVANCE, Field.ADDIN, Field.HYPERLINK, Field.AUTOTEXTLIST, 29, Field.TOA, 82, 29, Field.AUTOTEXT, Field.HYPERLINK, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 29, Field.TOA, Field.DOCPROPERTY, Field.HYPERLINK, 29, Field.FORMDROPDOWN, Field.NOTEREF, 80, Field.SHAPE, Field.HYPERLINK, Field.AUTOTEXT, 29, 82, Field.HTMLCONTROL, 29, Field.HYPERLINK, Field.MERGESEQ, Field.HYPERLINK, Field.FORMDROPDOWN, Field.TOA, 78, 29, Field.HTMLCONTROL, Field.AUTOTEXT, 82, 80, 29, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, Field.TOA, Field.BIDIOUTLINE, Field.SHAPE, Field.BIDIOUTLINE, 78, Field.HYPERLINK, 12, 43, Field.QUOTE, Field.ASK, Field.GLOSSARY, Field.DDEAUTO, 106, Field.USERADDRESS, Field.PAGEREF, 106, Field.SYMBOL, Field.GLOSSARY, 56, Field.QUOTE, 43, Field.ASK, Field.QUOTE, 48, Field.GLOSSARY, 106, 43, Field.DDEAUTO, 106, Field.GLOSSARY, 60, Field.GLOSSARY, 36, Field.USERADDRESS, 105, 78, Field.FORMTEXT, 76, Field.TOA, Field.FORMCHECKBOX, Field.NOTEREF, Field.ADVANCE, 13, 97, Field.INCLUDETEXT, 101, 86, Field.FILESIZE, 78, Field.ADVANCE, 115, Field.ADVANCE, Field.AUTOTEXT, 82, Field.SECTION, Field.FORMCHECKBOX, Field.FILESIZE, 114, Field.FILESIZE, Field.INCLUDEPICTURE, Field.AUTOTEXT, 82, Field.INCLUDETEXT, 100, Field.SECTION, Field.ADVANCE, Field.SECTION, Field.SECTIONPAGES, Field.SECTION, Field.FORMDROPDOWN, Field.FILESIZE, 56, 15, 9, 5, 24, 14, 74, 14, 11, 30, 11, 8, 11, 25, 15, 74, 12, 11, 3, 6, 31, 24, 15, 74, 5, 9, 9, 31, 24, 24, 15, 14, 74, 29, 2, 15, 4, 74, 24, 15, 11, 14, 3, 4, 13, 74, 15, Field.NUMCHARS, 15, 4, 30, 25, Field.INCLUDETEXT, 61, Field.DATA, Field.DATA, Field.SYMBOL, Field.EQ, 44, Field.DATA, Field.NUMCHARS, 25, 12, 25, Field.GLOSSARY, 34, Field.SHAPE, Field.NOTEREF, 78, Field.SECTIONPAGES, Field.SHAPE, Field.TOA, 114, Field.TOA, 76, Field.AUTOTEXTLIST, 76, Field.AUTOTEXT, 76, Field.GREETINGLINE, Field.NOTEREF, Field.SECTION, Field.CONTROL, Field.SECTION, Field.SECTION, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, 109, Field.HTMLCONTROL, 86, Field.DDEAUTO, 56, Field.DDEAUTO, Field.DDEAUTO, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.MACROBUTTON, 2, 41, Field.AUTONUMOUT, 48, 56, 100, 121, 125, 117, Field.EQ, 42, Field.DDEAUTO, 32, 43, Field.HYPERLINK, Field.DOCPROPERTY, Field.BIDIOUTLINE, Field.TOA, 12, 23, 18, 23, 22, 14, 23};
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ec A[Catch: 8t -> 0x0132, TryCatch #3 {8t -> 0x0132, blocks: (B:33:0x00e0, B:35:0x00ec, B:36:0x00fb, B:22:0x0088, B:24:0x008e, B:26:0x009a, B:27:0x00d6, B:39:0x0104, B:40:0x0108, B:42:0x010e, B:43:0x011e, B:44:0x0122, B:46:0x0128), top: B:59:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final int A0B(int i10, Set<String> set, Set<String> set2) {
        String strA00 = A00(412, 7, 26);
        int i11 = 0;
        int[] iArr = new int[30];
        byte[] bArr = new byte[30000];
        LinkedList linkedList = new LinkedList();
        try {
            linkedList.add(this.A02.A5O(bArr, iArr));
            List<JSONObject> listA01 = A01(new LinkedList(), bArr, iArr);
            while (((InterfaceC04508j) linkedList.getLast()).A9h()) {
                Arrays.fill(iArr, 0);
                linkedList.add(this.A02.A5O(bArr, iArr));
                listA01 = A01(listA01, bArr, iArr);
            }
            Iterator<JSONObject> it = listA01.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                try {
                    String string = next.getString(A00(423, 2, 0));
                    try {
                        if (set.contains(string)) {
                            int i12 = next.getInt(strA00) + 1;
                            if (i12 < i10) {
                                try {
                                    next.put(strA00, i12);
                                    this.A01.AFV(A09(next));
                                } catch (C04608t e4) {
                                    e = e4;
                                    if (this.A00.A04().A8f()) {
                                        Log.e(A04, A00(ShapeTypes.DOUBLE_WAVE, 68, 107), e);
                                    }
                                    A05(C04347s.A2K, e);
                                    return i11;
                                } catch (JSONException e10) {
                                    e = e10;
                                    try {
                                        if (this.A00.A04().A8f()) {
                                            Log.e(A04, A00(198, 47, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), e);
                                        }
                                        A05(C04347s.A2O, e);
                                    } catch (C04608t e11) {
                                        e = e11;
                                        if (this.A00.A04().A8f()) {
                                            Log.e(A04, A00(ShapeTypes.DOUBLE_WAVE, 68, 107), e);
                                        }
                                        A05(C04347s.A2K, e);
                                        return i11;
                                    }
                                }
                            } else {
                                i11++;
                            }
                            it.remove();
                        } else {
                            try {
                                if (set2.contains(string)) {
                                    if (this.A00.A04().A8f()) {
                                        String str = A00(39, 16, 107) + string + A00(0, 11, 2) + next.optString(A00(471, 4, 106), A00(475, 7, 63));
                                    }
                                    it.remove();
                                }
                            } catch (JSONException e12) {
                                e = e12;
                                if (this.A00.A04().A8f()) {
                                    Log.e(A04, A00(198, 47, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), e);
                                }
                                A05(C04347s.A2O, e);
                            }
                        }
                    } catch (C04608t e13) {
                        e = e13;
                    } catch (JSONException e14) {
                        e = e14;
                    }
                } catch (JSONException e15) {
                    e = e15;
                }
            }
            Iterator<JSONObject> it2 = listA01.iterator();
            while (it2.hasNext()) {
                this.A02.AFV(A09(it2.next()));
            }
            Iterator it3 = linkedList.iterator();
            while (it3.hasNext()) {
                ((InterfaceC04508j) it3.next()).A4l();
            }
        } catch (C04608t e16) {
            e = e16;
        }
        return i11;
    }

    static {
        A03();
        A04 = X2.class.getSimpleName();
    }

    public X2(C1058Xb c1058Xb) throws IOException {
        this.A00 = c1058Xb;
        this.A01 = new C1056Wz(C04488h.A00(A00(11, 28, 31), c1058Xb), new X4(this));
        this.A02 = new C1056Wz(C04488h.A00(A00(322, 37, 102), c1058Xb), new X3(this));
    }

    private List<JSONObject> A01(List<JSONObject> list, byte[] bArr, int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 == 0) {
                break;
            }
            try {
                list.add(A02(bArr, i10, i11));
            } catch (JSONException jsone) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(85, 45, 97), jsone);
                }
                int start = C04347s.A2O;
                A05(start, jsone);
            }
            i10 += i11;
        }
        return list;
    }

    public static JSONObject A02(byte[] bArr, int i10, int i11) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(bArr, i10, i10 + i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i10, String str) {
        C04357t c04357t = new C04357t(str);
        c04357t.A03(1);
        this.A00.A07().A9D(A00(425, 15, 107), i10, c04357t);
    }

    private void A05(int i10, Throwable th2) {
        this.A00.A07().A9C(A00(425, 15, 107), i10, new C04357t(th2));
    }

    public static byte[] A07(C7N c7n, String str, IX ix) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(423, 2, 0), str);
            jSONObject.put(A00(466, 5, 3), ix.A08());
            jSONObject.put(A00(471, 4, 106), ix.A06().toString());
            jSONObject.put(A00(462, 4, 86), LC.A02(ix.A04()));
            jSONObject.put(A00(450, 12, 27), LC.A02(ix.A03()));
            jSONObject.put(A00(440, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_3), ix.A07());
            String strA00 = A00(419, 4, 62);
            JSONObject eventJson = new JSONObject(ix.A09());
            jSONObject.put(strA00, eventJson);
            jSONObject.put(A00(412, 7, 26), 0);
        } catch (JSONException e4) {
            if (c7n.A04().A8f()) {
                Log.e(A04, A00(294, 28, 12), e4);
            }
        }
        return jSONObject.toString().getBytes();
    }

    public static byte[] A09(JSONObject jSONObject) {
        return jSONObject.toString().getBytes();
    }

    public final int A0A() {
        try {
            return this.A01.A7U();
        } catch (C04608t e4) {
            if (this.A00.A04().A8f()) {
                Log.e(A04, A00(245, 49, ShapeTypes.RIBBON_2), e4);
                return 0;
            }
            return 0;
        }
    }

    public final List<JSONObject> A0C(int i10) {
        int totalFetched = 0;
        if (i10 == -1) {
            totalFetched = 1;
            i10 = 30;
        }
        int[] eventSizes = new int[i10];
        byte[] bArr = new byte[i10 * 1000];
        List<JSONObject> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        try {
            InterfaceC04508j interfaceC04508jA5O = this.A01.A5O(bArr, eventSizes);
            linkedList2.add(interfaceC04508jA5O);
            int iA5P = interfaceC04508jA5O.A5P();
            linkedList = A01(linkedList, bArr, eventSizes);
            while (noLimit && (iA5P < i10 || totalFetched != 0)) {
                if (totalFetched == 0) {
                    eventSizes = new int[i10 - iA5P];
                } else {
                    Arrays.fill(eventSizes, 0);
                }
                interfaceC04508jA5O = this.A01.A5O(bArr, eventSizes);
                linkedList2.add(interfaceC04508jA5O);
                linkedList = A01(linkedList, bArr, eventSizes);
            }
            Iterator<JSONObject> it = linkedList.iterator();
            while (noLimit) {
                this.A02.AFV(A09(it.next()));
            }
            Iterator it2 = linkedList2.iterator();
            while (noLimit) {
                ((InterfaceC04508j) it2.next()).A4l();
            }
        } catch (C04608t e4) {
            boolean noLimit = this.A00.A04().A8f();
            if (noLimit) {
                Log.e(A04, A00(359, 53, 44), e4);
            }
            A05(C04347s.A2L, e4);
        }
        return linkedList;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void A43() {
        try {
            this.A01.clear();
            this.A02.clear();
        } catch (C04608t e4) {
            if (this.A00.A04().A8f()) {
                Log.e(A04, A00(55, 30, 66), e4);
            }
            A05(C04347s.A2I, e4);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void AG8(final IX ix, final C8W<String> c8w) {
        Executor executor = LQ.A07;
        final InterfaceC04518k<IX> interfaceC04518k = this.A01;
        final C1058Xb c1058Xb = this.A00;
        LN.A00(executor, new AsyncTask<Void, Void, String>(ix, c8w, interfaceC04518k, c1058Xb) { // from class: com.facebook.ads.redexgen.X.8a
            public static byte[] A05;
            public static String[] A06 = {"eZRg0", "9V6E8W", "xj5QhV", "OA95VIvTvwhgOpg1JzD5APn5ld4Fxl09", "KVXKxw3vFVm2nsonOqXLQ2M9", "1wiEXg5TWKy6aTJl", "hr3sX5JQ1zlqribj", "Vt9t5ut5ZgjhHbMTByjzA5y3IT5Rov5"};

            @Nullable
            public C04608t A00;
            public final C7N A01;
            public final C8W<String> A02;
            public final InterfaceC04518k<IX> A03;
            public final IX A04;

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 55);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A05 = new byte[]{26, Field.DATA, 31, 31, 2, 31, 77, 0, 8, 30, 30, 12, 10, 8, 77, 14, 12, 3, 3, 2, 25, 77, 15, 8, 77, 3, 24, 1, 1, 13, Field.DDEAUTO, Field.ASK, Field.ASK, Field.DATA, Field.GLOSSARY, Field.ASK, 97, 36, Field.IMPORT, 36, Field.GLOSSARY, Field.AUTONUMLGL, 123, 97, 9, 30, 24, 20, 9, 31, 36, 31, 26, 15, 26, 25, 26, 8, 30};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8k != com.facebook.ads.internal.eventstorage.record.RecordDatabase<com.facebook.ads.internal.logging.AdEvent> */
            {
                this.A04 = ix;
                this.A03 = interfaceC04518k;
                this.A02 = c8w;
                this.A01 = c1058Xb;
            }

            @Nullable
            private final String A01(Void... voidArr) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return null;
                }
                String string = null;
                try {
                    try {
                        string = UUID.randomUUID().toString();
                        this.A01.A07().A8S(this.A04.A06().toString());
                        if (TextUtils.isEmpty(this.A04.A08())) {
                            return null;
                        }
                        if (this.A01.A04().A8f()) {
                            String str = A00(29, 15, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT) + this.A04.A06().toString() + A00(0, 1, 13) + this.A04.A09().toString();
                        }
                        this.A03.AFV(X2.A07(this.A01, string, this.A04));
                        return string;
                    } catch (C04608t e4) {
                        this.A00 = e4;
                        InterfaceC04337r interfaceC04337rA07 = this.A01.A07();
                        String eventId = A00(44, 15, 76);
                        interfaceC04337rA07.A9C(eventId, C04347s.A2M, new C04357t(e4));
                    }
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                    return null;
                }
            }

            private final void A03(String str) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A02.A02(str);
                    } else {
                        this.A02.A01(0, (String) Preconditions.checkNotNull(this.A00.getMessage(), A00(1, 28, 90)));
                    }
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                }
            }

            @Override // android.os.AsyncTask
            @Nullable
            public final /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return null;
                }
                try {
                    return A01(voidArr);
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                    if (A06[7].length() != 31) {
                        throw new RuntimeException();
                    }
                    A06[1] = "V";
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ void onPostExecute(String str) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return;
                }
                try {
                    A03(str);
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                }
            }
        }, new Void[0]);
    }
}
