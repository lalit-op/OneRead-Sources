package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0641Go implements InterfaceC0884Qf {
    public static byte[] A05;
    public static String[] A06 = {"yJwczGSbba5UrkwzZOW60Je1LUoZxQIl", "oZp", "SLRT1bjVboXCxkvYGWPu27FVIHxKKecJ", "WHpvXVjPup", "", "gRWAa43vtpEz38T6Kt4HiTmitjJp6SmI", "", "QpBNbg2dQWhW"};

    @Nullable
    public JSONObject A00;

    @Nullable
    public JSONObject A01;
    public final EnumC0885Qg A03;
    public final List<InterfaceC0886Qh> A04 = new ArrayList();
    public boolean A02 = false;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        if (A06[7].length() != 12) {
            throw new RuntimeException();
        }
        A06[3] = "GbTE4j9vTw";
        A05 = new byte[]{58, 13, 22, Field.NUMCHARS, 20, 29, Field.HYPERLINK, Field.ADDRESSBLOCK, 11, Field.HYPERLINK, Field.NUMCHARS, 25, 12, 25, Field.HYPERLINK, 13, 8, Field.NUMCHARS, 25, 12, 29, Field.SECTIONPAGES, 114, 82, 82, Field.HYPERLINK, Field.NUMCHARS, 25, 12, 25, Field.HYPERLINK, 82, 82, 114, Field.ADDRESSBLOCK, 11, 114, 82, 82, Field.HYPERLINK, 30, 17, 22, 31, 29, 10, 8, 10, 17, 22, 12, Field.HYPERLINK, 82, 82, 114, Field.ADDRESSBLOCK, 11, Field.AUTOTEXTLIST, 110, 117, 127, 119, 126, 59, 115, 122, 104, 59, 117, 116, 59, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 32, 23, 12, 6, 14, 7, Field.SECTIONPAGES, 11, 17, Field.SECTIONPAGES, 12, 13, 22, Field.SECTIONPAGES, 16, 7, 3, 6, Field.NUMWORDS, 43, Field.DDEAUTO, 59, Field.DDEAUTO, 111, 114, 114, 111, 33, 58, Field.QUOTE, Field.QUOTE, 107, 100, 99, 106, 104, 127, 125, 127, 100, 99, 121, Field.DDE, 44, 48, Field.DDE, 99, 120, 97, 97, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 59, Field.ASK, Field.ASK, 59, 117, 110, 119, 119, 77, 86, Field.AUTOTEXT, Field.AUTOTEXT};
    }

    static {
        A03();
    }

    public C0641Go(EnumC0885Qg enumC0885Qg) {
        this.A03 = enumC0885Qg;
    }

    private boolean A04(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return false;
        }
        if (jSONObject == null || jSONObject2 == null) {
            return true;
        }
        boolean zA02 = C0883Qe.A02(jSONObject, jSONObject2);
        String[] strArr = A06;
        if (strArr[0].charAt(8) != strArr[2].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[4] = "";
        strArr2[6] = "";
        return true ^ zA02;
    }

    public final synchronized boolean A05(JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        try {
            if (jSONObject != null) {
                if (jSONObject2 == null && this.A03.A04()) {
                    throw new IllegalArgumentException(A02(ShapeTypes.FLOW_CHART_PROCESS, 19, 0));
                }
                if (jSONObject2 == null || this.A03.A04()) {
                    if (!A04(this.A01, jSONObject2) && !A04(this.A00, jSONObject)) {
                        return false;
                    }
                    this.A00 = jSONObject;
                    this.A01 = jSONObject2;
                    this.A02 = true;
                    Iterator<InterfaceC0886Qh> it = this.A04.iterator();
                    while (it.hasNext()) {
                        it.next().A3v();
                    }
                    try {
                        Locale locale = Locale.US;
                        String strA02 = A02(0, 57, 99);
                        Object[] objArr = new Object[3];
                        objArr[0] = this.A03;
                        objArr[1] = this.A00 == null ? A02(ShapeTypes.FLOW_CHART_MERGE, 4, 56) : this.A00.toString(2);
                        objArr[2] = this.A01 == null ? A02(ShapeTypes.FLOW_CHART_MERGE, 4, 56) : this.A01.toString(2);
                        String.format(locale, strA02, objArr);
                    } catch (JSONException unused) {
                    }
                    return true;
                }
                throw new IllegalArgumentException(A02(ShapeTypes.BORDER_CALLOUT_3, 19, 22));
            }
            throw new IllegalArgumentException(A02(101, 12, 84));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0884Qf
    public final synchronized void A3G(InterfaceC0886Qh interfaceC0886Qh) {
        this.A04.add(interfaceC0886Qh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0884Qf
    public final synchronized JSONObject A6P() {
        if (this.A00 != null) {
        } else {
            throw new IllegalStateException(A02(82, 19, ShapeTypes.CLOUD));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0884Qf
    public final synchronized JSONObject A6n() {
        if (this.A03.A04()) {
            if (this.A01 != null) {
            } else {
                throw new IllegalStateException(A02(82, 19, ShapeTypes.CLOUD));
            }
        } else {
            throw new IllegalStateException(A02(57, 25, 0));
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0884Qf
    public final EnumC0885Qg A6s() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0884Qf
    public final synchronized boolean A8r() {
        return this.A02;
    }
}
