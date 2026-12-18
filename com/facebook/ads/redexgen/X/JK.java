package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JK {
    public static byte[] A04;
    public static String[] A05 = {"YPLhW1YthHwH", "C5pYKBzTNFhaTyoOn8CLtRZjld8VucJT", "nwsPGMG6WiL6DBh0FHrHZ0R5IXcuLobJ", "gK87iCVuQY9qRaZHEz4I1", "yLpaI56t1HZbTv34O8DVm8KvrNdbdGTz", "u7C3r8DCX9eoMUGzC5EwjUGrObNKQaYD", "hw4dG9XbulEGH2HnH1CXedNx1Lx9pLFE", "teiwDyYVI0VIQpP4hHHpy5xIPHWhYAA5"};
    public final JJ A00;

    @Nullable
    public final Long A01;

    @Nullable
    public final String A02;

    @Nullable
    public final String A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public JK(C7N c7n, @Nullable String str, @Nullable String str2, @Nullable JF jf2) throws JB {
        String strA01 = A01(270, 21, 101);
        String strA02 = A01(291, 11, 100);
        String strA03 = A01(247, 14, 65);
        String strA04 = A01(310, 4, 74);
        String strA05 = A01(302, 8, 85);
        if (TextUtils.isEmpty(str)) {
            this.A00 = JJ.A03;
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (JI.A00[JJ.valueOf(jSONObject.getString(strA04).toUpperCase()).ordinal()] != 1) {
                throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(210, 28, 16) + jSONObject.getString(strA04));
            }
            this.A00 = JJ.A02;
            this.A01 = Long.valueOf(jSONObject.getString(A01(241, 6, 45)));
            if (jSONObject.has(strA03)) {
                this.A02 = jSONObject.getString(strA03);
            } else {
                this.A02 = null;
            }
            this.A03 = jSONObject.getString(A01(261, 9, 2));
            if (!jSONObject.getString(strA02).equals(c7n.A04().A80())) {
                throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(0, 54, 78), this.A01, jSONObject.getString(strA02), c7n.A04().A80()));
            }
            if (!jSONObject.getString(strA01).equals(str2)) {
                throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(54, 50, 34), this.A01, jSONObject.getString(strA01), str2));
            }
            HashSet hashSet = new HashSet(Arrays.asList(Integer.valueOf(JF.A0G.A03()), Integer.valueOf(JF.A0J.A03()), Integer.valueOf(JF.A0H.A03()), Integer.valueOf(JF.A0I.A03())));
            if (jSONObject.getInt(strA05) != jf2.A03()) {
                if (!hashSet.contains(Integer.valueOf(jSONObject.getInt(strA05))) || !hashSet.contains(Integer.valueOf(jf2.A03()))) {
                    throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(104, 48, 77), this.A01, Integer.valueOf(jSONObject.getInt(strA05)), jf2));
                }
            }
        } catch (JSONException e4) {
            c7n.A07().A9C(A01(238, 3, 37), C04347s.A0P, new C04357t(e4));
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 18, 27), e4);
        }
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-13, 26, 21, -47, -42, 21, -47, 23, 32, Field.QUOTE, -47, 4, -11, -4, -47, Field.FILLIN, 22, Field.QUOTE, 36, 26, 32, 31, -47, -42, 36, -47, 19, 22, 26, 31, 24, -47, Field.ASK, 36, 22, 21, -47, 32, 31, -47, 4, -11, -4, -47, Field.FILLIN, 22, Field.QUOTE, 36, 26, 32, 31, -47, -42, 36, -57, -18, -23, -91, -86, -23, -91, -21, -12, -9, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -91, -25, -22, -18, -13, -20, -91, -6, -8, -22, -23, -91, -12, -13, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -14, 25, 20, -48, -43, 20, -48, 22, 31, 34, -48, 36, 21, 29, 32, Field.NUMCHARS, 17, 36, 21, -48, -43, Field.QUOTE, -48, 18, 21, 25, 30, 23, -48, Field.PAGEREF, Field.QUOTE, 21, 20, -48, 31, 30, -48, 36, 21, 29, 32, Field.NUMCHARS, 17, 36, 21, -48, -43, Field.QUOTE, -57, -20, -12, -33, -22, -25, -30, -98, -64, -25, -30, -50, -33, -9, -22, -19, -33, -30, 15, 32, Field.DATA, 43, Field.FILLIN, Field.NUMCHARS, Field.GLOSSARY, 32, -37, -32, Field.DDEAUTO, -37, 36, Field.DDEAUTO, -37, 41, 42, Field.GLOSSARY, -37, Field.EQ, Field.NUMCHARS, Field.FILLIN, 36, 31, -37, 29, Field.NUMCHARS, 41, 41, 32, Field.DDE, -37, Field.GLOSSARY, 32, Field.DATA, 43, Field.FILLIN, Field.NUMCHARS, Field.GLOSSARY, 32, -56, -31, -26, -24, -29, -29, -30, -27, -25, -40, -41, -109, -75, -36, -41, -61, -44, -20, -33, -30, -44, -41, -109, -25, -20, -29, -40, -109, -23, -8, -15, -14, -7, -12, -17, -7, -12, 6, 13, 8, 3, 24, 13, 17, 9, 3, 24, 19, 15, 9, 18, -55, -54, -37, -50, -56, -54, -60, -50, -55, 58, Field.DDE, 59, Field.IMPORT, Field.AUTONUMOUT, Field.USERADDRESS, Field.DDE, 44, Field.FILLIN, 56, Field.AUTONUMOUT, 41, 43, Field.DDE, Field.AUTONUMLGL, Field.DDE, Field.AUTONUM, 60, Field.FILLIN, Field.EQ, 44, 58, 43, Field.GOTOBUTTON, Field.ASK, 61, 44, Field.SYMBOL, 58, 48, Field.AUTONUM, Field.AUTONUMLGL, 44, 29, Field.PAGEREF, Field.DATA, 36, 25, 44, 29, 33, Field.ASK, 29, 18};
    }

    static {
        A02();
    }

    public JK() {
        this.A00 = JJ.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    }

    @Nullable
    public static JF A00(String str) throws JB {
        try {
            return JF.A00(new JSONObject(str).getInt(A01(302, 8, 85)));
        } catch (JSONException e4) {
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 18, 27), e4);
        }
    }

    public static void A03(JF jf2) throws JB {
        if (JF.A0F.equals(jf2) || JF.A0D.equals(jf2) || JF.A0E.equals(jf2) || JF.A0C.equals(jf2)) {
        } else {
            throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(ShapeTypes.ACTION_BUTTON_DOCUMENT, 40, 88), Integer.valueOf(jf2.A03())));
        }
    }

    @Nullable
    public final String A04() {
        Long l10 = this.A01;
        if (l10 == null) {
            return null;
        }
        String string = l10.toString();
        if (A05[5].charAt(0) == 'P') {
            throw new RuntimeException();
        }
        A05[2] = "nWWGWN2JOSzWcz2EKeaa2WFuGi6FMoRa";
        return string;
    }

    @Nullable
    public final String A05() {
        return this.A02;
    }

    public final boolean A06() {
        return this.A00 != JJ.A03;
    }
}
