package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YF extends AbstractC02610o {
    public static byte[] A03;

    @Nullable
    public View A00;
    public final C5A A01;
    public final C0574Dv A02;

    static {
        A03();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, -58, 22, 24, 11, 25, 11, 20, 26, -58, 20, Field.NUMWORDS, 18, 18, -58, 7, 10, -4, 15, 11, 29};
    }

    public YF(C5A c5a) {
        this.A02 = c5a.A09();
        this.A01 = c5a;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0C() {
        this.A02.A0E().A3e();
        C0719Js.A00(new YH(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0D() {
        this.A02.A0E().A3h();
        C0719Js.A00(new YG(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0E(View view) {
        if (view != null) {
            this.A02.A0E().A3g();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if (this.A00 instanceof C0938Sh) {
                JH.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C0598Et controller = this.A01.A08();
            if (controller != null) {
                controller.A0H();
            }
            C0719Js.A00(new YI(this));
            C5A c5a = this.A01;
            c5a.A0B(c5a.A07(), this.A00);
            if (Build.VERSION.SDK_INT >= 18 && IK.A10(this.A01.A07().getContext())) {
                final N8 n10 = new N8();
                this.A01.A0D(n10);
                n10.A0C(this.A01.getPlacementId());
                n10.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0G() != null) {
                    n10.A09(this.A01.A08().A0G().A0C());
                }
                View view2 = this.A00;
                if (view2 instanceof C0938Sh) {
                    n10.A0A(((C0938Sh) view2).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.redexgen.X.5J
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        if (this.A00.A00 != null) {
                            n10.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
                            N8 n11 = n10;
                            n11.A0D(!n11.A0E());
                        }
                        return true;
                    }
                });
                this.A00.getOverlay().add(n10);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, ShapeTypes.BORDER_CALLOUT_3));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0F(InterfaceC02600n interfaceC02600n) {
        this.A02.A0E().A3f(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0G(JA ja2) {
        this.A02.A0E().A2b(LC.A01(this.A01.A04()), ja2.A03().getErrorCode(), ja2.A04());
        C0719Js.A00(new YJ(this, ja2));
    }
}
