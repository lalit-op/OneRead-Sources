package ic;

import alldocumentreader.office.viewer.filereader.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import vc.g;
import vc.k;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f12604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f12605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12606c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f12611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f12612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f12613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f12614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f12615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12616n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12617o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12618p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RippleDrawable f12620r;

    public a(MaterialButton materialButton, k kVar) {
        this.f12604a = materialButton;
        this.f12605b = kVar;
    }

    public final o a() {
        RippleDrawable rippleDrawable = this.f12620r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (o) (this.f12620r.getNumberOfLayers() > 2 ? this.f12620r.getDrawable(2) : this.f12620r.getDrawable(1));
    }

    public final g b(boolean z10) {
        RippleDrawable rippleDrawable = this.f12620r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f12620r.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f12605b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f10 = this.f12610h;
            ColorStateList colorStateList = this.f12613k;
            gVarB.f17187a.f17217k = f10;
            gVarB.invalidateSelf();
            gVarB.q(colorStateList);
            if (gVarB2 != null) {
                float f11 = this.f12610h;
                int iA = this.f12616n ? rb.a.A(R.attr.colorSurface, this.f12604a) : 0;
                gVarB2.f17187a.f17217k = f11;
                gVarB2.invalidateSelf();
                gVarB2.q(ColorStateList.valueOf(iA));
            }
        }
    }
}
