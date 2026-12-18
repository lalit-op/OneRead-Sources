package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"HardcodedIPAddressUse"})
public abstract class AbstractC1106Za implements Jc {
    public static byte[] A0D;
    public static String[] A0E = {"4yJhIog9RzpC9w4XHjq79o6hmz2pMXrt", "bLneqHgNlbzxjE", "P7gevZ65hMGDm5VmgpkLcWEi46YxYduR", "Pajg2XTKXpS0pN0AoGLcPnQoa2IWF6Z7", "YyJRdl3XxpBTstTmsw", "OvgbPt0JG7dlaj99kqPbJKVmb9CPKTVr", "21VbiQWRKHmC0d4xB3zoTsbqXtN2ZOxw", "Q3Y9mBD7X4l0uaedlY7FP5X0xCsXbtIX"};
    public static final Handler A0F;
    public static final C02650s A0G = null;

    @SuppressLint({"StaticFieldLeak"})
    public static final C0705Jd A0H = null;
    public static final String A0I;

    @Nullable
    public InterfaceC02600n A00;

    @Nullable
    public InterfaceC02600n A01;

    @Nullable
    public C8A A04;

    @Nullable
    public C0703Ja A05;

    @Nullable
    public AbstractC02610o A06;
    public final C02881p A07;
    public final InterfaceC0677Ia A08;
    public final C02650s A09;
    public final C0705Jd A0A;
    public final C1059Xc A0B;
    public volatile boolean A0C;
    public long A03 = -1;

