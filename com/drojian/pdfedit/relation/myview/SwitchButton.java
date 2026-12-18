package com.drojian.pdfedit.relation.myview;

import a.i;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes.dex */
public class SwitchButton extends View implements Checkable {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f5630d0 = (int) a(58.0f);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f5631e0 = (int) a(36.0f);
    public float A;
    public Paint B;
    public Paint C;
    public e D;
    public e E;
    public e F;
    public int G;
    public ValueAnimator H;
    public final ArgbEvaluator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public long P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5632a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final a f5633a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5634b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final b f5635b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5636c;
    public final c c0;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5651s;
    public float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f5652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f5653v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f5654w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f5656z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = SwitchButton.f5630d0;
            SwitchButton switchButton = SwitchButton.this;
            int i11 = switchButton.G;
            if (i11 != 0) {
                return;
            }
            if (!(i11 != 0) && switchButton.N) {
                if (switchButton.H.isRunning()) {
                    switchButton.H.cancel();
                }
                switchButton.G = 1;
                e.a(switchButton.E, switchButton.D);
                e.a(switchButton.F, switchButton.D);
                if (switchButton.isChecked()) {
                    e eVar = switchButton.F;
                    int i12 = switchButton.f5645m;
                    eVar.f5661b = i12;
                    eVar.f5660a = switchButton.A;
                    eVar.f5662c = i12;
                } else {
                    e eVar2 = switchButton.F;
                    eVar2.f5661b = switchButton.f5644l;
                    eVar2.f5660a = switchButton.f5656z;
                    eVar2.d = switchButton.d;
                }
                switchButton.H.start();
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SwitchButton switchButton = SwitchButton.this;
            int i10 = switchButton.G;
            if (i10 == 1 || i10 == 3 || i10 == 4) {
                switchButton.D.f5662c = ((Integer) switchButton.I.evaluate(fFloatValue, Integer.valueOf(switchButton.E.f5662c), Integer.valueOf(switchButton.F.f5662c))).intValue();
                e eVar = switchButton.D;
                e eVar2 = switchButton.E;
                float f10 = eVar2.d;
                e eVar3 = switchButton.F;
                eVar.d = i.b(eVar3.d, f10, fFloatValue, f10);
                if (switchButton.G != 1) {
                    float f11 = eVar2.f5660a;
                    eVar.f5660a = i.b(eVar3.f5660a, f11, fFloatValue, f11);
                }
                eVar.f5661b = ((Integer) switchButton.I.evaluate(fFloatValue, Integer.valueOf(eVar2.f5661b), Integer.valueOf(switchButton.F.f5661b))).intValue();
            } else if (i10 == 5) {
                e eVar4 = switchButton.D;
                float f12 = switchButton.E.f5660a;
                float fB = i.b(switchButton.F.f5660a, f12, fFloatValue, f12);
                eVar4.f5660a = fB;
                float f13 = switchButton.f5656z;
                float f14 = (fB - f13) / (switchButton.A - f13);
                eVar4.f5661b = ((Integer) switchButton.I.evaluate(f14, Integer.valueOf(switchButton.f5644l), Integer.valueOf(switchButton.f5645m))).intValue();
                e eVar5 = switchButton.D;
                eVar5.d = switchButton.d * f14;
                eVar5.f5662c = ((Integer) switchButton.I.evaluate(f14, 0, Integer.valueOf(switchButton.f5647o))).intValue();
            }
            switchButton.postInvalidate();
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SwitchButton switchButton = SwitchButton.this;
            int i10 = switchButton.G;
            if (i10 == 1) {
                switchButton.G = 2;
                e eVar = switchButton.D;
                eVar.f5662c = 0;
                eVar.d = switchButton.d;
            } else if (i10 != 3 && i10 != 4 && i10 != 5) {
                return;
            } else {
                switchButton.G = 0;
            }
            switchButton.postInvalidate();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public interface d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f5660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5662c;
        public float d;

        public static void a(e eVar, e eVar2) {
            eVar.getClass();
            eVar.f5660a = eVar2.f5660a;
            eVar.f5661b = eVar2.f5661b;
            eVar.f5662c = eVar2.f5662c;
            eVar.d = eVar2.d;
        }
    }

