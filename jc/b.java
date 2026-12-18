package jc;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import vc.d;
import vc.g;
import vc.j;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f13134s = {R.attr.state_checked};
    public static final double t = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f13135a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f13137c;
    public final g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f13141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f13142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f13143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f13144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f13145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f13146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RippleDrawable f13147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LayerDrawable f13148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f13149p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13151r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f13136b = new Rect();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f13150q = false;

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i10) {
        this.f13135a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CardView);
        this.f13137c = gVar;
        gVar.i(materialCardView.getContext());
        gVar.o();
        k kVar = gVar.f17187a.f17208a;
        kVar.getClass();
        k.a aVar = new k.a(kVar);
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, a0.a.f56i, i10, alldocumentreader.office.viewer.filereader.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            aVar.c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.d = new g();
        f(new k(aVar));
        Resources resources = materialCardView.getResources();
        this.f13138e = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.mtrl_card_checked_icon_margin);
        this.f13139f = resources.getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.mtrl_card_checked_icon_size);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(fd.b bVar, float f10) {
        if (bVar instanceof j) {
            return (float) ((1.0d - t) * ((double) f10));
        }
        if (bVar instanceof d) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        fd.b bVar = this.f13145l.f17231a;
        g gVar = this.f13137c;
        return Math.max(Math.max(b(bVar, gVar.h()), b(this.f13145l.f17232b, gVar.f17187a.f17208a.f17235f.a(gVar.f()))), Math.max(b(this.f13145l.f17233c, gVar.f17187a.f17208a.f17236g.a(gVar.f())), b(this.f13145l.d, gVar.f17187a.f17208a.f17237h.a(gVar.f()))));
    }

    public final LayerDrawable c() {
        if (this.f13147n == null) {
            int[] iArr = tc.a.f16296a;
            this.f13149p = new g(this.f13145l);
            this.f13147n = new RippleDrawable(this.f13143j, null, this.f13149p);
        }
        if (this.f13148o == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = this.f13142i;
            if (drawable != null) {
                stateListDrawable.addState(f13134s, drawable);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f13147n, this.d, stateListDrawable});
            this.f13148o = layerDrawable;
            layerDrawable.setId(2, alldocumentreader.office.viewer.filereader.R.id.mtrl_card_checked_layer_id);
        }
        return this.f13148o;
    }

    public final a d(Drawable drawable) {
        int iCeil;
        int i10;
        MaterialCardView materialCardView = this.f13135a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (g() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (g() ? a() : 0.0f));
            i10 = iCeil2;
        } else {
            iCeil = 0;
            i10 = 0;
        }
        return new a(drawable, iCeil, i10, iCeil, i10);
    }

    public final void e(Drawable drawable) {
        this.f13142i = drawable;
        if (drawable != null) {
            Drawable drawableG = h4.a.g(drawable.mutate());
            this.f13142i = drawableG;
            drawableG.setTintList(this.f13144k);
        }
        if (this.f13148o != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = this.f13142i;
            if (drawable2 != null) {
                stateListDrawable.addState(f13134s, drawable2);
            }
            this.f13148o.setDrawableByLayerId(alldocumentreader.office.viewer.filereader.R.id.mtrl_card_checked_layer_id, stateListDrawable);
        }
    }

    public final void f(k kVar) {
        this.f13145l = kVar;
        g gVar = this.f13137c;
        gVar.setShapeAppearanceModel(kVar);
        gVar.f17206v = !gVar.j();
        g gVar2 = this.d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.f13149p;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
    }

    public final boolean g() {
        MaterialCardView materialCardView = this.f13135a;
        return materialCardView.getPreventCornerOverlap() && this.f13137c.j() && materialCardView.getUseCompatPadding();
    }

    public final void h() {
        MaterialCardView materialCardView = this.f13135a;
        boolean z10 = true;
        if (!(materialCardView.getPreventCornerOverlap() && !this.f13137c.j()) && !g()) {
            z10 = false;
        }
        float cardViewRadius = 0.0f;
        float fA = z10 ? a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i10 = (int) (fA - cardViewRadius);
        Rect rect = this.f13136b;
        materialCardView.f2951c.set(rect.left + i10, rect.top + i10, rect.right + i10, rect.bottom + i10);
        CardView.f2948g.o0(materialCardView.f2952e);
    }

    public final void i() {
        boolean z10 = this.f13150q;
        MaterialCardView materialCardView = this.f13135a;
        if (!z10) {
            materialCardView.setBackgroundInternal(d(this.f13137c));
        }
        materialCardView.setForeground(d(this.f13141h));
    }
}
