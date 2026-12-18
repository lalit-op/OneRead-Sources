package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class OM {
    public static byte[] A0K;
    public static final AtomicInteger A0L;
    public static final AtomicInteger A0M;

    @Nullable
    public OB A02;

    @Nullable
    public OK A03;

    @Nullable
    public OL A04;

    @Nullable
    public QA A05;
    public final int A08;
    public final AbstractC1124Zs A09;
    public final C6M A0A;
    public final C1059Xc A0B;
    public final InterfaceC0677Ia A0C;
    public final C0685Ii A0D;
    public final O9 A0E;
    public final S1 A0F;
    public final OX A0G;
    public final OY A0H;
    public final LinkedList<OJ> A0J = new LinkedList<>();
    public LD A01 = new LD();
    public boolean A07 = true;
    public boolean A06 = false;
    public long A00 = -1;
    public final String A0I = UUID.randomUUID().toString();

    public static String A0A(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0K = new byte[]{Field.PAGEREF, Field.BARCODE, Field.FILLIN, 56, 61, Field.FILLIN, Field.SYMBOL, 13, 34, Field.DATA, Field.USERADDRESS, Field.QUOTE, Field.PAGEREF, Field.DATA, 5, 34, 56, 41, Field.USERADDRESS, 42, Field.DDE, Field.GLOSSARY, 41, 5, 0, Field.AUTONUM, 1, 20, 11, 22, 16, 13, 10, 3, 34, 13, 10, 13, 23, 12, 1, 0, 76, Field.INCLUDEPICTURE, Field.SECTION, 23, Field.INCLUDEPICTURE, 77, Field.SHAPE, 96, 101, Field.FORMDROPDOWN, 100, 113, 110, 115, 117, 104, 111, 102, 82, 117, 96, 115, 117, 100, 101, 41, Field.ASK, 36, 114, Field.ASK, Field.DATA, 58, 34, Field.IMPORT, Field.IMPORT, 34, 32, 43, Field.ASK, Field.FILLIN, 20, 21, 13, Field.AUTONUM, Field.DDEAUTO, 10, 9, Field.NUMCHARS, 11, 0, 13, 12, Field.DDEAUTO, 26, 9, 5, 13, 44, 9, Field.NUMCHARS, 9, Field.ADVANCE, Field.SECTIONPAGES, Field.FILESIZE, Field.FILESIZE, 82, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, 96, 97, 121, Field.SECTIONPAGES, Field.LISTNUM, 48, 36, Field.IMPORT, 59, Field.MACROBUTTON, Field.PAGEREF, 120, 121, 86, 116, 99, 126, 97, 126, 99, 110, Field.FORMCHECKBOX, 118, 98, 100, 114, 115, Field.BARCODE, 48, Field.GOTOBUTTON, 100, 48, Field.USERADDRESS, 44, 36, Field.PAGEREF, 10, Field.DATA, Field.BARCODE, 34, 61, 34, Field.BARCODE, Field.GOTOBUTTON, 25, Field.DDEAUTO, 56, Field.USERADDRESS, Field.ASK, Field.DDEAUTO, Field.GLOSSARY, 99, 108, 110, 56, 108, 98, 112, Field.FORMDROPDOWN, 82, 127, 80, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.AUTOTEXTLIST, 122, Field.TOA, 80, 80, Field.AUTOTEXT, Field.SHAPE, 78, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, 82, 106, Field.DOCPROPERTY, Field.AUTOTEXTLIST, Field.MERGESEQ, 20, Field.NUMWORDS, 25, Field.AUTOTEXT, Field.NUMWORDS, 21, Field.INCLUDEPICTURE, Field.SECTIONPAGES, 106, Field.AUTOTEXTLIST, 64, 64, Field.SHAPE, Field.AUTOTEXT, Field.GREETINGLINE, Field.TOA, Field.TOA, Field.SECTIONPAGES, 122, Field.FILESIZE, Field.TOA, Field.HTMLCONTROL, 4, 11, 9, Field.SHAPE, 11, 5, Field.NOTEREF, Field.TOA, 113, Field.FORMTEXT, Field.MERGESEQ, 82, Field.SECTIONPAGES, 117, Field.SECTIONPAGES, Field.FORMTEXT, Field.INCLUDEPICTURE, 15, 0, 2, Field.ADVANCE, 0, 11, 7, 0, 2, Field.ADVANCE, 0, 11, 7, 0, 2, Field.ADVANCE, 0, 14, Field.NUMCHARS, 120, 121, Field.SECTION, 118, 123, 98, 114, 64, 101, 126, 99, 99, 114, 121, Field.BARCODE, 48, Field.GOTOBUTTON, 100, 48, 59, Field.IMPORT, 48, Field.GOTOBUTTON, 100, 48, Field.USERADDRESS, 44, 106, 124, 122, 118, 119, 125, Field.FORMTEXT, 122, 113, 120, 119, 119, 124, 117, 20, 2, 19, Field.ASK, 18, 19, 15, 44, 2, 30, Field.AUTOTEXT, 64, Field.SECTIONPAGES, 20, 64, Field.MERGESEQ, 64, Field.SECTIONPAGES, 20, 64, 78, Field.BIDIOUTLINE, 77, Field.HTMLCONTROL, 74, 124, Field.SHAPE, 77, Field.HTMLCONTROL, 8, 10, 127, 77, 77, Field.HTMLCONTROL, 74, 77, 22, 25, Field.NUMWORDS, 77, 25, 18, 25, Field.NUMWORDS, 77, 25, 23, 2, 20, 5, Field.MACROBUTTON, 16, 2, 20, Field.FORMCHECKBOX, Field.FILESIZE, Field.GOTOBUTTON, 30, 31, 23, 24, 22, Field.AUTOTEXTLIST, 86, Field.ADVANCE, 2, 86, Field.ADDRESSBLOCK, 86, Field.ADVANCE, 2, 86, Field.HYPERLINK, Field.SYMBOL, 34, Field.SYMBOL, 44, 33, 26, Field.NUMWORDS, 3, 56, 32, Field.ASK, 33, Field.BARCODE, 29, 2, 15, 14, 4, Field.DDEAUTO, 29, 14, 5, 31, Field.INCLUDEPICTURE, 76, 78, 24, 76, Field.FORMCHECKBOX, Field.MERGESEQ, 76, 78, 24, 76, Field.FORMCHECKBOX, Field.MERGESEQ, 76, 78, 24, 76, Field.SECTIONPAGES, 80, 14, 17, 29, 15, 42, 29, 25, Field.NUMCHARS, 1, 44, 23, 43, 16, 23, 15, 80, Field.SHAPE, Field.ADDRESSBLOCK, 11, Field.SHAPE, Field.ADDIN, Field.INCLUDEPICTURE};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A0i(Map<String, String> map) {
        String strA0A = A0A(87, 16, 106);
        if (map.containsKey(strA0A) && IK.A1R(this.A0B)) {
            try {
                JSONArray jSONArray = new JSONArray(map.get(strA0A));
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getString(i10));
                    String string = jSONArray2.getString(0);
                    String string2 = jSONArray2.getString(1);
                    String string3 = jSONArray2.getString(2);
                    String string4 = jSONArray2.getString(3);
                    if (string != null && string2 != null && string3 != null) {
                        RU ru = new RU(this.A09.A0m(), Long.parseLong(string), Long.parseLong(string2), Long.parseLong(string3));
                        ru.A05(Long.parseLong(string4));
                        arrayList.add(ru);
                    }
                }
                String strA04 = RT.A04(arrayList);
                HashMap map2 = new HashMap();
                map2.put(A0A(ShapeTypes.ACCENT_BORDER_CALLOUT_2, 6, 84), strA04);
                if (strA04 != null) {
                    this.A0C.A9U(this.A09.A0m(), map2);
                }
            } catch (Exception e4) {
                this.A0B.A07().A9C(A0A(274, 14, 27), 3600, new C04357t(e4));
            }
        }
        if (map.containsKey(strA0A)) {
            map.remove(strA0A);
        }
        this.A0C.A9B(this.A09.A0m(), new NA(map).A03(this.A05).A05());
    }

    static {
        A0D();
        A0M = new AtomicInteger();
        A0L = new AtomicInteger();
    }

    public OM(C1059Xc c1059Xc, AbstractC1124Zs abstractC1124Zs, InterfaceC0677Ia interfaceC0677Ia, int i10) {
        this.A0B = c1059Xc;
        this.A0C = interfaceC0677Ia;
        this.A09 = abstractC1124Zs;
        this.A08 = i10;
        this.A0F = new S1(this, c1059Xc);
        this.A0A = new C6M(this.A0B);
        this.A0D = new C0685Ii(abstractC1124Zs.A0m(), interfaceC0677Ia);
        this.A0E = new O9(abstractC1124Zs.A0L(), abstractC1124Zs.A0h().A0D().A08(), i10);
        this.A0H = OZ.A00(this.A0B, abstractC1124Zs.A0N(), this.A0A, this.A0D, this.A0E, A0H());
        this.A0G = new OX(this.A0B, this, interfaceC0677Ia, this.A0E, this.A0I, abstractC1124Zs.A0m());
    }

    public static AtomicInteger A0B() {
        return A0L;
    }

    private void A0C() {
        A0F(new OJ(A0A(288, 22, 101), new String[]{this.A0I, A0A(1, 6, 11)}));
        String assets = Base64.encodeToString(this.A0H.A05.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets2 = this.A0I;
        A0F(new OJ(A0A(310, 26, 60), new String[]{assets, assets2}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public synchronized void A0E() {
        if (this.A06) {
            while (!this.A0J.isEmpty()) {
                OJ ojPoll = this.A0J.poll();
                if (ojPoll != null) {
                    this.A0F.A05(String.format(Locale.US, ojPoll.A00, ojPoll.A02));
                    if (ojPoll.A01) {
                        this.A0D.A04(EnumC0684Ih.A0L, null);
                        this.A0B.A0E().A4y(ojPoll.A00);
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    private synchronized void A0F(OJ oj) {
        this.A0J.offer(oj);
        A0E();
    }

    private boolean A0H() {
        return !A0I();
    }

    private boolean A0I() {
        return IK.A2G(this.A0B, C0873Pu.A03());
    }

    public final C0685Ii A0K() {
        return this.A0D;
    }

    public final LD A0L() {
        return this.A01;
    }

    public final O9 A0M() {
        return this.A0E;
    }

    @Nullable
    public final OB A0N() {
        return this.A02;
    }

    public final S1 A0O() {
        return this.A0F;
    }

    public final void A0P() {
        A0F(new OJ(A0A(23, 26, 102), new String[]{this.A0I}));
    }

    public final void A0Q() {
        A0F(new OJ(A0A(49, 25, 3), new String[]{this.A0I}));
    }

    public final void A0R() {
        this.A07 = true;
    }

    public final void A0S() {
        this.A07 = false;
    }

    public final void A0T() {
        A0F(new OJ(A0A(ShapeTypes.CLOUD, 23, 21), new String[]{this.A0I}));
    }

    public final void A0U() {
        A0F(new OJ(A0A(ShapeTypes.ACTION_BUTTON_BEGINNING, 27, 62), new String[]{this.A0I}));
    }

    public final void A0V() {
        A0F(new OJ(A0A(195, 22, 46), new String[]{this.A0I}));
    }

    public final void A0W() {
        A0F(new OJ(A0A(404, 22, ShapeTypes.RIBBON), new String[]{this.A0I}));
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void A0X() {
        String str;
        if (Build.VERSION.SDK_INT > 16) {
            this.A0F.addJavascriptInterface(this.A0G, A0A(7, 16, 78));
        }
        this.A0D.A04(EnumC0684Ih.A0O, null);
        if (this.A08 == 3) {
            str = this.A0H.A00;
        } else {
            str = this.A0H.A01;
        }
        this.A0F.loadUrl(str);
        this.A00 = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            String url = A0A(372, 3, 81);
            jSONObject.put(url, str);
            jSONObject.put(A0A(103, 12, 53), ON.A00());
            jSONObject.put(A0A(362, 10, 79), A0M.getAndIncrement());
            jSONObject.put(A0A(74, 13, 65), A0L);
        } catch (JSONException unused) {
        }
        this.A0B.A0E().A54(jSONObject.toString());
        A0C();
    }

    public final void A0Y() {
        A0F(new OJ(A0A(144, 24, 73), new String[]{this.A0I}));
    }

    public final void A0Z(LD ld2) {
        this.A01 = ld2;
    }

    public final void A0a(@Nullable OB ob2) {
        this.A02 = ob2;
    }

    public final void A0b(OK ok) {
        this.A03 = ok;
    }

    public final void A0c(OL ol) {
        this.A04 = ol;
    }

    public final void A0d(S0 s10) {
        this.A0G.A0N(s10);
    }

    public final void A0e(@Nullable QA qa2) {
        this.A05 = qa2;
    }

    public final void A0f(String str) {
        A0F(new OJ(A0A(247, 27, 21), new String[]{this.A0I, str}));
    }

    public final void A0g(String str, String str2) {
        A0F(new OJ(A0A(217, 30, 37), new String[]{this.A0I, str, str2}));
    }

    public final void A0h(String str, JSONObject jSONObject) {
        A0F(new OJ(A0A(375, 29, 105), new String[]{this.A0I, str, jSONObject.toString()}, false));
    }

    public final void A0j(JSONObject jSONObject) {
        A0F(new OJ(A0A(336, 26, ShapeTypes.ACCENT_BORDER_CALLOUT_2), new String[]{Base64.encodeToString(jSONObject.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109)), this.A0I}));
    }

    public final boolean A0k() {
        return this.A0G.A0O();
    }

    public final boolean A0l() {
        return this.A07;
    }
}
