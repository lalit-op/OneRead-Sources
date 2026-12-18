package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RW extends AbstractC03654r implements InterfaceC0762Lm {

    @Nullable
    @DoNotStrip
    public Q9 A00;
    public QA A01;

    @Nullable
    public QA A02;
    public final int A03;
    public final SparseBooleanArray A04;
    public final C1059Xc A05;
    public final C9D A06;

    public RW(C9D c9d, SparseBooleanArray sparseBooleanArray, QA qa2, int i10, C1059Xc c1059Xc) {
        super(c9d);
        this.A05 = c1059Xc;
        this.A06 = c9d;
        this.A04 = sparseBooleanArray;
        this.A01 = qa2;
        this.A03 = i10;
    }

    private void A08(InterfaceC0677Ia interfaceC0677Ia, LD ld2, String str, C0840On c0840On) {
        if (this.A04.get(c0840On.A02())) {
            return;
        }
        QA qa2 = this.A02;
        if (qa2 != null) {
            qa2.A0V();
            this.A02 = null;
        }
        this.A00 = new RY(this, str, c0840On, interfaceC0677Ia, c0840On.A04(), ld2);
        this.A02 = new QA(this.A06, 10, new WeakReference(this.A00), this.A05);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A06.setOnAssetsLoadedListener(new RX(this, c0840On));
    }

    public final void A0l(C0840On c0840On, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, LD ld2, String str, int i10, int i11, int i12) {
        int leftMargin = c0840On.A02();
        this.A06.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A06.setupNativeCtaExtension(c0840On);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i10, -2);
        int i13 = leftMargin == 0 ? i12 : i11;
        if (leftMargin < this.A03 - 1) {
            i12 = i11;
        }
        marginLayoutParams.setMargins(i13, 0, i12, 0);
        String strA07 = c0840On.A03().A0D().A07();
        String strA08 = c0840On.A03().A0D().A08();
        this.A06.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A06.A0k()) {
            this.A06.setVideoPlaceholderUrl(strA07);
            this.A06.setVideoUrl(c6m.A0S(strA08));
        } else {
            this.A06.setImageUrl(strA07);
        }
        this.A06.setLayoutParams(marginLayoutParams);
        this.A06.setCTAInfo(c0840On.A03().A0F(), c0840On.A04());
        this.A06.A0l(c0840On.A04());
        A08(interfaceC0677Ia, ld2, str, c0840On);
    }

    public final void A0m(QA qa2) {
        this.A01 = qa2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0762Lm
    public final void AEl(@Nullable ND nd2) {
        this.A06.setAdDetailsClickListener(nd2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0762Lm
    public final void AEn() {
        this.A06.A0f();
    }
}