    @Nullable
    public String A02 = null;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{Field.MERGESEQ, 110, 107, 122, 126, 111, 120, 42, 110, 101, 111, 121, 42, 100, 101, 126, 42, 111, 114, 99, 121, 126, 78, 107, 110, 127, 123, 106, 125, Field.GLOSSARY, 102, 124, Field.GLOSSARY, 97, 122, 99, 99, Field.GLOSSARY, Field.FILLIN, 108, 103, 110, 102, 97, Field.GLOSSARY, 97, 96, 123, Field.GLOSSARY, 99, 96, 110, 107, 106, 107, Field.ASK, Field.SYMBOL, Field.NUMCHARS, 25, 8, 12, 29, 10, Field.HYPERLINK, 17, 11, Field.HYPERLINK, 22, 13, 20, 20, Field.HYPERLINK, 80, Field.NUMWORDS, 16, 25, 17, 22, 29, Field.NUMCHARS, Field.ADDIN, Field.DDE, 8, 13, Field.NUMCHARS, 24, 9, 30, 76, 5, 31, 76, 2, 25, 0, 0, 76, Field.INCLUDETEXT, 2, 3, 76, 15, 4, 13, 5, 2, Field.FILESIZE, 78, 107, 110, 127, 123, 106, 125, Field.GLOSSARY, 102, 124, Field.GLOSSARY, 97, 122, 99, 99, Field.GLOSSARY, 96, 97, Field.GLOSSARY, 124, 123, 110, 125, 123, 78, 107, 5, 36, 107, Field.ASK, 36, Field.SYMBOL, Field.DDEAUTO, 107, 42, Field.GLOSSARY, 107, Field.DATA, 42, Field.PAGEREF, Field.GLOSSARY, 34, Field.GLOSSARY, 42, Field.BARCODE, Field.DDEAUTO, 56, 101, 122, Field.SHAPE, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 74, 13, 76, Field.TOA, 76, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, Field.NOTEREF, Field.SHAPE, 13, Field.AUTOTEXTLIST, Field.ADVANCE, Field.ADDRESSBLOCK, Field.NOTEREF, 3, Field.DDEAUTO, 43, 111, Field.DDEAUTO, Field.QUOTE, 61, 42, Field.DDEAUTO, 43, Field.AUTONUM, 111, 60, 59, Field.DDEAUTO, 61, 59, 42, 43, Field.GREETINGLINE, Field.HTMLCONTROL, 76, Field.AUTONUMOUT, Field.PAGEREF, 60, 26, 17, 24, 16, 23, Field.ASK, 9, 24, 11, 24, 20, 10, 76, Field.HTMLCONTROL, 74, Field.AUTOTEXT, Field.LISTNUM, Field.AUTOTEXT, 97, 76, Field.INCLUDETEXT, Field.MERGESEQ, 77, Field.LISTNUM, 14, Field.FORMCHECKBOX, Field.ADDRESSBLOCK, 14, 64, Field.HTMLCONTROL, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.ASK, Field.DDE, 32, Field.EQ, 58, Field.MACROBUTTON, Field.IMPORT, Field.ASK, Field.FILLIN, Field.NUMCHARS, 42, Field.FILLIN, 122, 113, 105, 118, 109, 112, 113, 114, 122, 113, 107, Field.BARCODE, 118, 108, Field.BARCODE, 122, 114, 111, 107, 102, Field.ASK, Field.GOTOBUTTON, Field.PAGEREF, Field.EQ, Field.AUTONUMLGL, Field.PAGEREF, Field.DDEAUTO, Field.QUOTE, Field.SYMBOL, 31, Field.QUOTE, 33, 48, 48, 41, Field.DDEAUTO, Field.FILLIN, Field.NUMCHARS, Field.NUMWORDS, 3, 20, 25, Field.NUMCHARS, 17, Field.DOCPROPERTY, 5, 25, 20, 22, 16, 24, 16, Field.NUMWORDS, 1, Field.DOCPROPERTY, Field.NUMCHARS, Field.NUMWORDS, Field.DOCPROPERTY, 7, 16, 6, 5, 26, Field.NUMWORDS, 6, 16, 10, 9, 7, 2, Field.SYMBOL, 18, 15, 11, 3, Field.SYMBOL, 11, 21, 44, 59, Field.GLOSSARY, 43, 59, Field.DDE, 42, 1, Field.IMPORT, 58};
    }

    public abstract void A0L();

    public abstract void A0N(InterfaceC02600n interfaceC02600n, C8A c8a, AnonymousClass88 anonymousClass88, C02891q c02891q);

    static {
        A07();
        LN.A02();
        A0I = AbstractC1106Za.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC1106Za(C1059Xc c1059Xc, C02881p c02881p) {
        this.A0B = c1059Xc;
        this.A07 = c02881p;
        C0705Jd c0705Jd = A0H;
        if (c0705Jd != null) {
            this.A0A = c0705Jd;
        } else {
            this.A0A = new C0705Jd(this.A0B);
        }
        this.A0A.A0P(this);
        C02650s c02650s = A0G;
        if (c02650s != null) {
            this.A09 = c02650s;
        } else {
            this.A09 = new C02650s();
        }
        DynamicLoaderFactory.makeLoader(this.A0B).getInitApi().onAdLoadInvoked(this.A0B);
        this.A08 = c1059Xc.A09();
        this.A0B.A0E().A4a();
    }

    @SuppressLint({"CatchGeneralException"})
    private void A08(C0959Tc c0959Tc) {
        C8A placement = c0959Tc.A00();
        if (placement == null || placement.A05() == null) {
            String strA06 = A06(279, 29, ShapeTypes.ELLIPSE_RIBBON_2);
            JA error = new JA(AdErrorType.NO_AD_PLACEMENT, strA06);
            this.A0B.A0E().A4c(error.A03().getErrorCode(), strA06);
            AbstractC02610o abstractC02610o = this.A06;
            if (abstractC02610o != null) {
                abstractC02610o.A0G(error);
                return;
            }
            return;
        }
        this.A04 = placement;
        this.A00 = null;
        C8A c8a = this.A04;
        JSONObject jSONObjectA09 = c8a.A09();
        String strA07 = A06(195, 3, 93);
        if (jSONObjectA09 == null) {
            AnonymousClass88 anonymousClass88A04 = c8a.A04();
            if (!A0C(c8a, anonymousClass88A04)) {
                return;
            }
            if (this.A00 == null) {
                this.A0B.A07().A9C(strA07, C04347s.A0a, new C04357t(A06(81, 26, 100), anonymousClass88A04.A02()));
                AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            C02891q loadConfig = new C02891q(anonymousClass88A04.A04(), c8a.A05(), this.A07.A09, c8a.A05().A0C());
            A0N(this.A00, c8a, anonymousClass88A04, loadConfig);
            return;
        }
        ArrayList arrayList = new ArrayList();
        AnonymousClass88 anonymousClass88A05 = c8a.A04();
        do {
            if (arrayList.isEmpty()) {
                if (A0C(c8a, anonymousClass88A05)) {
                    arrayList.add(anonymousClass88A05);
                } else {
                    return;
                }
            } else if (A0B(anonymousClass88A05)) {
                arrayList.add(anonymousClass88A05);
            }
            anonymousClass88A05 = c8a.A04();
        } while (anonymousClass88A05 != null);
        if (this.A00 == null) {
            this.A0B.A07().A9C(strA07, C04347s.A0a, new C04357t(A06(56, 25, ShapeTypes.BORDER_CALLOUT_2), ((AnonymousClass88) arrayList.get(0)).A02()));
            AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
            return;
        }
        boolean z10 = false;
        try {
            if (arrayList.size() > 1 && this.A00.AFX()) {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((AnonymousClass88) it.next()).A04());
                }
                jSONObject.put(A06(192, 3, 55), jSONArray);
                jSONObject.put(A06(198, 12, ShapeTypes.BORDER_CALLOUT_3), c8a.A09());
                C02891q loadConfig2 = new C02891q(jSONObject, c8a.A05(), this.A07.A09, c8a.A05().A0C());
                A0N(this.A00, c8a, anonymousClass88A05, loadConfig2);
                z10 = true;
            }
        } catch (Exception unused) {
            z10 = false;
        }
        if (!z10) {
            if (arrayList.isEmpty()) {
                JA jaA01 = JA.A01(AdErrorType.NO_FILL, A06(0, 0, 73));
                this.A0B.A0E().A4c(jaA01.A03().getErrorCode(), A06(ShapeTypes.FLOW_CHART_DECISION, 22, 67));
                AbstractC02610o abstractC02610o2 = this.A06;
                if (abstractC02610o2 != null) {
                    abstractC02610o2.A0G(jaA01);
                    return;
                }
                return;
            }
            InterfaceC02600n interfaceC02600n = this.A00;
            String[] strArr = A0E;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[0] = "F2ixlBYVHNYJB4bAHADqJrSynawwg1yM";
            strArr2[5] = "djkwyiiWLTaQwWMcVWQWfq0o8Ww2Jgo9";
            if (interfaceC02600n == null) {
                this.A0B.A07().A9C(strA07, C04347s.A0a, new C04357t(A06(22, 34, 7), ((AnonymousClass88) arrayList.get(0)).A02()));
                AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            AnonymousClass88 anonymousClass88 = (AnonymousClass88) arrayList.get(0);
            A0N(this.A00, c8a, anonymousClass88, new C02891q(anonymousClass88.A04(), c8a.A05(), this.A07.A09, c8a.A05().A0C()));
        }
    }

    private final void A09(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        this.A0B.A0E().A4d(str != null);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 17) {
            AAv(new JA(AdErrorType.API_NOT_SUPPORTED, A06(0, 0, 73)));
            return;
        }
        try {
            this.A05 = this.A07.A01(this.A0B, new JK(this.A0B, str, this.A07.A09, this.A07.A08), adExperienceType);
            if (A0E[6].charAt(21) == '6') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[4] = "3q2wB1pMY3UXfOrLgu";
            strArr[1] = "CsXqAZILgfX2KA";
            this.A0A.A0O(this.A05);
        } catch (JB e4) {
            AAv(JA.A02(e4));
        }
    }

    private void A0A(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A06(230, 12, 75));
            C02670u.A01(this.A0B).A0O(jSONObject);
        }
    }

    private boolean A0B(AnonymousClass88 anonymousClass88) {
        return (anonymousClass88 == null || anonymousClass88.A04() == null) ? false : true;
    }

    private boolean A0C(C8A c8a, AnonymousClass88 anonymousClass88) {
        String strA06 = A06(0, 0, 73);
        if (anonymousClass88 == null) {
            JA jaA01 = JA.A01(AdErrorType.NO_FILL, strA06);
            this.A0B.A0E().A4c(jaA01.A03().getErrorCode(), A06(ShapeTypes.FLOW_CHART_DECISION, 22, 67));
            AbstractC02610o abstractC02610o = this.A06;
            if (abstractC02610o != null) {
                abstractC02610o.A0G(jaA01);
            }
            return false;
        }
        String strA02 = anonymousClass88.A02();
        InterfaceC02600n interfaceC02600nA00 = this.A09.A00(this.A0B, c8a.A05().A0D());
        if (interfaceC02600nA00 == null) {
            this.A0B.A07().A9C(A06(195, 3, 93), C04347s.A0a, new C04357t(A06(0, 22, 2), strA02));
            AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
            return false;
        }
        if (this.A07.A00() != interfaceC02600nA00.A7L()) {
            JA jaA02 = JA.A01(AdErrorType.INTERNAL_ERROR, strA06);
            this.A0B.A0E().A4c(jaA02.A03().getErrorCode(), A06(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 19, 37));
            AbstractC02610o abstractC02610o2 = this.A06;
            if (abstractC02610o2 != null) {
                abstractC02610o2.A0G(jaA02);
            }
            return false;
        }
        this.A00 = interfaceC02600nA00;
        String[] strArr = A0E;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[0] = "MKxF4EMWgzzLH5X7HNcHVA2i4zdAiZz9";
        strArr2[5] = "4tfdEW2uI31voJBW941pIR5b1aNGKiQe";
        JSONObject jSONObjectA04 = anonymousClass88.A04();
        if (jSONObjectA04 != null) {
            String strOptString = jSONObjectA04.optString(A06(320, 10, 86));
            this.A0B.A0E().AF7(strOptString);
            this.A0B.A0C(strOptString);
            C1058Xb c1058XbA00 = C7M.A00();
            if (c1058XbA00 != null) {
                c1058XbA00.A0C(strOptString);
            }
            JSONObject dataObject = jSONObjectA04.optJSONObject(A06(262, 17, 72));
            A0A(dataObject);
            if (this.A05 == null) {
                String strA07 = A06(242, 20, 23);
                JA jaA03 = JA.A01(AdErrorType.UNKNOWN_ERROR, strA07);
                this.A0B.A0E().A4c(jaA03.A03().getErrorCode(), strA07);
                AbstractC02610o abstractC02610o3 = this.A06;
                if (abstractC02610o3 != null) {
                    abstractC02610o3.A0G(jaA03);
                }
                return false;
            }
            return true;
        }
        String strA08 = A06(212, 18, 38);
        JA jaA04 = JA.A01(AdErrorType.UNKNOWN_ERROR, strA08);
        this.A0B.A0E().A4c(jaA04.A03().getErrorCode(), strA08);
        AbstractC02610o abstractC02610o4 = this.A06;
        if (abstractC02610o4 != null) {
            abstractC02610o4.A0G(jaA04);
        }
        return false;
    }

    public final long A0D() {
        C8A c8a = this.A04;
        if (c8a != null) {
            return c8a.A03();
        }
        return -1L;
    }

    public final Handler A0E() {
        return A0F;
    }

    public C1B A0F() {
        return ((AbstractC1128Zw) this.A01).A0H();
    }

    @Nullable
    public final C8B A0G() {
        C8A c8a = this.A04;
        if (c8a == null) {
            return null;
        }
        return c8a.A05();
    }

    public final void A0H() {
        String strA6B;
        this.A0B.A0E().A2f(LC.A01(this.A03));
        InterfaceC02600n interfaceC02600n = this.A01;
        if (interfaceC02600n == null || (strA6B = interfaceC02600n.A6B()) == null) {
            return;
        }
        HashMap map = new HashMap();
        String strA04 = LC.A04(this.A03);
        String clientToken = A06(308, 12, 110);
        map.put(clientToken, strA04);
        new C0685Ii(strA6B, this.A08).A04(EnumC0684Ih.A08, map);
    }

    public final void A0I() {
        InterfaceC02600n interfaceC02600n = this.A01;
        String strA06 = A06(195, 3, 93);
        if (interfaceC02600n == null) {
            String strA07 = A06(107, 26, 7);
            this.A0B.A07().A9C(strA06, C04347s.A0Q, new C04357t(strA07));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0E().A4c(adErrorType.getErrorCode(), strA07);
            AbstractC02610o abstractC02610o = this.A06;
            if (abstractC02610o != null) {
                String errorMessage = adErrorType.getDefaultErrorMessage();
                abstractC02610o.A0G(JA.A01(adErrorType, errorMessage));
            }
            this.A0B.A0E().A4f();
            return;
        }
        if (this.A0C) {
            String strA08 = A06(ShapeTypes.GEAR_9, 18, 71);
            this.A0B.A07().A9C(strA06, C04347s.A0M, new C04357t(strA08));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0E().A4c(adErrorType2.getErrorCode(), strA08);
            AbstractC02610o abstractC02610o2 = this.A06;
            if (abstractC02610o2 != null) {
                String errorMessage2 = adErrorType2.getDefaultErrorMessage();
                abstractC02610o2.A0G(JA.A01(adErrorType2, errorMessage2));
            }
            this.A0B.A0E().A4e();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A6B())) {
            this.A08.A9W(this.A01.A6B());
        }
        this.A0B.A0E().A4g();
        this.A0C = true;
        A0L();
    }

    public final void A0J() {
        A0T(false);
    }

    public final void A0K() {
        if (this.A02 != null) {
            C02670u.A01(this.A0B).A0N(this.A02);
        }
    }

    public final void A0M(@Nullable InterfaceC02600n interfaceC02600n) {
        if (interfaceC02600n != null) {
            interfaceC02600n.onDestroy();
        }
    }

    public final void A0O(AbstractC02610o abstractC02610o) {
        this.A06 = abstractC02610o;
    }

    public final void A0P(C02891q c02891q) {
        this.A0B.A0E().A4Z();
        String clientToken = c02891q.A03().optString(A06(210, 2, 39));
        if (!TextUtils.isEmpty(clientToken)) {
            C0685Ii funnelLoggingHandler = new C0685Ii(clientToken, this.A08);
            funnelLoggingHandler.A04(EnumC0684Ih.A04, null);
        }
    }

    public void A0Q(@Nullable String str) {
        A09(str, null);
    }

    public final void A0R(@Nullable String str) {
        A0Q(str);
    }

    public final void A0S(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        A09(str, adExperienceType);
    }

    public void A0T(boolean z10) {
        if (!z10 && !this.A0C) {
            return;
        }
        this.A0B.A0E().A4h();
        A0M(this.A01);
        this.A0C = false;
    }

    public final boolean A0U() {
        C8A c8a = this.A04;
        return c8a == null || c8a.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final synchronized void AAv(JA ja2) {
        A0E().post(new C1107Zb(this, ja2));
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    @SuppressLint({"CatchGeneralException"})
    public final synchronized void ACh(C0959Tc c0959Tc) {
        try {
            A08(c0959Tc);
        } catch (Exception e4) {
            this.A0B.A07().A9C(A06(195, 3, 93), C04347s.A0T, new C04357t(e4));
        }
    }
}