    public SwitchButton(Context context) {
        super(context);
        new RectF();
        this.G = 0;
        this.I = new ArgbEvaluator();
        this.N = false;
        this.O = false;
        this.f5633a0 = new a();
        this.f5635b0 = new b();
        this.c0 = new c();
        b(context, null);
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new RectF();
        this.G = 0;
        this.I = new ArgbEvaluator();
        this.N = false;
        this.O = false;
        this.f5633a0 = new a();
        this.f5635b0 = new b();
        this.c0 = new c();
        b(context, attributeSet);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new RectF();
        this.G = 0;
        this.I = new ArgbEvaluator();
        this.N = false;
        this.O = false;
        this.f5633a0 = new a();
        this.f5635b0 = new b();
        this.c0 = new c();
        b(context, attributeSet);
    }

    public static float a(float f10) {
        return TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    public static int c(TypedArray typedArray, int i10, int i11) {
        return typedArray == null ? i11 : typedArray.getColor(i10, i11);
    }

    private void setCheckedViewState(e eVar) {
        eVar.d = this.d;
        eVar.f5661b = this.f5645m;
        eVar.f5662c = this.f5647o;
        eVar.f5660a = this.A;
        this.B.setColor(this.f5655y);
    }

    private void setUncheckViewState(e eVar) {
        eVar.d = 0.0f;
        eVar.f5661b = this.f5644l;
        eVar.f5662c = 0;
        eVar.f5660a = this.f5656z;
        this.B.setColor(this.x);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, fd.b.f11345s) : null;
        this.L = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.f5650r = c(typedArrayObtainStyledAttributes, 17, -5592406);
        int iA = (int) a(1.5f);
        if (typedArrayObtainStyledAttributes != null) {
            iA = typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, iA);
        }
        this.f5651s = iA;
        this.t = a(10.0f);
        float fA = a(4.0f);
        if (typedArrayObtainStyledAttributes != null) {
            fA = typedArrayObtainStyledAttributes.getDimension(18, fA);
        }
        this.f5652u = fA;
        this.f5653v = a(4.0f);
        this.f5654w = a(4.0f);
        int iA2 = (int) a(2.5f);
        if (typedArrayObtainStyledAttributes != null) {
            iA2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, iA2);
        }
        this.f5632a = iA2;
        int iA3 = (int) a(1.5f);
        if (typedArrayObtainStyledAttributes != null) {
            iA3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, iA3);
        }
        this.f5634b = iA3;
        this.f5636c = c(typedArrayObtainStyledAttributes, 10, 855638016);
        this.f5644l = c(typedArrayObtainStyledAttributes, 15, -2236963);
        this.f5645m = c(typedArrayObtainStyledAttributes, 4, -11414681);
        int iA4 = (int) a(1.0f);
        if (typedArrayObtainStyledAttributes != null) {
            iA4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, iA4);
        }
        this.f5646n = iA4;
        this.f5647o = c(typedArrayObtainStyledAttributes, 6, -1);
        int iA5 = (int) a(1.0f);
        if (typedArrayObtainStyledAttributes != null) {
            iA5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, iA5);
        }
        this.f5648p = iA5;
        this.f5649q = a(6.0f);
        int iC = c(typedArrayObtainStyledAttributes, 2, -1);
        this.x = c(typedArrayObtainStyledAttributes, 16, iC);
        this.f5655y = c(typedArrayObtainStyledAttributes, 5, iC);
        int i10 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getInt(8, 300) : 300;
        this.J = typedArrayObtainStyledAttributes == null ? false : typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.M = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.f5643k = c(typedArrayObtainStyledAttributes, 0, 0);
        this.K = typedArrayObtainStyledAttributes == null ? true : typedArrayObtainStyledAttributes.getBoolean(9, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.C = new Paint(1);
        Paint paint = new Paint(1);
        this.B = paint;
        paint.setColor(iC);
        if (this.L) {
            this.B.setShadowLayer(this.f5632a, 0.0f, this.f5634b, this.f5636c);
        }
        this.D = new e();
        this.E = new e();
        this.F = new e();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.H = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i10);
        this.H.setRepeatCount(0);
        this.H.addUpdateListener(this.f5635b0);
        this.H.addListener(this.c0);
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
        setLayerType(1, null);
    }

    public final void d() {
        int i10 = this.G;
        boolean z10 = true;
        if (!(i10 == 2)) {
            if (i10 != 1 && i10 != 3) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        }
        if (this.H.isRunning()) {
            this.H.cancel();
        }
        this.G = 3;
        e.a(this.E, this.D);
        if (isChecked()) {
            setCheckedViewState(this.F);
        } else {
            setUncheckViewState(this.F);
        }
        this.H.start();
    }

    public final void e(boolean z10, boolean z11) {
        if (isEnabled()) {
            if (!this.O) {
                this.J = !this.J;
                return;
            }
            if (this.H.isRunning()) {
                this.H.cancel();
            }
            if (!this.K || !z10) {
                this.J = !this.J;
                if (isChecked()) {
                    setCheckedViewState(this.D);
                } else {
                    setUncheckViewState(this.D);
                }
                postInvalidate();
                return;
            }
            this.G = 5;
            e.a(this.E, this.D);
            if (isChecked()) {
                setUncheckViewState(this.F);
            } else {
                setCheckedViewState(this.F);
            }
            this.J = !this.J;
            this.H.start();
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.J;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.C.setStrokeWidth(this.f5646n);
        this.C.setStyle(Paint.Style.FILL);
        this.C.setColor(this.f5643k);
        float f10 = this.f5638f;
        float f11 = this.f5639g;
        float f12 = this.f5640h;
        float f13 = this.f5641i;
        float f14 = this.d;
        canvas.drawRoundRect(f10, f11, f12, f13, f14, f14, this.C);
        this.C.setStyle(Paint.Style.STROKE);
        this.C.setColor(this.f5644l);
        float f15 = this.f5638f;
        float f16 = this.f5639g;
        float f17 = this.f5640h;
        float f18 = this.f5641i;
        float f19 = this.d;
        canvas.drawRoundRect(f15, f16, f17, f18, f19, f19, this.C);
        if (this.M) {
            int i10 = this.f5650r;
            float f20 = this.f5651s;
            float f21 = this.f5640h - this.t;
            float f22 = this.f5642j;
            float f23 = this.f5652u;
            Paint paint = this.C;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(i10);
            paint.setStrokeWidth(f20);
            canvas.drawCircle(f21, f22, f23, paint);
        }
        float f24 = this.D.d * 0.5f;
        this.C.setStyle(Paint.Style.STROKE);
        this.C.setColor(this.D.f5661b);
        this.C.setStrokeWidth((f24 * 2.0f) + this.f5646n);
        float f25 = this.f5638f + f24;
        float f26 = this.f5639g + f24;
        float f27 = this.f5640h - f24;
        float f28 = this.f5641i - f24;
        float f29 = this.d;
        canvas.drawRoundRect(f25, f26, f27, f28, f29, f29, this.C);
        this.C.setStyle(Paint.Style.FILL);
        this.C.setStrokeWidth(1.0f);
        float f30 = this.f5638f;
        float f31 = this.f5639g;
        float f32 = this.d * 2.0f;
        canvas.drawArc(f30, f31, f32 + f30, f32 + f31, 90.0f, 180.0f, true, this.C);
        float f33 = this.f5638f;
        float f34 = this.d;
        float f35 = this.f5639g;
        canvas.drawRect(f33 + f34, f35, this.D.f5660a, (f34 * 2.0f) + f35, this.C);
        if (this.M) {
            int i11 = this.D.f5662c;
            float f36 = this.f5648p;
            float f37 = this.f5638f + this.d;
            float f38 = f37 - this.f5653v;
            float f39 = this.f5642j;
            float f40 = this.f5649q;
            Paint paint2 = this.C;
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(i11);
            paint2.setStrokeWidth(f36);
            canvas.drawLine(f38, f39 - f40, f37 - this.f5654w, f39 + f40, paint2);
        }
        canvas.drawCircle(this.D.f5660a, this.f5642j, this.f5637e, this.B);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(f5630d0, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(f5631e0, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float fMax = Math.max(this.f5632a + this.f5634b, this.f5646n);
        float f10 = i11 - fMax;
        float f11 = i10 - fMax;
        float f12 = (f10 - fMax) * 0.5f;
        this.d = f12;
        this.f5637e = f12 - this.f5646n;
        this.f5638f = fMax;
        this.f5639g = fMax;
        this.f5640h = f11;
        this.f5641i = f10;
        this.f5642j = (f10 + fMax) * 0.5f;
        this.f5656z = fMax + f12;
        this.A = f11 - f12;
        if (isChecked()) {
            setCheckedViewState(this.D);
        } else {
            setUncheckViewState(this.D);
        }
        this.O = true;
        postInvalidate();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        a aVar = this.f5633a0;
        if (actionMasked == 0) {
            this.N = true;
            this.P = System.currentTimeMillis();
            removeCallbacks(aVar);
            postDelayed(aVar, 100L);
        } else if (actionMasked == 1) {
            this.N = false;
            removeCallbacks(aVar);
            if (System.currentTimeMillis() - this.P <= 300) {
                toggle();
            } else {
                int i10 = this.G;
                if (i10 == 2) {
                    boolean z10 = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f;
                    if (z10 == isChecked()) {
                        d();
                    } else {
                        this.J = z10;
                        if (this.H.isRunning()) {
                            this.H.cancel();
                        }
                        this.G = 4;
                        e.a(this.E, this.D);
                        if (isChecked()) {
                            setCheckedViewState(this.F);
                        } else {
                            setUncheckViewState(this.F);
                        }
                        this.H.start();
                    }
                } else {
                    if (i10 == 1 || i10 == 3) {
                        d();
                    }
                }
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            int i11 = this.G;
            if (i11 == 1 || i11 == 3) {
                float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                e eVar = this.D;
                float f10 = this.f5656z;
                eVar.f5660a = i.b(this.A, f10, fMax, f10);
            } else {
                if (i11 == 2) {
                    float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                    e eVar2 = this.D;
                    float f11 = this.f5656z;
                    eVar2.f5660a = i.b(this.A, f11, fMax2, f11);
                    eVar2.f5661b = ((Integer) this.I.evaluate(fMax2, Integer.valueOf(this.f5644l), Integer.valueOf(this.f5645m))).intValue();
                    postInvalidate();
                }
            }
        } else if (actionMasked == 3) {
            this.N = false;
            removeCallbacks(aVar);
            int i12 = this.G;
            if (i12 == 1 || i12 == 3) {
                d();
            } else {
                if (i12 == 2) {
                    d();
                }
            }
        }
        return true;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (z10 == isChecked()) {
            postInvalidate();
        } else {
            e(this.K, false);
        }
    }

    public void setEnableEffect(boolean z10) {
        this.K = z10;
    }

    public void setOnCheckedChangeListener(d dVar) {
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(0, 0, 0, 0);
    }

    public void setShadowEffect(boolean z10) {
        if (this.L == z10) {
            return;
        }
        this.L = z10;
        if (z10) {
            this.B.setShadowLayer(this.f5632a, 0.0f, this.f5634b, this.f5636c);
        } else {
            this.B.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        e(true, true);
    }
}
