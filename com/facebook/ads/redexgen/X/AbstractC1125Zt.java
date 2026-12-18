package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1125Zt extends C4N<TF> {
    public static final int A05 = (int) (Kk.A02 * 4.0f);

    @Nullable
    public AnonymousClass17 A00;
    public final List<C0971Tp> A01;
    public final int A02;
    public final C1059Xc A03;

    @DoNotStrip
    public final Q9 A04 = new C1127Zv(this);

    public AbstractC1125Zt(AnonymousClass19 anonymousClass19, List<C0971Tp> list, C1059Xc c1059Xc) {
        this.A03 = c1059Xc;
        this.A02 = anonymousClass19.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A02(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i11 = this.A02;
        if (i10 == 0) {
            i11 *= 2;
        }
        marginLayoutParams.setMargins(i11, 0, i10 >= this.A01.size() + (-1) ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int i10) {
        C0971Tp c0971Tp = this.A01.get(i10);
        C0701Iy adCoverImage = c0971Tp.getAdCoverImage();
        if (adCoverImage != null) {
            AsyncTaskC0936Sf asyncTaskC0936SfA04 = new AsyncTaskC0936Sf(imageView, this.A03).A04();
            asyncTaskC0936SfA04.A06(new C1126Zu(this, i10, c0971Tp));
            asyncTaskC0936SfA04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(AnonymousClass17 anonymousClass17) {
        this.A00 = anonymousClass17;
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public void A0E(TF tf2, int i10) {
        tf2.A0l().setLayoutParams(A02(i10));
    }
}
