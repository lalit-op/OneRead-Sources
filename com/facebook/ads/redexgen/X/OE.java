package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class OE extends FrameLayout {
    public static byte[] A0L;
    public static String[] A0M = {"tg98T7YqorVxljyy5rC9rRviyjZQ3PWt", "vfHBQfbeXMWpx0Lt9J2p4bolhXFdVoUD", "nuD8gLvjahybAxP4K7AI7EnQPexhi40p", "Mle9DIn2BhVQrDGkT0Ym6c4cXgC65WVc", "K7R1lop0AG70QQAdOPTNlaEDkQeUTiOI", "yRh0uKXr8zSd48KJrOgjFYKLFGGCRN1w", "QQOq4rDYvkiUVU0ErOwgNbjJJCuazTiH", "YmsKh0Z7MVbEzdUA2tq2qo4jdnYDOoVM"};

    @Nullable
    public PK A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC1124Zs A05;
    public final C6M A06;
    public final C1059Xc A07;
    public final C0685Ii A08;
    public final InterfaceC0759Lj A09;
    public final MC A0A;
    public final OD A0B;
    public final PB A0C;
    public final RA A0D;
    public final AnonymousClass75 A0E;
    public final PO A0F;
    public final AbstractC0836Oj A0G;
    public final NY A0H;
    public final AbstractC0795Mt A0I;
    public final M9 A0J;
    public final M8 A0K;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 38);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{5, 19, 20, 20, 3, 8, 18, Field.GOTOBUTTON, 15, 11, 3, 78, Field.SHAPE, Field.HYPERLINK, Field.MERGESEQ, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.FILESIZE, Field.INCLUDETEXT, Field.SHAPE, Field.FORMCHECKBOX, Field.FORMTEXT, Field.CONTROL, 86, 98, 115, 103, 97, 119, 118, 80, 107, Field.FORMCHECKBOX, 97, 119, 96, Field.ASK, 36, Field.SYMBOL, Field.EQ, 36, Field.MACROBUTTON, Field.PAGEREF, Field.PAGEREF};
    }

    static {
        A0C();
    }

    public OE(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, AbstractC1124Zs abstractC1124Zs, C6M c6m, C0685Ii c0685Ii, InterfaceC0759Lj interfaceC0759Lj, MC mc, OD od2) {
        super(c1059Xc);
        this.A0J = new M9() { // from class: com.facebook.ads.redexgen.X.8u
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 5);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{16, 18, 5, 16, 1, 18, 5, 4};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(MK mk) {
                this.A00.A03 = true;
                this.A00.A0B.AD0(A00(0, 8, 101), this.A00.A03());
            }
        };
        this.A0I = new AbstractC0795Mt() { // from class: com.facebook.ads.redexgen.X.8s
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 15);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{Field.SECTION, Field.ADDRESSBLOCK, 80, Field.NOTEREF};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(NC nc2) {
                this.A00.A04 = true;
                this.A00.A0B.AD0(A00(0, 4, 62), this.A00.A03());
            }
        };
        this.A0H = new NY() { // from class: com.facebook.ads.redexgen.X.8l
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 93);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{Field.NUMCHARS, 13, 25, 31, 9};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C04186z c04186z) {
                this.A00.A0B.AD0(A00(0, 5, 49), this.A00.A03());
            }
        };
        this.A0K = new M8() { // from class: com.facebook.ads.redexgen.X.8g
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C04176y c04176y) {
                this.A00.A0H(c04176y);
                this.A00.A0A();
            }
        };
        this.A0F = new PO() { // from class: com.facebook.ads.redexgen.X.8S
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 77);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{20, 32, 30, 33, 29, 22, Field.PAGEREF, 22, 21};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass72 anonymousClass72) {
                this.A00.A07();
                OD od3 = this.A00.A0B;
                OE oe2 = this.A00;
                od3.AD0(A00(0, 9, 100), oe2.A04(oe2.A0D.getDuration()));
            }
        };
        this.A0G = new AnonymousClass89(this);
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A01 = false;
        this.A07 = c1059Xc;
        this.A05 = abstractC1124Zs;
        this.A06 = c6m;
        this.A08 = c0685Ii;
        this.A09 = interfaceC0759Lj;
        this.A0A = mc;
        this.A0D = new RA(c1059Xc);
        this.A0B = od2;
        this.A0D.setFunnelLoggingHandler(c0685Ii);
        this.A0D.getEventBus().A03(this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G);
        this.A0E = new AnonymousClass75(c1059Xc, interfaceC0677Ia, this.A0D, abstractC1124Zs.A0m());
        if (IK.A1R(this.A07)) {
            this.A0C = new PB(c1059Xc, interfaceC0677Ia, this.A0D, abstractC1124Zs.A0m(), null);
        } else {
            this.A0C = null;
        }
        A0B();
        this.A0D.setVideoURI(this.A06.A0S(this.A05.A0h().A0D().A08()));
        A09();
        LL.A0M(this, this.A05.A0g().A01().A07(true));
        String videoUrl = abstractC1124Zs.A0h().A0D().A07();
        if (!TextUtils.isEmpty(videoUrl)) {
            C0806Ne.A00(c1059Xc, this, videoUrl);
        }
        addView(this.A0D, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A03() {
        return A04(this.A0D.getCurrentPositionInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A04(int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A02(0, 11, 64), i10);
            jSONObject.put(A02(11, 8, 12), this.A0D.getDuration());
            jSONObject.put(A02(19, 5, 20), this.A0D.A0h());
            jSONObject.put(A02(24, 12, 52), this.A0D.A0j());
            return jSONObject;
        } catch (JSONException e4) {
            throw new RuntimeException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A02) {
            return;
        }
        if (A0M[4].charAt(2) == 'n') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[2] = "wYD5NcGpzh0isOAoVzlYli3P4mnoyMgF";
        strArr[3] = "lJUNZHbcIhPOnD8CvxzjDicpi9xwJBJa";
        this.A02 = true;
    }

    private void A08() {
        this.A0D.postDelayed(new S4(this), IK.A0J(this.A07));
    }

    private void A09() {
        this.A0D.postDelayed(new S3(this), IK.A0K(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        this.A0B.AD0(A02(36, 8, ShapeTypes.BORDER_CALLOUT_2), A03());
    }

    private void A0B() {
        if (!TextUtils.isEmpty(this.A05.A0h().A0D().A07())) {
            C04036g c04036g = new C04036g(this.A07);
            this.A0D.A0c(c04036g);
            c04036g.setImage(this.A05.A0h().A0D().A07());
        }
        C6G c6g = new C6G(this.A07, true, this.A08);
        this.A0D.A0c(c6g);
        this.A0D.A0c(new C0717Jq(c6g, PX.A03, true));
        this.A0D.A0c(new C6X(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C04176y c04176y) {
        if (this.A0D.getState() == Q7.A02 && IK.A18(this.A07)) {
            this.A0D.postDelayed(new S2(this, c04176y), 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(String str) {
        this.A07.A0E().A2o(str);
        if (IK.A19(this.A07)) {
            A07();
            return;
        }
        InterfaceC0759Lj interfaceC0759Lj = this.A09;
        MC mc = this.A0A;
        String[] strArr = A0M;
        if (strArr[5].charAt(16) != strArr[6].charAt(16)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0M;
        strArr2[2] = "EBONCaOY6he3EVwrjSVJVgPSsddIWnnf";
        strArr2[3] = "quoo3J1Esh1kTLqYeLvwyhMYZuOues3Q";
        interfaceC0759Lj.A3t(mc.A6g());
        this.A09.A3t(this.A0A.A6b());
    }

    public final void A0N() {
        this.A0D.setVolume(this.A05.A0h().A0D().A09() ? 0.0f : 1.0f);
        this.A0D.A0b(PK.A02, 26);
        A08();
    }

    public final void A0O() {
        RA ra2 = this.A0D;
        if (ra2 != null) {
            if (!this.A02) {
                ra2.A0a(PF.A03);
            }
            this.A0D.getEventBus().A04(this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G);
            this.A0D.A0V();
        }
        PB pb2 = this.A0C;
        if (pb2 != null) {
            pb2.A0A();
        }
        this.A0E.A0g();
    }

    public final void A0P() {
        this.A0D.A0Z(9);
        LL.A0T(this);
        LL.A0H(this.A0D);
        LL.A0Z(this.A0D);
    }

    public final void A0Q() {
        this.A0D.A0a(PF.A04);
    }

    public final void A0R(boolean z10) {
        if (z10) {
            this.A0D.setVolume(0.0f);
        } else {
            this.A0D.setVolume(1.0f);
        }
        A0A();
        if (A0M[7].charAt(5) == 'u') {
            throw new RuntimeException();
        }
        A0M[4] = "yn69DofMHsLSVfdL7HK9OU5c1k1rZYJH";
    }

    public final void A0S(boolean z10) {
        if (this.A0D.A0i()) {
            return;
        }
        this.A00 = this.A0D.getVideoStartReason();
        this.A01 = z10;
        this.A0D.A0e(false, 19);
    }

    public final void A0T(boolean z10) {
        if (this.A0D.A0j() || this.A02 || this.A0D.getState() == Q7.A06 || this.A00 == null) {
            return;
        }
        boolean z11 = this.A01;
        if (A0M[7].charAt(5) == 'u') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[1] = "icjW3n8vZZxsaCmttUmjcTI7CQu2m51p";
        strArr[0] = "kS3lp82K2YolC4kFtdcvtTBENFWE8ibh";
        if (!z11 || z10) {
            this.A0D.A0b(this.A00, 27);
        }
    }

    public final void A0U(boolean z10) {
        this.A0D.A0e(z10, 18);
    }

    public final void A0V(boolean z10) {
        this.A0D.A0b(PK.A04, 25);
    }
}
