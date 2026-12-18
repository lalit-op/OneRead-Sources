package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.adreportingconfig.AdReportingReason;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2D {
    public static byte[] A01;
    public static String[] A02 = {"9okEwBsJnxm4XP2uMdCs1TTs0ipxbCrx", "KwR5WWC5sufK43WzM862skA54ooPALBv", "gy93sI55ZIYYvh5J8OUT9qm2p9", "dxYBmhUa98SUIpbIHX6MiqZ5bWUPty4B", "67xZp2aOxtSOd7RgrTL8HL2Ne7", "07dtCbgrw0W8dRsWClXlOnRD4KzojNVd", "fNc2y58JlCy0XZUWB5ryiRvO0DobwJiD", "gLrzPSgUGRY8V9c6gRfYWq9AMfEa3UYZ"};
    public static final String[] A03;
    public final C2J A00;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A01 = new byte[]{-90, -45, -25, -8, -15, -90, -25, -22, -90, -25, -7, -90, -11, -20, -20, -21, -12, -7, -17, -4, -21, -90, -11, -8, -90, -17, -12, -25, -10, -10, -8, -11, -10, -8, -17, -25, -6, -21, -69, -34, -102, -30, -29, -34, -34, -33, -24, -88, -86, -51, -119, -37, -50, -39, -40, -37, -35, -50, -51, -105, 33, Field.USERADDRESS, Field.FILESIZE, Field.TOA, -7, 78, 76, -7, 78, Field.FORMCHECKBOX, 61, Field.USERADDRESS, Field.MERGESEQ, 76, 77, 58, Field.FORMCHECKBOX, 61, -7, 80, Field.SECTION, 58, 77, -7, Field.SECTIONPAGES, 76, -7, Field.SECTION, 58, Field.TOA, Field.TOA, Field.USERADDRESS, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.FORMCHECKBOX, 64, 7, -7, 48, Field.SECTION, 82, -7, 61, Field.NOTEREF, Field.FORMCHECKBOX, 0, 77, -7, 82, Field.NOTEREF, 78, -7, 80, 58, Field.FORMCHECKBOX, 77, -7, 77, Field.NOTEREF, -7, 76, Field.USERADDRESS, Field.USERADDRESS, -7, 77, Field.SECTION, Field.SECTIONPAGES, 76, 24, -54, -25, -18, -14, -94, -9, -11, -94, -9, -16, -26, -25, -12, -11, -10, -29, -16, -26, -94, -7, -22, -29, -10, -94, -21, -11, -94, -22, -29, -14, -14, -25, -16, -21, -16, -23, -80, -94, -39, -22, -5, -94, -21, -11, -94, -10, -22, -21, -11, -94, -21, -16, -29, -14, -14, -12, -15, -14, -12, -21, -29, -10, -25, -63, -61, -28, -33, -32, -101, -68, -33, 8, Field.NUMCHARS, 41, Field.NUMCHARS, 34, 32, -37, Field.NUMCHARS, 31, -37, 43, Field.DDE, 32, 33, 32, Field.DDE, 32, 41, 30, 32, Field.DDEAUTO, -72, -39, -118, -46, -45, -50, -49, -118, -53, -50, -118, -39, -38, -34, -45, -39, -40, -35, 19, Field.AUTONUMOUT, -27, Field.IMPORT, 42, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.IMPORT, Field.SYMBOL, -27, Field.ASK, 41, -27, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.SYMBOL, Field.DDEAUTO, Field.AUTONUMOUT, Field.MACROBUTTON, 56, -37, -18, -7, -8, -5, -3, -87, -54, -19, -18, 0, 0, -69, 1, 0, 18, 0, 13, -69, -4, -1, 14, -69, 7, 4, 6, 0, -69, 15, 3, 4, 14, -56, -39, -22, -111, -46, -34, -111, -70, -111, -28, -42, -42, -38, -33, -40, -111, -27, -39, -38, -28, -80, 0, 22, Field.NUMCHARS, 25, -57, 26, Field.NUMCHARS, 9, 20, 16, 26, 26, 16, 22, 21, -57, 16, 26, -57, 21, 22, 30, -57, 9, 12, 16, 21, 14, -57, 25, 12, 29, 16, 12, 30, 12, 11, -43, -4, -2, -17, -14, -19, -15, -10, -3, -9, -15, -13, 1, -19, 3, 0, -9, -44, -39, -38, -35, -43, -29, -42, -33, -48, -39, -42, -46, -43, -38, -33, -40, Field.FILLIN, 44, Field.DDE, 48, Field.DATA, Field.AUTONUM, 41, Field.GOTOBUTTON, Field.QUOTE, Field.MACROBUTTON, Field.AUTONUMOUT, 56, Field.DDE, Field.MACROBUTTON, Field.GOTOBUTTON, Field.IMPORT, 20, 23, Field.NUMCHARS, 23, 33, 22, 19, 18, 13, 18, 19, 33, 17, 32, 23, 30, 34, 23, 29, Field.NUMCHARS, 25, Field.NUMCHARS, 33, Field.NUMCHARS, Field.ASK, Field.NUMWORDS, 24, 23, 18, Field.NUMWORDS, Field.NUMCHARS, 23, 24, 18, 20, 23, 33, 36, 41, 36, Field.DDEAUTO, Field.QUOTE, 32, 31, 26, Field.DDE, 32, 43, 42, Field.DDE, Field.GLOSSARY, 26, Field.NUMCHARS, 31, -36, -35, -40, -39, -45, -43, -40, Field.EQ, Field.GOTOBUTTON, Field.DDE, Field.DDEAUTO, Field.DATA, 42, Field.DDE, Field.DATA, Field.DDE, Field.DDEAUTO, 60, 44, 59, Field.GOTOBUTTON, Field.SYMBOL, 61, Field.GOTOBUTTON, 56, Field.IMPORT, Field.DATA, 41, 36, Field.PAGEREF, 31, 33, 36, 31, Field.ASK, Field.GLOSSARY, 44, 44, Field.GLOSSARY, Field.IMPORT, 31, Field.AUTONUMLGL, 48, 31, Field.DATA, Field.PAGEREF, 33, 36, 41, Field.DDEAUTO, Field.FILLIN, -26, -25, -30, -29, -35, -33, -30, -35, -19, -18, -14, -25, -19, -20, -15, Field.INCLUDETEXT, Field.SYMBOL, Field.MERGESEQ, 76, Field.IMPORT, 77, Field.NOTEREF, 60, Field.SYMBOL, 76, 61, 60, Field.IMPORT, 76, Field.SECTION, Field.FILESIZE, 61, Field.MERGESEQ, 76, Field.SYMBOL, Field.FILESIZE, Field.NOTEREF, -28, -40, -27, -40, -34, -36, -42, -40, -37, -42, -25, -23, -36, -35, -36, -23, -36, -27, -38, -36, -22, 61, Field.EQ, Field.USERADDRESS, Field.EQ, Field.IMPORT, Field.AUTONUMLGL, Field.GLOSSARY, Field.EQ, Field.AUTONUMOUT, Field.GLOSSARY, 64, Field.SECTIONPAGES, Field.AUTONUMLGL, Field.AUTONUM, Field.AUTONUMLGL, Field.SECTIONPAGES, Field.AUTONUMLGL, Field.USERADDRESS, Field.MACROBUTTON, Field.AUTONUMLGL, Field.INCLUDEPICTURE, Field.GLOSSARY, Field.FILESIZE, Field.SECTIONPAGES, Field.SYMBOL, -11, -4, -13, -13, -16, -15, -11, -22, -16, -17, -32, -11, -26, -7, -11, 74, Field.MERGESEQ, Field.AUTOTEXT, Field.INCLUDETEXT, 74, Field.TOA, 58, Field.ADDIN, 60, Field.FORMCHECKBOX, 80, 64, Field.AUTONUMLGL, Field.DATA, Field.MACROBUTTON, Field.GOTOBUTTON, Field.AUTONUMLGL, Field.IMPORT, 34, 36, Field.FILLIN, -38, -51, -40, -41, -38, -36, -57, -55, -52, -57, -52, -51, -37, -53, -38, -47, -40, -36, -47, -41, -42, 22, 9, 20, 19, 22, 24, 3, 5, 8, 3, 10, 19, 16, 16, 19, Field.NUMWORDS, 3, 25, 20, 3, 12, 9, 5, 8, 13, 18, 11, 7, -6, 5, 4, 7, 9, -12, -10, -7, -12, 4, 5, 9, -2, 4, 3, 8, -41, -54, -43, -44, -41, -39, -50, -45, -52, Field.MERGESEQ, 60, 77, Field.MACROBUTTON, Field.AUTONUMLGL, Field.SECTION, Field.MACROBUTTON, 61, Field.MACROBUTTON, Field.FORMCHECKBOX, Field.SYMBOL, Field.SYMBOL, 61, Field.SECTIONPAGES, 59, Field.MACROBUTTON, Field.NOTEREF, 60, 61, Field.FORMCHECKBOX};
    }

    static {
        A06();
        A03 = new String[]{A02(452, 7, 20), A02(459, 19, 105), A02(478, 25, 96), A02(503, 15, 30), A02(613, 9, 99), A02(622, 21, 8), A02(643, 27, 68), A02(670, 17, 53), A02(540, 21, 23), A02(418, 16, 83), A02(434, 18, 91), A02(398, 20, 78), A02(696, 20, ShapeTypes.ACCENT_BORDER_CALLOUT_3), A02(352, 14, 46), A02(561, 25, ShapeTypes.BORDER_CALLOUT_2)};
    }

    public C2D(C2J c2j) {
        this.A00 = c2j;
    }

    private String A00() {
        return A03(A02(478, 25, 96), A02(60, 69, ShapeTypes.CLOUD));
    }

    private String A01() {
        return A03(A02(643, 27, 68), A02(129, 64, 34));
    }

    private String A03(String str, String str2) {
        String strA7o = this.A00.A7o(str, str2);
        if (strA7o == null) {
            return str2;
        }
        String value = A02(586, 4, 39);
        return strA7o.equals(value) ? str2 : strA7o;
    }

    public static List<C2H> A04(String str) throws JSONException {
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(A02(586, 4, 39))) {
            return new ArrayList();
        }
        JSONArray jSONArray = new JSONArray(str);
        List<AdReportingReason> children = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
            C2H c2h = new C2H(jSONObject.getInt(A02(601, 12, ShapeTypes.RIBBON_2)), jSONObject.getString(A02(590, 11, 33)), jSONObject.optString(A02(366, 16, 17)));
            Iterator<C2H> it = A04(jSONObject.optString(A02(382, 16, 100))).iterator();
            while (it.hasNext()) {
                c2h.A06(it.next());
            }
            children.add(c2h);
            if (A02[0].charAt(8) == 'D') {
                throw new RuntimeException();
            }
            A02[1] = "UoOnH9Hv65m0hYQCpY1Dh";
        }
        return children;
    }

    @Nullable
    public static Map<String, String> A05(@Nullable String str) {
        if (str == null || str.isEmpty() || str.equals(A02(350, 2, 65))) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (String str2 : A03) {
                if (!jSONObject.has(str2)) {
                    return null;
                }
                map.put(str2, jSONObject.getString(str2));
            }
            if (A04(jSONObject.getString(A02(670, 17, 53))).size() == 0) {
                A08(C04347s.A27, new C04357t(A02(UnknownRecord.PHONETICPR_00EF, 20, 101)));
                return null;
            }
            if (A04(jSONObject.getString(A02(503, 15, 30))).size() == 0) {
                A08(C04347s.A24, new C04357t(A02(221, 18, 10)));
                return null;
            }
            return map;
        } catch (JSONException e4) {
            A08(C04347s.A26, new C04357t(e4));
            return null;
        }
    }

    private final void A07() {
        C2I c2iA5A = this.A00.A5A();
        c2iA5A.ADj(A02(518, 22, ShapeTypes.CLOUD_CALLOUT), 0L);
        c2iA5A.A3O();
    }

    public static void A08(int i10, C04357t c04357t) {
        C1058Xb sdkContext = C7M.A00();
        if (sdkContext != null) {
            sdkContext.A07().A9C(A02(687, 9, 5), i10, c04357t);
        }
    }

    public final long A09() {
        return this.A00.A71(A02(518, 22, ShapeTypes.CLOUD_CALLOUT), 0L);
    }

    public final C2H A0A() {
        C2H c2h = new C2H(A00());
        try {
            for (C2H hideAdParent : A04(A03(A02(503, 15, 30), A02(0, 0, 94)))) {
                c2h.A06(hideAdParent);
            }
        } catch (JSONException e4) {
            A07();
            A08(C04347s.A25, new C04357t(e4));
        }
        return c2h;
    }

    public final C2H A0B() {
        C2H c2h = new C2H(A01());
        try {
            for (C2H reportAdParent : A04(A03(A02(670, 17, 53), A02(0, 0, 94)))) {
                c2h.A06(reportAdParent);
            }
        } catch (JSONException e4) {
            A07();
            A08(C04347s.A28, new C04357t(e4));
        }
        return c2h;
    }

    public final String A0C() {
        return A03(A02(352, 14, 46), A02(0, 0, 94));
    }

    public final String A0D() {
        return A03(A02(398, 20, 78), A02(312, 38, 71));
    }

    public final String A0E() {
        return A03(A02(418, 16, 83), A02(38, 10, 26));
    }

    public final String A0F() {
        return A03(A02(434, 18, 91), A02(48, 12, 9));
    }

    public final String A0G() {
        return A03(A02(459, 19, 105), A02(268, 23, 59));
    }

    public final String A0H() {
        return A03(A02(452, 7, 20), A02(193, 7, 27));
    }

    public final String A0I() {
        return A03(A02(561, 25, ShapeTypes.BORDER_CALLOUT_2), A02(0, 0, 94));
    }

    public final String A0J() {
        return A03(A02(540, 21, 23), A02(200, 21, 91));
    }

    public final String A0K() {
        return A03(A02(622, 21, 8), A02(0, 38, 38));
    }

    public final String A0L() {
        return A03(A02(613, 9, 99), A02(259, 9, 41));
    }

    public final String A0M() {
        return A03(A02(696, 20, ShapeTypes.ACCENT_BORDER_CALLOUT_3), A02(291, 21, 17));
    }

    public final void A0N(@Nullable String str) {
        Map<String, String> mapA05 = A05(str);
        if (mapA05 == null || mapA05.size() != A03.length) {
            return;
        }
        C2I c2iA5A = this.A00.A5A();
        for (String str2 : A03) {
            c2iA5A.ADk(str2, mapA05.get(str2));
        }
        c2iA5A.ADj(A02(518, 22, ShapeTypes.CLOUD_CALLOUT), System.currentTimeMillis());
        c2iA5A.A3O();
    }

    public final boolean A0O(Context context, boolean z10) {
        return (z10 || IK.A1y(context)) && ((A09() > 0L ? 1 : (A09() == 0L ? 0 : -1)) > 0);
    }
}
