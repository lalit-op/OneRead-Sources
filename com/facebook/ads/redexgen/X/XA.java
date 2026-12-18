package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XA implements C7P {
    public static XA A07;
    public static byte[] A08;
    public static String[] A09 = {"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};

    @Nullable
    public C0U A00;

    @Nullable
    public C6Q A01;

    @Nullable
    public C7O A02;

    @Nullable
    public InterfaceC04227e A03;

    @Nullable
    public C8I A04;

    @Nullable
    public InterfaceC0689Im A05;

    @Nullable
    public InterfaceC0629Ga A06;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A09;
            if (strArr[6].length() != strArr[7].length()) {
                break;
            }
            String[] strArr2 = A09;
            strArr2[6] = "Hv2WK1fJh7GnXaP";
            strArr2[7] = "jwUFRNkRPBL5IaL";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i14 = bArrCopyOfRange[i13] - i12;
            String[] strArr3 = A09;
            if (strArr3[4].charAt(26) != strArr3[0].charAt(26)) {
                break;
            }
            String[] strArr4 = A09;
            strArr4[2] = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG";
            strArr4[3] = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw";
            bArrCopyOfRange[i13] = (byte) (i14 - 98);
            i13++;
        }
        throw new RuntimeException();
    }

    public static void A07() {
        A08 = new byte[]{-58, -64, -56, -13, -59, -62, -13, -64, -16, 2, 16, 16, 6, 12, 11, -67, 1, -2, 17, -2, -67, 6, 11, 6, 17, 6, -2, 9, 6, 23, 2, 1, 33, 20, 31, 30, 33, Field.QUOTE, 2, 20, 34, 34, 24, 30, 29, -13, 16, Field.QUOTE, 16, -8, 29, 24, Field.QUOTE, 24, 16, Field.NUMWORDS, 24, 41, 20, 19};
        if (A09[1].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        strArr[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C1058Xb c1058Xb) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c1058Xb);
        this.A06 = A05(c1058Xb, this.A03, A03(c1058Xb));
        A09(c1058Xb, A00(c1058Xb, this.A06));
        A0A(c1058Xb, this.A06);
        A0B(c1058Xb, this.A06);
        if (this.A06 != null) {
            this.A06.A5W();
        }
    }

    static {
        A07();
    }

    @Nullable
    public static InterfaceC03905q A00(C1058Xb c1058Xb, @Nullable InterfaceC0629Ga interfaceC0629Ga) {
        if (!IK.A1J(c1058Xb) || interfaceC0629Ga == null) {
            return null;
        }
        return AbstractC03915r.A00().A01(interfaceC0629Ga);
    }

    public static InterfaceC04227e A01(C1058Xb c1058Xb) {
        return C7f.A00().A01(c1058Xb, new XH());
    }

    public static synchronized XA A02() {
        if (A07 == null) {
            A07 = new XA();
        }
        return A07;
    }

    @Nullable
    public static QG A03(C1058Xb c1058Xb) {
        if (!IK.A1F(c1058Xb)) {
            return null;
        }
        return QY.A01(c1058Xb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C7P
    @Nullable
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC0629Ga A7p() {
        return this.A06;
    }

    @Nullable
    public static InterfaceC0629Ga A05(C1058Xb c1058Xb, InterfaceC04227e interfaceC04227e, @Nullable QG qg2) {
        if (!IK.A23(c1058Xb) || qg2 == null) {
            return null;
        }
        return AbstractC0900Qv.A00().A01(c1058Xb, interfaceC04227e, qg2, C0709Jh.A04(c1058Xb), new XB(new C0703Ja(c1058Xb, A06(0, 0, ShapeTypes.RIBBON), null, JF.A07, AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT ? AdSettings.getTestAdType().getAdTypeString() : null, 0, AdSettings.isTestMode(c1058Xb), AdSettings.isMixedAudience(), new JK(), L3.A01(IK.A0I(c1058Xb)), null, null), c1058Xb), C0898Qt.A00().A00());
    }

    public static void A08() {
        String strA06 = A06(32, 28, 77);
        if (A09[5].length() == 20) {
            throw new RuntimeException();
        }
        A09[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        JO.A05(strA06, A06(8, 24, 59), A06(0, 8, 46));
    }

    public static void A09(C1058Xb c1058Xb, @Nullable InterfaceC03905q interfaceC03905q) {
        if (!IK.A1J(c1058Xb) || interfaceC03905q == null) {
            return;
        }
        AbstractC03885o.A00().A01(interfaceC03905q, c1058Xb);
    }

    public static void A0A(C1058Xb c1058Xb, @Nullable InterfaceC0629Ga interfaceC0629Ga) {
        if (!IK.A0j(c1058Xb) || interfaceC0629Ga == null) {
            return;
        }
        new C6B(c1058Xb, interfaceC0629Ga, new C6C(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C1058Xb c1058Xb, @Nullable InterfaceC0629Ga interfaceC0629Ga) {
        if (interfaceC0629Ga == null) {
            return;
        }
        IN.A00(c1058Xb, interfaceC0629Ga);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final InterfaceC0677Ia A5e(C1058Xb c1058Xb) {
        return UB.A01(c1058Xb);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7O A5t(C7N c7n) {
        if (this.A02 == null) {
            this.A02 = new XC(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C6Q A64() {
        if (this.A01 == null) {
            this.A01 = new C1060Xd();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC04227e A6R(C7N c7n) {
        if (this.A03 == null) {
            this.A03 = A01(c7n.A01());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC04337r A6S(C7N c7n) {
        return new XQ(c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7Q A6c(C7N c7n) {
        return new C0570Dr(this, c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    @Nullable
    public final synchronized C0U A6p(C7N c7n) {
        if (!IK.A0v(c7n)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = C0V.A00().A01(new XF(c7n));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7S A7X(C7N c7n) {
        return new XD(c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final C1058Xb A7Y(Context context) {
        C1058Xb sdkContext = C7M.A00();
        if (sdkContext == null) {
            C1058Xb sdkContext2 = new C1058Xb(context, this);
            C7M.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC0689Im A7Z(C1058Xb c1058Xb) {
        if (this.A05 == null) {
            this.A05 = new UI(c1058Xb);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C8I A7f() {
        if (this.A04 == null) {
            this.A04 = new C8I();
            A08();
        }
        return this.A04;
    }
}
