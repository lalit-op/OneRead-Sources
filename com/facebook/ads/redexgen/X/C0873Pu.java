package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.net.Uri;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(14)
public final class C0873Pu {
    public static byte[] A02;
    public static String[] A03 = {"WzijvlAd9RP1HJzMxCKzeYHnMs2QP54v", "kfrqpsiELz0FvZTPYg", "hAwPDz", "OryCsPOoCbEZ1Kjw18", "JoqBI6chV", "rfkFyJ13DXugB3RLj6H", "rQvj", "kthZXjW83"};
    public final C0557De A00;
    public final C0994Um A01 = new C0994Um();

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-114, -104, -116, -114, -49, -51, -31, -33, -47, -114, -116, -90, -116, -114, -96, -86, -98, -96, -16, -29, -20, -30, -29, -16, -29, -16, -57, -20, -30, -29, -10, -96, -98, -72, -98, -96, -114, -23, 111, 114, -127, -68, 99, -75, -70, -79, -90, 99, 97, 123, 97, 99};
    }

    static {
        A02();
    }

    public C0873Pu(C1059Xc c1059Xc) {
        GI trackSelectionFactory = new C1001Ut(this.A01);
        this.A00 = C9H.A00(new C1053Ww(c1059Xc), new B7(trackSelectionFactory), new C1055Wy());
    }

    @VisibleForTesting
    public static String A01(C9F c9f) {
        return A00(41, 11, 55) + c9f.A01 + A00(14, 22, ShapeTypes.ACCENT_BORDER_CALLOUT_3) + c9f.A00 + A00(0, 14, 98) + c9f.getCause() + A00(36, 2, 98);
    }

    public static boolean A03() {
        if (A03[0].charAt(3) == 'z') {
            throw new RuntimeException();
        }
        A03[6] = "p35x";
        return true;
    }

    public final int A04() {
        return this.A00.A0J();
    }

    public final int A05() {
        return this.A00.A5u();
    }

    public final long A06() {
        return this.A00.A6L();
    }

    public final long A07() {
        return this.A00.A6X();
    }

    @Nullable
    public final C0871Ps A08() {
        Format vf2 = this.A00.A0L();
        if (vf2 == null) {
            return null;
        }
        return new C0871Ps(vf2.A0F, vf2.A08);
    }

    public final void A09() {
        this.A00.AE4();
    }

    public final void A0A() {
        this.A00.AEf();
    }

    public final void A0B() {
        this.A00.A0M();
    }

    public final void A0C(float f10) {
        this.A00.A0N(f10);
    }

    public final void A0D(long j10) {
        this.A00.AEe(j10);
    }

    public final void A0E(@Nullable Surface surface) {
        this.A00.A0O(surface);
    }

    public final void A0F(C1058Xb c1058Xb, Uri uri) {
        if (IK.A2F(c1058Xb, A03())) {
            C0877Py cacheManager = C0877Py.A05(c1058Xb);
            VC vc2 = new VC(cacheManager.A0F(c1058Xb));
            String strA08 = C0877Py.A08(c1058Xb, uri);
            if (strA08 != null) {
                vc2.A00(strA08);
            }
            this.A00.A0P(vc2.A01(uri));
            return;
        }
        ET mediaSource = new VC(new C0992Uk(c1058Xb, C0671Hs.A0K(c1058Xb, A00(38, 3, 4)), this.A01)).A01(uri);
        this.A00.A0P(mediaSource);
    }

    public final void A0G(InterfaceC0870Pr interfaceC0870Pr) {
        this.A00.A3F(new JM(this, interfaceC0870Pr));
    }

    public final void A0H(InterfaceC0872Pt interfaceC0872Pt) {
        this.A00.A0Q(new JN(this, interfaceC0872Pt));
    }

    public final void A0I(boolean z10) {
        this.A00.AF3(z10);
    }

    public final boolean A0J() {
        return this.A00.A7N();
    }

    public final boolean A0K() {
        return this.A00.A0K() != null;
    }
}
