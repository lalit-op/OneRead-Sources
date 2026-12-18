package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02570j {
    public static byte[] A00;
    public static String[] A01 = {"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{101, 64, 4, 77, Field.CONTROL, 4, 77, 74, 82, Field.FILESIZE, Field.NOTEREF, 77, 64, Field.FILESIZE, 80, Field.SECTION, 64, 4, Field.FORMDROPDOWN, 77, 80, 76, Field.MERGESEQ, Field.ADDIN, 80, 4, 80, Field.MERGESEQ, Field.AUTOTEXT, Field.SECTION, 74, 10, 10, Field.NUMWORDS, 2, Field.FILLIN, Field.ASK, Field.IMPORT, Field.ASK, 32, Field.IMPORT, 42, 44, Field.DDE, Field.NUMCHARS, 48, Field.IMPORT, Field.EQ, 42, Field.DDE, 36, 48, Field.QUOTE, 36, 60, 43, Field.ASK, Field.QUOTE, Field.DDEAUTO, 43, Field.USERADDRESS, Field.QUOTE, Field.PAGEREF, 36, 21, Field.DATA, Field.GLOSSARY, 34, 43, 60, Field.QUOTE, Field.PAGEREF, 56, 98, 115, 96, 97, 123, 124, 117};
    }

    static {
        A05();
    }

    public static EnumC02550h A00(JSONObject jSONObject) {
        return EnumC02550h.A00(jSONObject.optString(A02(52, 21, ShapeTypes.ACCENT_BORDER_CALLOUT_1)));
    }

    public static InterfaceC02560i A01(C1059Xc c1059Xc, JSONObject jSONObject, String str) {
        return new C1155aN(jSONObject, c1059Xc, str);
    }

    @Nullable
    public static Collection<String> A03(C1059Xc c1059Xc, JSONObject jSONObject) {
        JSONArray jSONArray = null;
        try {
            String detectionStringJSON = jSONObject.optString(A02(35, 17, ShapeTypes.RIBBON_2));
            if (!TextUtils.isEmpty(detectionStringJSON)) {
                JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);
                jSONArray = detectionStringsArray;
            }
        } catch (JSONException e4) {
            c1059Xc.A07().A9C(A02(73, 7, 42), C04347s.A2B, new C04357t(e4));
        }
        return A04(jSONArray);
    }

    @Nullable
    public static Collection<String> A04(@Nullable JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            hashSet.add(jSONArray.optString(i10));
        }
        return hashSet;
    }

    public static boolean A06(C1059Xc c1059Xc, InterfaceC02560i interfaceC02560i, InterfaceC0677Ia interfaceC0677Ia) {
        EnumC02550h enumC02550hA6w = interfaceC02560i.A6w();
        if (enumC02550hA6w != null) {
            EnumC02550h invalidationBehavior = EnumC02550h.A03;
            if (enumC02550hA6w != invalidationBehavior) {
                boolean packageInstalled = false;
                Collection<String> collectionA6U = interfaceC02560i.A6U();
                if (collectionA6U == null || collectionA6U.isEmpty()) {
                    return false;
                }
                Iterator<String> it = collectionA6U.iterator();
                while (it.hasNext()) {
                    if (C0743Kt.A04(c1059Xc, it.next())) {
                        packageInstalled = true;
                        break;
                    }
                }
                EnumC02550h invalidationBehavior2 = EnumC02550h.A02;
                if (packageInstalled != (enumC02550hA6w == invalidationBehavior2)) {
                    return false;
                }
                String strA6B = interfaceC02560i.A6B();
                boolean zIsEmpty = TextUtils.isEmpty(strA6B);
                String[] strArr = A01;
                String clientToken = strArr[7];
                if (clientToken.charAt(25) != strArr[1].charAt(25)) {
                    throw new RuntimeException();
                }
                A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
                if (!zIsEmpty) {
                    interfaceC0677Ia.A9I(strA6B, null);
                    return true;
                }
                c1059Xc.A07().A9C(A02(32, 3, 83), C04347s.A0Z, new C04357t(A02(0, 32, 28)));
                return true;
            }
        }
        return false;
    }
}
