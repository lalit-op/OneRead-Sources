package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02761d {
    public static byte[] A05;
    public static String[] A06 = {"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};

    @Nullable
    public C6M A00;
    public NB A01 = NB.A06;

    @Nullable
    @DoNotStrip
    public OM A02;
    public final F1 A03;
    public final InterfaceC02751c A04;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A05 = new byte[]{-97, -39, -27, -34, -35, -81, -44, -38, -53, -40, -44, -57, -46, -122, -85, -40, -40, -43, -40, -122, -104, -106, -106, -100, -122, -35, -49, -38, -50, -43, -37, -38, -122, -57, -122, -36, -57, -46, -49, -54, -122, -89, -54, -81, -44, -52, -43, -108, 31, 34, 29, 34, 31, Field.GOTOBUTTON, 31, 29, 32, Field.MACROBUTTON, 44, 34, 42, Field.QUOTE, -45, -30, -37, -53, -48, -42, -57, -44, -43, -42, -53, -42, -53, -61, -50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A09(C1059Xc c1059Xc, EnumSet<CacheFlag> enumSet) {
        boolean zA0a = this.A03.A0a();
        C6M c6mA04 = A04(c1059Xc);
        c6mA04.A0d(new C0685Ii(this.A03.A0m(), c1059Xc.A09()));
        boolean z10 = IK.A1c(c1059Xc) && C03865m.A0A(this.A03.A0N());
        if (z10) {
            new C03865m(c6mA04, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z10, new C1117Zl(this, c1059Xc, zA0a)).A0B();
            return;
        }
        String strA06 = A06(65, 12, 2);
        if (zA0a) {
            C6I c6i = new C6I(this.A03.A0H(), this.A03.A0L(), strA06);
            c6i.A04 = true;
            c6i.A03 = A06(0, 5, 17);
            c6mA04.A0X(c6i);
        }
        c6mA04.A0c(new C6K(this.A03.A0k().A01(), C0839Om.A04, C0839Om.A04, this.A03.A0L(), A06(65, 12, 2)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i10 = 0;
        boolean zA2G = IK.A2G(c1059Xc, C0873Pu.A03());
        for (C1C c1c : this.A03.A0o()) {
            C6K c6k = new C6K(c1c.A0D().A07(), C02821j.A00(c1c.A0D()), C02821j.A01(c1c.A0D()), this.A03.A0L(), A06(65, 12, 2));
            if (i10 == 0) {
                c6mA04.A0b(c6k);
            } else {
                c6mA04.A0c(c6k);
            }
            Iterator<String> it = c1c.A0G().A01().iterator();
            while (it.hasNext()) {
                c6mA04.A0c(new C6K(it.next(), -1, -1, this.A03.A0L(), A06(65, 12, 2)));
            }
            if (zContains && !TextUtils.isEmpty(c1c.A0D().A08())) {
                C6I c6i2 = new C6I(c1c.A0D().A08(), this.A03.A0L(), A06(65, 12, 2), c1c.A0D().A05());
                c6i2.A04 = false;
                if (i10 == 0) {
                    if (!zA0a || zA2G) {
                        c6mA04.A0a(c6i2);
                    } else {
                        c6mA04.A0X(c6i2);
                    }
                } else if (!zA0a || zA2G) {
                    c6mA04.A0Z(c6i2);
                } else {
                    c6mA04.A0Y(c6i2);
                }
            }
            i10++;
        }
        c6mA04.A0W(new C1115Zj(this, c1059Xc, zA0a), new C6F(this.A03.A0L(), strA06));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A0H(C1059Xc c1059Xc, EnumSet<CacheFlag> enumSet) {
        AdError adErrorA00 = A00(c1059Xc);
        if (adErrorA00 != null) {
            this.A04.AA6(adErrorA00);
            return;
        }
        this.A04.AE1();
        if (A0C() == EnumC0711Jj.A0A) {
            A08(c1059Xc);
        } else {
            A09(c1059Xc, enumSet);
        }
    }

    static {
        A07();
    }

    public C02761d(C1059Xc c1059Xc, C02891q c02891q, InterfaceC02751c interfaceC02751c, @Nullable String str) {
        JSONObject dataObject = c02891q.A03();
        this.A03 = A02(c1059Xc, c02891q, str, dataObject);
        this.A04 = interfaceC02751c;
    }

    @Nullable
    private AdError A00(C1059Xc c1059Xc) {
        if (this.A03.A0o().isEmpty()) {
            c1059Xc.A07().A9C(A06(62, 3, 18), C04347s.A0Z, new C04357t(A06(5, 43, 6)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static F1 A02(C1059Xc c1059Xc, C02891q c02891q, @Nullable String str, JSONObject jSONObject) {
        F1 f1A02 = F1.A02(jSONObject, c1059Xc);
        f1A02.A0R(str);
        C8B c8bA01 = c02891q.A01();
        if (c8bA01 != null) {
            f1A02.A0O(c8bA01.A06());
        }
        return f1A02;
    }

    private C6M A04(C1059Xc c1059Xc) {
        C6M c6m = this.A00;
        return c6m != null ? c6m : new C6M(c1059Xc);
    }

    private void A08(C1059Xc c1059Xc) {
        C1X playableData = this.A03.A0h().A0D().A06();
        A0A(playableData != null ? playableData.A0A() : NB.A06);
        C1114Zi c1114Zi = new C1114Zi(this);
        C6M c6m = new C6M(c1059Xc);
        boolean z10 = IK.A1c(c1059Xc) && C03865m.A0A(this.A03.A0N());
        String[] strArr = A06;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "rsw451NGt86";
        strArr2[2] = "Yd4DtCWl7E1Fg10XBidxjBNo2K";
        if (z10) {
            C03865m c03865m = new C03865m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z10, new C1113Zh(this));
            c6m.A0d(new C0685Ii(this.A03.A0m(), c1059Xc.A09()));
            c03865m.A0B();
            return;
        }
        F1 f10 = this.A03;
        String[] strArr3 = A06;
        if (strArr3[1].charAt(24) != strArr3[0].charAt(24)) {
            C02861n.A02(c1059Xc, f10, true, c1114Zi);
            return;
        }
        String[] strArr4 = A06;
        strArr4[6] = "NvwaqOE8NtZ";
        strArr4[2] = "Mi75BUZiVIPk9FHJPOQQgiG4jh";
        C02861n.A02(c1059Xc, f10, true, c1114Zi);
    }

    private void A0A(NB nb2) {
        this.A01 = nb2;
    }

    public final AbstractC1124Zs A0B() {
        return this.A03;
    }

    public final EnumC0711Jj A0C() {
        if (this.A03.A0a()) {
            return EnumC0711Jj.A04;
        }
        int size = this.A03.A0o().size();
        String[] strArr = A06;
        if (strArr[6].length() != strArr[2].length()) {
            A06[3] = "f4kXngrP8CD5dz";
            if (size > 1) {
                return EnumC0711Jj.A08;
            }
            if (this.A03.A0h().A0D().A06() != null) {
                EnumC0711Jj enumC0711Jj = EnumC0711Jj.A0A;
                String[] strArr2 = A06;
                if (strArr2[7].length() == strArr2[4].length()) {
                    A06[3] = "ny";
                    return enumC0711Jj;
                }
            } else {
                if (A0I()) {
                    EnumC0711Jj enumC0711Jj2 = EnumC0711Jj.A0B;
                    String[] strArr3 = A06;
                    if (strArr3[6].length() == strArr3[2].length()) {
                        throw new RuntimeException();
                    }
                    A06[3] = "JH";
                    return enumC0711Jj2;
                }
                EnumC0711Jj enumC0711Jj3 = EnumC0711Jj.A09;
                if (A06[3].length() == 32) {
                    A06[3] = "ySAy4b6nQ";
                    return enumC0711Jj3;
                }
                String[] strArr4 = A06;
                strArr4[1] = "93R6MUXHMTxUt8WfLt1oZ3ea5zubl3sl";
                strArr4[0] = "9xXPI1nVQC4CSUB4soKlPH985bh9DAt9";
                return enumC0711Jj3;
            }
        }
        throw new RuntimeException();
    }

    public final NB A0D() {
        return this.A01;
    }

    public final String A0E() {
        return this.A03.A0m();
    }

    public final void A0F() {
        this.A04.AFg();
    }

    public final void A0G(Intent intent, RewardData rewardData, String str) {
        this.A03.A0Q(rewardData);
        this.A03.A0T(str);
        intent.putExtra(A06(48, 14, 94), this.A03);
    }

    public final boolean A0I() {
        return !TextUtils.isEmpty(this.A03.A0h().A0D().A08());
    }

    public final boolean A0J() {
        return this.A03.A0W();
    }
}
