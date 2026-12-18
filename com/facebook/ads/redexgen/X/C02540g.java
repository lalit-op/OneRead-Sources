package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02540g {
    public static byte[] A00;
    public static final String A01;

    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Nullable
    public static AbstractC02530f A01(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, @Nullable Uri uri, Map<String, String> map, boolean z10, boolean z11) {
        C02590m c02590mA00;
        byte b10;
        int iHashCode;
        if (uri == null || uri.getAuthority() == null) {
            return null;
        }
        String authority = uri.getAuthority();
        String queryParameter = uri.getQueryParameter(A02(91, 9, 100));
        String queryParameter2 = uri.getQueryParameter(A02(45, 4, 86));
        if (queryParameter2 != null && !TextUtils.isEmpty(queryParameter2)) {
            try {
                JSONObject jSONObject = new JSONObject(queryParameter2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObject.getString(next));
                    } catch (JSONException e4) {
                        e = e4;
                        c1059Xc.A07().A9C(A02(64, 7, 51), C04347s.A22, new C04357t(e));
                        Log.w(A01, A02(0, 45, 27), e);
                        c02590mA00 = C02590m.A00(interfaceC0677Ia, ActivityUtils.A00());
                        b10 = -1;
                        iHashCode = authority.hashCode();
                        if (iHashCode != -1458789996) {
                            if (iHashCode != 109770977) {
                                if (iHashCode == 1546100943) {
                                    b10 = 1;
                                }
                            } else if (authority.equals(A02(82, 5, ShapeTypes.WEDGE_RECT_CALLOUT))) {
                                b10 = 0;
                            }
                        } else if (authority.equals(A02(71, 11, 74))) {
                            b10 = 2;
                        }
                        if (b10 != 0) {
                            if (queryParameter != null) {
                                return null;
                            }
                            return new FE(c1059Xc, interfaceC0677Ia, str, uri, map, c02590mA00, z10);
                        }
                        if (b10 != 1) {
                            return b10 != 2 ? new C1152aK(c1059Xc, interfaceC0677Ia, str, uri) : new C1153aL(c1059Xc, interfaceC0677Ia, str, uri, map);
                        }
                        if (A02(87, 4, ShapeTypes.RIBBON).equals(uri.getQueryParameter(A02(49, 6, 28)))) {
                            return new FB(c1059Xc, interfaceC0677Ia, str, uri, map, c02590mA00, z10);
                        }
                        return z11 ? new FD(c1059Xc, interfaceC0677Ia, str, uri, map) : new FC(c1059Xc, interfaceC0677Ia, str, uri, map, c02590mA00, z10);
                    }
                }
            } catch (JSONException e10) {
                e = e10;
            }
        }
        c02590mA00 = C02590m.A00(interfaceC0677Ia, ActivityUtils.A00());
        b10 = -1;
        iHashCode = authority.hashCode();
        if (iHashCode != -1458789996) {
            if (iHashCode != 109770977) {
                if (iHashCode == 1546100943 && authority.equals(A02(55, 9, 15))) {
                    b10 = 1;
                }
            } else if (authority.equals(A02(82, 5, ShapeTypes.WEDGE_RECT_CALLOUT))) {
                b10 = 0;
            }
        } else if (authority.equals(A02(71, 11, 74))) {
            b10 = 2;
        }
        if (b10 != 0) {
            if (queryParameter != null) {
                return null;
            }
            return new FE(c1059Xc, interfaceC0677Ia, str, uri, map, c02590mA00, z10);
        }
        if (b10 != 1) {
            if (b10 != 2) {
            }
        }
        if (A02(87, 4, ShapeTypes.RIBBON).equals(uri.getQueryParameter(A02(49, 6, 28)))) {
            return new FB(c1059Xc, interfaceC0677Ia, str, uri, map, c02590mA00, z10);
        }
        if (z11) {
        }
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{111, Field.ADVANCE, Field.HTMLCONTROL, Field.HYPERLINK, 86, Field.SHAPE, 26, 78, Field.DOCPROPERTY, 26, 74, Field.HTMLCONTROL, Field.NOTEREF, Field.TOA, Field.SHAPE, 26, 80, Field.TOA, Field.DOCPROPERTY, Field.ADVANCE, 26, Field.GREETINGLINE, Field.HTMLCONTROL, 78, Field.HTMLCONTROL, 26, Field.FORMDROPDOWN, Field.ADVANCE, 26, 123, Field.GREETINGLINE, 123, Field.AUTOTEXTLIST, 78, Field.FORMDROPDOWN, Field.DOCPROPERTY, Field.ADVANCE, 124, Field.HTMLCONTROL, Field.AUTOTEXTLIST, 78, Field.DOCPROPERTY, Field.NOTEREF, Field.INCLUDEPICTURE, 20, 19, 22, 3, 22, 82, Field.FORMDROPDOWN, 78, Field.ADVANCE, Field.TOA, Field.HYPERLINK, Field.SECTION, Field.GREETINGLINE, Field.MERGESEQ, 64, 113, Field.SECTIONPAGES, Field.FORMCHECKBOX, 64, Field.FILESIZE, 98, 115, 96, 97, 123, 124, 117, Field.NUMWORDS, 10, 24, 24, 31, 3, 25, 4, 30, 12, 3, Field.FILLIN, 32, 59, Field.ASK, Field.EQ, Field.GLOSSARY, 41, Field.DDEAUTO, Field.USERADDRESS, Field.MACROBUTTON, 44, 33, 32, 42, 26, 48, Field.IMPORT, 41};
    }

    static {
        A03();
        A01 = C02540g.class.getSimpleName();
    }

    @Nullable
    public static AbstractC02530f A00(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, @Nullable Uri uri, Map<String, String> extraData) {
        return A01(c1059Xc, interfaceC0677Ia, str, uri, extraData, true, false);
    }

    public static boolean A04(String str) {
        return A02(82, 5, ShapeTypes.WEDGE_RECT_CALLOUT).equalsIgnoreCase(str) || A02(55, 9, 15).equalsIgnoreCase(str);
    }
}
