package com.google.android.material.floatingactionbutton;

import a.i;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import vc.k;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static final u4.a E = bc.a.f4761c;
    public static final int[] F = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_enabled};
    public static final int[] K = new int[0];
    public pc.e D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f7800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vc.g f7801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f7802c;
    public pc.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f7803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7804f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public bc.g f7810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public bc.g f7811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Animator f7812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public bc.g f7813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public bc.g f7814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7815q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7817s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f7818u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f7819v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList<e> f7820w;
    public final FloatingActionButton x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final uc.b f7821y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7805g = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f7816r = 1.0f;
    public int t = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f7822z = new Rect();
    public final RectF A = new RectF();
    public final RectF B = new RectF();
    public final Matrix C = new Matrix();

    public class a extends bc.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            d.this.f7816r = f10;
            float[] fArr = this.f4767a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f4768b;
            matrix2.getValues(fArr2);
            for (int i10 = 0; i10 < 9; i10++) {
                float f11 = fArr2[i10];
                float f12 = fArr[i10];
                fArr2[i10] = i.b(f11, f12, f10, f12);
            }
            Matrix matrix3 = this.f4769c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    public class b extends h {
        public b(pc.f fVar) {
            super(fVar);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return 0.0f;
        }
    }

    public class c extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f7823e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(pc.f fVar) {
            super(fVar);
            this.f7823e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = this.f7823e;
            return dVar.f7806h + dVar.f7807i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0079d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f7824e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0079d(pc.f fVar) {
            super(fVar);
            this.f7824e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = this.f7824e;
            return dVar.f7806h + dVar.f7808j;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f7825e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(pc.f fVar) {
            super(fVar);
            this.f7825e = fVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return this.f7825e.f7806h;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7828c;
        public final /* synthetic */ d d;

        public h(pc.f fVar) {
            this.d = fVar;
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = (int) this.f7828c;
            vc.g gVar = this.d.f7801b;
            if (gVar != null) {
                gVar.k(f10);
            }
            this.f7826a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z10 = this.f7826a;
            d dVar = this.d;
            if (!z10) {
                vc.g gVar = dVar.f7801b;
                this.f7827b = gVar == null ? 0.0f : gVar.f17187a.f17220n;
                this.f7828c = a();
                this.f7826a = true;
            }
            float f10 = this.f7827b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f7828c - f10)) + f10);
            vc.g gVar2 = dVar.f7801b;
            if (gVar2 != null) {
                gVar2.k(animatedFraction);
            }
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.x = floatingActionButton;
        this.f7821y = bVar;
        qc.f fVar = new qc.f();
        pc.f fVar2 = (pc.f) this;
        fVar.a(F, c(new C0079d(fVar2)));
        fVar.a(G, c(new c(fVar2)));
        fVar.a(H, c(new c(fVar2)));
        fVar.a(I, c(new c(fVar2)));
        fVar.a(J, c(new g(fVar2)));
        fVar.a(K, c(new b(fVar2)));
        this.f7815q = floatingActionButton.getRotation();
    }

    public static ValueAnimator c(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(E);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.x.getDrawable();
        if (drawable == null || this.f7817s == 0) {
            return;
        }
        RectF rectF = this.A;
        RectF rectF2 = this.B;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f11 = this.f7817s;
        rectF2.set(0.0f, 0.0f, f11, f11);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f12 = this.f7817s / 2.0f;
        matrix.postScale(f10, f10, f12, f12);
    }

    public final AnimatorSet b(bc.g gVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.x;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        gVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        gVar.f("scale").a(objectAnimatorOfFloat2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new pc.d());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        gVar.f("scale").a(objectAnimatorOfFloat3);
        if (i10 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new pc.d());
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.C;
        a(f12, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new bc.e(), new a(), new Matrix(matrix));
        gVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        fd.b.S(animatorSet, arrayList);
        return animatorSet;
    }

    public float d() {
        throw null;
    }

    public void e(Rect rect) {
        int sizeDimension = this.f7804f ? (this.f7809k - this.x.getSizeDimension()) / 2 : 0;
        float fD = this.f7805g ? d() + this.f7808j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fD));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fD * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    public void g() {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i(int[] iArr) {
        throw null;
    }

    public void j(float f10, float f11, float f12) {
        throw null;
    }

    public final void k() {
        ArrayList<e> arrayList = this.f7820w;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void l(ColorStateList colorStateList) {
        Drawable drawable = this.f7802c;
        if (drawable != null) {
            drawable.setTintList(tc.a.c(colorStateList));
        }
    }

    public final void m(k kVar) {
        this.f7800a = kVar;
        vc.g gVar = this.f7801b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f7802c;
        if (obj instanceof o) {
            ((o) obj).setShapeAppearanceModel(kVar);
        }
        pc.b bVar = this.d;
        if (bVar != null) {
            bVar.f15353o = kVar;
            bVar.invalidateSelf();
        }
    }

    public boolean n() {
        throw null;
    }

    public void o() {
        throw null;
    }

    public final void p() {
        Rect rect = this.f7822z;
        e(rect);
        if (this.f7803e == null) {
            throw new NullPointerException("Didn't initialize content background");
        }
        Drawable insetDrawable = n() ? new InsetDrawable((Drawable) this.f7803e, rect.left, rect.top, rect.right, rect.bottom) : this.f7803e;
        FloatingActionButton.b bVar = (FloatingActionButton.b) this.f7821y;
        bVar.a(insetDrawable);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f7782l.set(i10, i11, i12, i13);
        int i14 = floatingActionButton.f7779i;
        floatingActionButton.setPadding(i10 + i14, i11 + i14, i12 + i14, i13 + i14);
    }
}
