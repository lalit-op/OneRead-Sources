package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import v3.m;
import v3.n;
import v3.o;
import v3.p;
import v3.q;
import v3.s;
import v3.t;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements n4.h {
    public static boolean G0;
    public long A;
    public TransitionState A0;
    public float B;
    public final e B0;
    public float C;
    public boolean C0;
    public float D;
    public final RectF D0;
    public long E;
    public View E0;
    public float F;
    public final ArrayList<Integer> F0;
    public boolean G;
    public boolean H;
    public h I;
    public int J;
    public d K;
    public boolean L;
    public final u3.g M;
    public final c N;
    public v3.b O;
    public int P;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f2996a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f2997b0;
    public float c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f2998d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f2999e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f3000f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3001g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ArrayList<MotionHelper> f3002h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ArrayList<MotionHelper> f3003i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ArrayList<h> f3004j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3005k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f3006l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f3007m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3008n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f3009o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3010p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.constraintlayout.motion.widget.a f3011q;
    public int q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Interpolator f3012r;
    public int r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3013s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f3014s0;
    public int t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3015t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3016u;
    public int u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3017v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f3018v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3019w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public float f3020w0;
    public int x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final j3.c f3021x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3022y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f3023y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final HashMap<View, n> f3024z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public g f3025z0;

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f3027a;

        public a(View view) {
            this.f3027a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f3027a.setNestedScrollingEnabled(true);
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3028a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f3028a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3028a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3028a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3028a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class c extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3029a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3030b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3031c;

        public c() {
        }

        @Override // v3.o
        public final float a() {
            return MotionLayout.this.f3013s;
        }

        public final void b(float f10, float f11, float f12) {
            this.f3029a = f10;
            this.f3030b = f11;
            this.f3031c = f12;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = this.f3029a;
            MotionLayout motionLayout = MotionLayout.this;
            if (f11 > 0.0f) {
                float f12 = this.f3031c;
                if (f11 / f12 < f10) {
                    f10 = f11 / f12;
                }
                motionLayout.f3013s = f11 - (f12 * f10);
                return ((f11 * f10) - (((f12 * f10) * f10) / 2.0f)) + this.f3030b;
            }
            float f13 = this.f3031c;
            if ((-f11) / f13 < f10) {
                f10 = (-f11) / f13;
            }
            motionLayout.f3013s = (f13 * f10) + f11;
            return (((f13 * f10) * f10) / 2.0f) + (f11 * f10) + this.f3030b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f3032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f3033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f3034c;
        public Path d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f3035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f3036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f3037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Paint f3038h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Paint f3039i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f3040j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3041k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final Rect f3042l = new Rect();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f3043m = 1;

        public d() {
            Paint paint = new Paint();
            this.f3035e = paint;
            paint.setAntiAlias(true);
            paint.setColor(-21965);
            paint.setStrokeWidth(2.0f);
            paint.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f3036f = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(-2067046);
            paint2.setStrokeWidth(2.0f);
            paint2.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f3037g = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(-13391360);
            paint3.setStrokeWidth(2.0f);
            paint3.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f3038h = paint4;
            paint4.setAntiAlias(true);
            paint4.setColor(-13391360);
            paint4.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f3040j = new float[8];
            Paint paint5 = new Paint();
            this.f3039i = paint5;
            paint5.setAntiAlias(true);
            paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
            this.f3034c = new float[100];
            this.f3033b = new int[50];
        }

        public final void a(Canvas canvas, int i10, int i11, n nVar) {
            int width;
            int height;
            Paint paint = this.f3037g;
            int[] iArr = this.f3033b;
            int i12 = 4;
            if (i10 == 4) {
                boolean z10 = false;
                boolean z11 = false;
                for (int i13 = 0; i13 < this.f3041k; i13++) {
                    int i14 = iArr[i13];
                    if (i14 == 1) {
                        z10 = true;
                    }
                    if (i14 == 2) {
                        z11 = true;
                    }
                }
                if (z10) {
                    float[] fArr = this.f3032a;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], paint);
                }
                if (z11) {
                    b(canvas);
                }
            }
            if (i10 == 2) {
                float[] fArr2 = this.f3032a;
                canvas.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], paint);
            }
            if (i10 == 3) {
                b(canvas);
            }
            canvas.drawLines(this.f3032a, this.f3035e);
            View view = nVar.f16942a;
            if (view != null) {
                width = view.getWidth();
                height = nVar.f16942a.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i15 = 1;
            while (i15 < i11 - 1) {
                if (i10 == i12 && iArr[i15 - 1] == 0) {
                    i15 = i15;
                } else {
                    int i16 = i15 * 2;
                    float[] fArr3 = this.f3034c;
                    float f10 = fArr3[i16];
                    float f11 = fArr3[i16 + 1];
                    this.d.reset();
                    this.d.moveTo(f10, f11 + 10.0f);
                    this.d.lineTo(f10 + 10.0f, f11);
                    this.d.lineTo(f10, f11 - 10.0f);
                    this.d.lineTo(f10 - 10.0f, f11);
                    this.d.close();
                    int i17 = i15 - 1;
                    nVar.f16959s.get(i17);
                    Paint paint2 = this.f3039i;
                    if (i10 == i12) {
                        int i18 = iArr[i17];
                        if (i18 == 1) {
                            d(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i18 == 2) {
                            c(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else {
                            if (i18 == 3) {
                                e(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.d, paint2);
                        }
                        canvas.drawPath(this.d, paint2);
                    } else {
                        paint2 = paint2;
                        f11 = f11;
                        f10 = f10;
                        i15 = i15;
                    }
                    if (i10 == 2) {
                        d(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 3) {
                        c(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 6) {
                        e(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.d, paint2);
                }
                i15++;
                i12 = 4;
            }
            float[] fArr4 = this.f3032a;
            if (fArr4.length > 1) {
                float f12 = fArr4[0];
                float f13 = fArr4[1];
                Paint paint3 = this.f3036f;
                canvas.drawCircle(f12, f13, 8.0f, paint3);
                float[] fArr5 = this.f3032a;
                canvas.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint3);
            }
        }

        public final void b(Canvas canvas) {
            float[] fArr = this.f3032a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            float fMin = Math.min(f10, f12);
            float fMax = Math.max(f11, f13);
            float fMax2 = Math.max(f10, f12);
            float fMax3 = Math.max(f11, f13);
            Paint paint = this.f3037g;
            canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), paint);
        }

        public final void c(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f3032a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            Paint paint = this.f3038h;
            f(str, paint);
            Rect rect = this.f3042l;
            canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f11 - 20.0f, paint);
            float fMin3 = Math.min(f12, f14);
            Paint paint2 = this.f3037g;
            canvas.drawLine(f10, f11, fMin3, f11, paint2);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            f(str2, paint);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), paint2);
        }

        public final void d(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f3032a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f11 - f13) * f17) + ((f10 - f12) * f16)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            Paint paint = this.f3038h;
            f(str, paint);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f3042l.width() / 2), -20.0f, paint);
            canvas.drawLine(f10, f11, f19, f20, this.f3037g);
        }

        public final void e(Canvas canvas, float f10, float f11, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder("");
            MotionLayout motionLayout = MotionLayout.this;
            sb2.append(((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (motionLayout.getWidth() - i10))) + 0.5d)) / 100.0f);
            String string = sb2.toString();
            Paint paint = this.f3038h;
            f(string, paint);
            Rect rect = this.f3042l;
            canvas.drawText(string, ((f10 / 2.0f) - (rect.width() / 2)) + 0.0f, f11 - 20.0f, paint);
            float fMin = Math.min(0.0f, 1.0f);
            Paint paint2 = this.f3037g;
            canvas.drawLine(f10, f11, fMin, f11, paint2);
            String str = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (motionLayout.getHeight() - i11))) + 0.5d)) / 100.0f);
            f(str, paint);
            canvas.drawText(str, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), paint2);
        }

        public final void f(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f3042l);
        }
    }

    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.constraintlayout.solver.widgets.d f3045a = new androidx.constraintlayout.solver.widgets.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.constraintlayout.solver.widgets.d f3046b = new androidx.constraintlayout.solver.widgets.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.constraintlayout.widget.a f3047c = null;
        public androidx.constraintlayout.widget.a d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3049f;

        public e() {
        }

        public static void b(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.solver.widgets.d dVar2) {
            ConstraintWidget bVar;
            ArrayList<ConstraintWidget> arrayList = dVar.f18703h0;
            HashMap<ConstraintWidget, ConstraintWidget> map = new HashMap<>();
            map.put(dVar, dVar2);
            dVar2.f18703h0.clear();
            dVar2.i(dVar, map);
            for (ConstraintWidget constraintWidget : arrayList) {
                if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
                    bVar = new androidx.constraintlayout.solver.widgets.a();
                } else if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
                    bVar = new androidx.constraintlayout.solver.widgets.f();
                } else if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.e) {
                    bVar = new androidx.constraintlayout.solver.widgets.e();
                } else {
                    bVar = constraintWidget instanceof x3.a ? new x3.b() : new ConstraintWidget();
                }
                dVar2.f18703h0.add(bVar);
                ConstraintWidget constraintWidget2 = bVar.K;
                if (constraintWidget2 != null) {
                    ((x3.c) constraintWidget2).f18703h0.remove(bVar);
                    bVar.K = null;
                }
                bVar.K = dVar2;
                map.put(constraintWidget, bVar);
            }
            for (ConstraintWidget constraintWidget3 : arrayList) {
                map.get(constraintWidget3).i(constraintWidget3, map);
            }
        }

        public static ConstraintWidget c(androidx.constraintlayout.solver.widgets.d dVar, View view) {
            if (dVar.W == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> arrayList = dVar.f18703h0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = arrayList.get(i10);
                if (constraintWidget.W == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public final void a() {
            int i10;
            HashMap<View, n> map;
            MotionLayout motionLayout = MotionLayout.this;
            int childCount = motionLayout.getChildCount();
            HashMap<View, n> map2 = motionLayout.f3024z;
            map2.clear();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = motionLayout.getChildAt(i12);
                map2.put(childAt, new n(childAt));
            }
            while (i11 < childCount) {
                View childAt2 = motionLayout.getChildAt(i11);
                n nVar = map2.get(childAt2);
                if (nVar == null) {
                    i10 = childCount;
                    map = map2;
                } else {
                    if (this.f3047c != null) {
                        ConstraintWidget constraintWidgetC = c(this.f3045a, childAt2);
                        if (constraintWidgetC != null) {
                            androidx.constraintlayout.widget.a aVar = this.f3047c;
                            p pVar = nVar.d;
                            pVar.f16968c = 0.0f;
                            pVar.d = 0.0f;
                            nVar.e(pVar);
                            float fP = constraintWidgetC.p();
                            float fQ = constraintWidgetC.q();
                            i10 = childCount;
                            float fO = constraintWidgetC.o();
                            map = map2;
                            float fM = constraintWidgetC.m();
                            pVar.f16969e = fP;
                            pVar.f16970f = fQ;
                            pVar.f16971g = fO;
                            pVar.f16972h = fM;
                            androidx.constraintlayout.widget.a.C0021a c0021aG = aVar.g(nVar.f16943b);
                            pVar.a(c0021aG);
                            nVar.f16950j = c0021aG.f3449c.f3490f;
                            nVar.f16946f.c(constraintWidgetC, aVar, nVar.f16943b);
                        } else {
                            i10 = childCount;
                            map = map2;
                            if (motionLayout.J != 0) {
                                Log.e("MotionLayout", v3.a.a() + "no widget for  " + v3.a.c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    } else {
                        i10 = childCount;
                        map = map2;
                    }
                    if (this.d != null) {
                        ConstraintWidget constraintWidgetC2 = c(this.f3046b, childAt2);
                        if (constraintWidgetC2 != null) {
                            androidx.constraintlayout.widget.a aVar2 = this.d;
                            p pVar2 = nVar.f16945e;
                            pVar2.f16968c = 1.0f;
                            pVar2.d = 1.0f;
                            nVar.e(pVar2);
                            float fP2 = constraintWidgetC2.p();
                            float fQ2 = constraintWidgetC2.q();
                            float fO2 = constraintWidgetC2.o();
                            float fM2 = constraintWidgetC2.m();
                            pVar2.f16969e = fP2;
                            pVar2.f16970f = fQ2;
                            pVar2.f16971g = fO2;
                            pVar2.f16972h = fM2;
                            pVar2.a(aVar2.g(nVar.f16943b));
                            nVar.f16947g.c(constraintWidgetC2, aVar2, nVar.f16943b);
                        } else if (motionLayout.J != 0) {
                            Log.e("MotionLayout", v3.a.a() + "no widget for  " + v3.a.c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
                i11++;
                childCount = i10;
                map2 = map;
            }
        }

        public final void d(androidx.constraintlayout.widget.a aVar, androidx.constraintlayout.widget.a aVar2) {
            this.f3047c = aVar;
            this.d = aVar2;
            this.f3045a = new androidx.constraintlayout.solver.widgets.d();
            androidx.constraintlayout.solver.widgets.d dVar = new androidx.constraintlayout.solver.widgets.d();
            this.f3046b = dVar;
            androidx.constraintlayout.solver.widgets.d dVar2 = this.f3045a;
            boolean z10 = MotionLayout.G0;
            MotionLayout motionLayout = MotionLayout.this;
            androidx.constraintlayout.solver.widgets.d dVar3 = motionLayout.f3373c;
            y3.b.InterfaceC0220b interfaceC0220b = dVar3.f3261k0;
            dVar2.f3261k0 = interfaceC0220b;
            dVar2.f3260j0.f18863f = interfaceC0220b;
            y3.b.InterfaceC0220b interfaceC0220b2 = dVar3.f3261k0;
            dVar.f3261k0 = interfaceC0220b2;
            dVar.f3260j0.f18863f = interfaceC0220b2;
            dVar2.f18703h0.clear();
            this.f3046b.f18703h0.clear();
            androidx.constraintlayout.solver.widgets.d dVar4 = this.f3045a;
            androidx.constraintlayout.solver.widgets.d dVar5 = motionLayout.f3373c;
            b(dVar5, dVar4);
            b(dVar5, this.f3046b);
            if (motionLayout.D > 0.5d) {
                if (aVar != null) {
                    f(this.f3045a, aVar);
                }
                f(this.f3046b, aVar2);
            } else {
                f(this.f3046b, aVar2);
                if (aVar != null) {
                    f(this.f3045a, aVar);
                }
            }
            this.f3045a.f3262l0 = motionLayout.e();
            this.f3045a.I();
            this.f3046b.f3262l0 = motionLayout.e();
            this.f3046b.I();
            ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.solver.widgets.d dVar6 = this.f3045a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar6.z(dimensionBehaviour);
                    this.f3046b.z(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.solver.widgets.d dVar7 = this.f3045a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar7.A(dimensionBehaviour2);
                    this.f3046b.A(dimensionBehaviour2);
                }
            }
        }

        public final void e() {
            MotionLayout motionLayout = MotionLayout.this;
            int i10 = motionLayout.f3019w;
            int i11 = motionLayout.x;
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            motionLayout.u0 = mode;
            motionLayout.f3018v0 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            if (motionLayout.f3016u == motionLayout.getStartState()) {
                motionLayout.h(this.f3046b, optimizationLevel, i10, i11);
                if (this.f3047c != null) {
                    motionLayout.h(this.f3045a, optimizationLevel, i10, i11);
                }
            } else {
                if (this.f3047c != null) {
                    motionLayout.h(this.f3045a, optimizationLevel, i10, i11);
                }
                motionLayout.h(this.f3046b, optimizationLevel, i10, i11);
            }
            int i12 = 0;
            boolean z10 = true;
            if (((motionLayout.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                motionLayout.u0 = mode;
                motionLayout.f3018v0 = mode2;
                if (motionLayout.f3016u == motionLayout.getStartState()) {
                    motionLayout.h(this.f3046b, optimizationLevel, i10, i11);
                    if (this.f3047c != null) {
                        motionLayout.h(this.f3045a, optimizationLevel, i10, i11);
                    }
                } else {
                    if (this.f3047c != null) {
                        motionLayout.h(this.f3045a, optimizationLevel, i10, i11);
                    }
                    motionLayout.h(this.f3046b, optimizationLevel, i10, i11);
                }
                motionLayout.q0 = this.f3045a.o();
                motionLayout.r0 = this.f3045a.m();
                motionLayout.f3014s0 = this.f3046b.o();
                int iM = this.f3046b.m();
                motionLayout.f3015t0 = iM;
                motionLayout.f3010p0 = (motionLayout.q0 == motionLayout.f3014s0 && motionLayout.r0 == iM) ? false : true;
            }
            int i13 = motionLayout.q0;
            int i14 = motionLayout.r0;
            int i15 = motionLayout.u0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) ((motionLayout.f3020w0 * (motionLayout.f3014s0 - i13)) + i13);
            }
            int i16 = i13;
            int i17 = motionLayout.f3018v0;
            int i18 = (i17 == Integer.MIN_VALUE || i17 == 0) ? (int) ((motionLayout.f3020w0 * (motionLayout.f3015t0 - i14)) + i14) : i14;
            androidx.constraintlayout.solver.widgets.d dVar = this.f3045a;
            motionLayout.g(i10, i11, i16, i18, dVar.u0 || this.f3046b.u0, dVar.f3269v0 || this.f3046b.f3269v0);
            int childCount = motionLayout.getChildCount();
            motionLayout.B0.a();
            motionLayout.H = true;
            int width = motionLayout.getWidth();
            int height = motionLayout.getHeight();
            androidx.constraintlayout.motion.widget.a.b bVar = motionLayout.f3011q.f3059c;
            int i19 = bVar != null ? bVar.f3088p : -1;
            HashMap<View, n> map = motionLayout.f3024z;
            if (i19 != -1) {
                for (int i20 = 0; i20 < childCount; i20++) {
                    n nVar = map.get(motionLayout.getChildAt(i20));
                    if (nVar != null) {
                        nVar.f16964z = i19;
                    }
                }
            }
            for (int i21 = 0; i21 < childCount; i21++) {
                n nVar2 = map.get(motionLayout.getChildAt(i21));
                if (nVar2 != null) {
                    motionLayout.f3011q.e(nVar2);
                    nVar2.f(width, height, motionLayout.getNanoTime());
                }
            }
            androidx.constraintlayout.motion.widget.a.b bVar2 = motionLayout.f3011q.f3059c;
            float f10 = bVar2 != null ? bVar2.f3081i : 0.0f;
            if (f10 != 0.0f) {
                boolean z11 = ((double) f10) < 0.0d;
                float fAbs = Math.abs(f10);
                float fMin = Float.MAX_VALUE;
                float fMax = -3.4028235E38f;
                int i22 = 0;
                float fMin2 = Float.MAX_VALUE;
                float fMax2 = -3.4028235E38f;
                while (true) {
                    if (i22 >= childCount) {
                        z10 = false;
                        break;
                    }
                    n nVar3 = map.get(motionLayout.getChildAt(i22));
                    if (!Float.isNaN(nVar3.f16950j)) {
                        break;
                    }
                    p pVar = nVar3.f16945e;
                    float f11 = pVar.f16969e;
                    float f12 = pVar.f16970f;
                    float f13 = z11 ? f12 - f11 : f12 + f11;
                    fMin2 = Math.min(fMin2, f13);
                    fMax2 = Math.max(fMax2, f13);
                    i22++;
                }
                if (!z10) {
                    while (i12 < childCount) {
                        n nVar4 = map.get(motionLayout.getChildAt(i12));
                        p pVar2 = nVar4.f16945e;
                        float f14 = pVar2.f16969e;
                        float f15 = pVar2.f16970f;
                        float f16 = z11 ? f15 - f14 : f15 + f14;
                        nVar4.f16952l = 1.0f / (1.0f - fAbs);
                        nVar4.f16951k = fAbs - (((f16 - fMin2) * fAbs) / (fMax2 - fMin2));
                        i12++;
                    }
                    return;
                }
                for (int i23 = 0; i23 < childCount; i23++) {
                    n nVar5 = map.get(motionLayout.getChildAt(i23));
                    if (!Float.isNaN(nVar5.f16950j)) {
                        fMin = Math.min(fMin, nVar5.f16950j);
                        fMax = Math.max(fMax, nVar5.f16950j);
                    }
                }
                while (i12 < childCount) {
                    n nVar6 = map.get(motionLayout.getChildAt(i12));
                    if (!Float.isNaN(nVar6.f16950j)) {
                        nVar6.f16952l = 1.0f / (1.0f - fAbs);
                        float f17 = nVar6.f16950j;
                        nVar6.f16951k = fAbs - (z11 ? ((fMax - f17) / (fMax - fMin)) * fAbs : ((f17 - fMin) * fAbs) / (fMax - fMin));
                    }
                    i12++;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void f(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.widget.a aVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.a aVar2 = new Constraints.a();
            sparseArray.clear();
            sparseArray.put(0, dVar);
            MotionLayout motionLayout = MotionLayout.this;
            sparseArray.put(motionLayout.getId(), dVar);
            for (ConstraintWidget constraintWidget : dVar.f18703h0) {
                sparseArray.put(((View) constraintWidget.W).getId(), constraintWidget);
            }
            for (ConstraintWidget constraintWidget2 : dVar.f18703h0) {
                View view = (View) constraintWidget2.W;
                int id2 = view.getId();
                HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map = aVar.f3446c;
                if (map.containsKey(Integer.valueOf(id2))) {
                    map.get(Integer.valueOf(id2)).a(aVar2);
                }
                constraintWidget2.B(aVar.g(view.getId()).d.f3457c);
                constraintWidget2.y(aVar.g(view.getId()).d.d);
                if (view instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) view;
                    int id3 = constraintHelper.getId();
                    HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map2 = aVar.f3446c;
                    if (map2.containsKey(Integer.valueOf(id3))) {
                        androidx.constraintlayout.widget.a.C0021a c0021a = map2.get(Integer.valueOf(id3));
                        if (constraintWidget2 instanceof x3.b) {
                            constraintHelper.l(c0021a, (x3.b) constraintWidget2, aVar2, sparseArray);
                        }
                    }
                    if (view instanceof Barrier) {
                        ((Barrier) view).p();
                    }
                }
                aVar2.resolveLayoutDirection(motionLayout.getLayoutDirection());
                MotionLayout motionLayout2 = MotionLayout.this;
                boolean z10 = MotionLayout.G0;
                motionLayout2.a(false, view, constraintWidget2, aVar2, sparseArray);
                constraintWidget2.X = aVar.g(view.getId()).f3448b.f3494c == 1 ? view.getVisibility() : aVar.g(view.getId()).f3448b.f3493b;
            }
            for (ConstraintWidget constraintWidget3 : dVar.f18703h0) {
                if (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.h) {
                    ConstraintHelper constraintHelper2 = (ConstraintHelper) constraintWidget3.W;
                    x3.a aVar3 = (x3.a) constraintWidget3;
                    constraintHelper2.getClass();
                    aVar3.b();
                    for (int i10 = 0; i10 < constraintHelper2.f3365b; i10++) {
                        aVar3.a(sparseArray.get(constraintHelper2.f3364a[i10]));
                    }
                    androidx.constraintlayout.solver.widgets.h hVar = (androidx.constraintlayout.solver.widgets.h) aVar3;
                    for (int i11 = 0; i11 < hVar.f18702i0; i11++) {
                        ConstraintWidget constraintWidget4 = hVar.f18701h0[i11];
                    }
                }
            }
        }
    }

    public static class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f3051b = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public VelocityTracker f3052a;
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3053a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3054b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3055c = -1;
        public int d = -1;

        public g() {
        }

        public final void a() {
            androidx.constraintlayout.widget.a aVar;
            int i10 = this.f3055c;
            MotionLayout motionLayout = MotionLayout.this;
            if (i10 != -1 || this.d != -1) {
                if (i10 == -1) {
                    motionLayout.B(this.d);
                } else {
                    int i11 = this.d;
                    if (i11 == -1) {
                        motionLayout.setState(TransitionState.SETUP);
                        motionLayout.f3016u = i10;
                        motionLayout.t = -1;
                        motionLayout.f3017v = -1;
                        z3.a aVar2 = motionLayout.f3380k;
                        if (aVar2 != null) {
                            float f10 = -1;
                            int i12 = aVar2.f19687b;
                            SparseArray<z3.a.C0241a> sparseArray = aVar2.d;
                            int i13 = 0;
                            if (i12 == i10) {
                                z3.a.C0241a c0241aValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i12);
                                int i14 = aVar2.f19688c;
                                if (i14 == -1 || !c0241aValueAt.f19691b.get(i14).a(f10, f10)) {
                                    while (true) {
                                        ArrayList<z3.a.b> arrayList = c0241aValueAt.f19691b;
                                        if (i13 >= arrayList.size()) {
                                            i13 = -1;
                                            break;
                                        } else if (arrayList.get(i13).a(f10, f10)) {
                                            break;
                                        } else {
                                            i13++;
                                        }
                                    }
                                    if (aVar2.f19688c != i13) {
                                        ArrayList<z3.a.b> arrayList2 = c0241aValueAt.f19691b;
                                        aVar = i13 == -1 ? null : arrayList2.get(i13).f19697f;
                                        if (i13 != -1) {
                                            int i15 = arrayList2.get(i13).f19696e;
                                        }
                                        if (aVar != null) {
                                            aVar2.f19688c = i13;
                                            aVar.b(aVar2.f19686a);
                                        }
                                    }
                                }
                            } else {
                                aVar2.f19687b = i10;
                                z3.a.C0241a c0241a = sparseArray.get(i10);
                                while (true) {
                                    ArrayList<z3.a.b> arrayList3 = c0241a.f19691b;
                                    if (i13 >= arrayList3.size()) {
                                        i13 = -1;
                                        break;
                                    } else if (arrayList3.get(i13).a(f10, f10)) {
                                        break;
                                    } else {
                                        i13++;
                                    }
                                }
                                ArrayList<z3.a.b> arrayList4 = c0241a.f19691b;
                                androidx.constraintlayout.widget.a aVar3 = i13 == -1 ? c0241a.d : arrayList4.get(i13).f19697f;
                                if (i13 != -1) {
                                    int i16 = arrayList4.get(i13).f19696e;
                                }
                                if (aVar3 == null) {
                                    Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =-1.0, -1.0");
                                } else {
                                    aVar = aVar3;
                                    aVar2.f19688c = i13;
                                    aVar.b(aVar2.f19686a);
                                }
                            }
                        } else {
                            androidx.constraintlayout.motion.widget.a aVar4 = motionLayout.f3011q;
                            if (aVar4 != null) {
                                aVar4.b(i10).b(motionLayout);
                            }
                        }
                    } else {
                        motionLayout.z(i10, i11);
                    }
                }
                motionLayout.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f3054b)) {
                if (Float.isNaN(this.f3053a)) {
                    return;
                }
                motionLayout.setProgress(this.f3053a);
                return;
            }
            float f11 = this.f3053a;
            float f12 = this.f3054b;
            if (motionLayout.isAttachedToWindow()) {
                motionLayout.setProgress(f11);
                motionLayout.setState(TransitionState.MOVING);
                motionLayout.f3013s = f12;
                motionLayout.p(1.0f);
            } else {
                if (motionLayout.f3025z0 == null) {
                    motionLayout.f3025z0 = motionLayout.new g();
                }
                g gVar = motionLayout.f3025z0;
                gVar.f3053a = f11;
                gVar.f3054b = f12;
            }
            this.f3053a = Float.NaN;
            this.f3054b = Float.NaN;
            this.f3055c = -1;
            this.d = -1;
        }
    }

    public interface h {
        void a();

        void b();

        void c();

        void d();
    }

    public MotionLayout(Context context) {
        super(context);
        this.f3013s = 0.0f;
        this.t = -1;
        this.f3016u = -1;
        this.f3017v = -1;
        this.f3019w = 0;
        this.x = 0;
        this.f3022y = true;
        this.f3024z = new HashMap<>();
        this.A = 0L;
        this.B = 1.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.F = 0.0f;
        this.H = false;
        this.J = 0;
        this.L = false;
        this.M = new u3.g();
        this.N = new c();
        this.f2997b0 = false;
        this.f3001g0 = false;
        this.f3002h0 = null;
        this.f3003i0 = null;
        this.f3004j0 = null;
        this.f3005k0 = 0;
        this.f3006l0 = -1L;
        this.f3007m0 = 0.0f;
        this.f3008n0 = 0;
        this.f3009o0 = 0.0f;
        this.f3010p0 = false;
        this.f3021x0 = new j3.c();
        this.f3023y0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new e();
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = new ArrayList<>();
        v(null);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3013s = 0.0f;
        this.t = -1;
        this.f3016u = -1;
        this.f3017v = -1;
        this.f3019w = 0;
        this.x = 0;
        this.f3022y = true;
        this.f3024z = new HashMap<>();
        this.A = 0L;
        this.B = 1.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.F = 0.0f;
        this.H = false;
        this.J = 0;
        this.L = false;
        this.M = new u3.g();
        this.N = new c();
        this.f2997b0 = false;
        this.f3001g0 = false;
        this.f3002h0 = null;
        this.f3003i0 = null;
        this.f3004j0 = null;
        this.f3005k0 = 0;
        this.f3006l0 = -1L;
        this.f3007m0 = 0.0f;
        this.f3008n0 = 0;
        this.f3009o0 = 0.0f;
        this.f3010p0 = false;
        this.f3021x0 = new j3.c();
        this.f3023y0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new e();
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = new ArrayList<>();
        v(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3013s = 0.0f;
        this.t = -1;
        this.f3016u = -1;
        this.f3017v = -1;
        this.f3019w = 0;
        this.x = 0;
        this.f3022y = true;
        this.f3024z = new HashMap<>();
        this.A = 0L;
        this.B = 1.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.F = 0.0f;
        this.H = false;
        this.J = 0;
        this.L = false;
        this.M = new u3.g();
        this.N = new c();
        this.f2997b0 = false;
        this.f3001g0 = false;
        this.f3002h0 = null;
        this.f3003i0 = null;
        this.f3004j0 = null;
        this.f3005k0 = 0;
        this.f3006l0 = -1L;
        this.f3007m0 = 0.0f;
        this.f3008n0 = 0;
        this.f3009o0 = 0.0f;
        this.f3010p0 = false;
        this.f3021x0 = new j3.c();
        this.f3023y0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new e();
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = new ArrayList<>();
        v(attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    public final void A(int i10, float f10, float f11) {
        androidx.constraintlayout.motion.widget.b bVar;
        androidx.constraintlayout.motion.widget.b bVar2;
        float f12 = f10;
        if (this.f3011q == null || this.D == f12) {
            return;
        }
        boolean z10 = true;
        this.L = true;
        this.A = getNanoTime();
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        androidx.constraintlayout.motion.widget.a.b bVar3 = aVar.f3059c;
        float f13 = (bVar3 != null ? bVar3.f3080h : aVar.f3065j) / 1000.0f;
        this.B = f13;
        this.F = f12;
        this.H = true;
        u3.g gVar = this.M;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 == 4) {
                float f14 = this.D;
                float f15 = this.f3011q.f();
                c cVar = this.N;
                cVar.b(f11, f14, f15);
                this.f3012r = cVar;
            } else if (i10 == 5) {
                float f16 = this.D;
                float f17 = aVar.f();
                if (f11 > 0.0f) {
                    float f18 = f11 / f17;
                    if (((f11 * f18) - (((f17 * f18) * f18) / 2.0f)) + f16 <= 1.0f) {
                        z10 = false;
                    }
                } else {
                    float f19 = (-f11) / f17;
                    if ((((f17 * f19) * f19) / 2.0f) + (f11 * f19) + f16 >= 0.0f) {
                        z10 = false;
                    }
                }
                if (z10) {
                    float f110 = this.D;
                    float f111 = this.f3011q.f();
                    c cVar2 = this.N;
                    cVar2.b(f11, f110, f111);
                    this.f3012r = cVar2;
                } else {
                    u3.g gVar2 = this.M;
                    float f20 = this.D;
                    float f21 = this.B;
                    float f22 = this.f3011q.f();
                    androidx.constraintlayout.motion.widget.a.b bVar4 = this.f3011q.f3059c;
                    gVar2.b(f20, f10, f11, f21, f22, (bVar4 == null || (bVar2 = bVar4.f3084l) == null) ? 0.0f : bVar2.f3110p);
                    this.f3013s = 0.0f;
                }
            }
            this.G = false;
            this.A = getNanoTime();
            invalidate();
        }
        if (i10 == 1) {
            f12 = 0.0f;
        } else if (i10 == 2) {
            f12 = 1.0f;
        }
        float f23 = this.D;
        float f24 = aVar.f();
        androidx.constraintlayout.motion.widget.a.b bVar5 = this.f3011q.f3059c;
        gVar.b(f23, f12, f11, f13, f24, (bVar5 == null || (bVar = bVar5.f3084l) == null) ? 0.0f : bVar.f3110p);
        int i11 = this.f3016u;
        this.F = f12;
        this.f3016u = i11;
        this.f3012r = gVar;
        this.G = false;
        this.A = getNanoTime();
        invalidate();
    }

    public final void B(int i10) {
        z3.d dVar;
        if (!isAttachedToWindow()) {
            if (this.f3025z0 == null) {
                this.f3025z0 = new g();
            }
            this.f3025z0.d = i10;
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null && (dVar = aVar.f3058b) != null) {
            int i11 = this.f3016u;
            float f10 = -1;
            z3.d.a aVar2 = dVar.f19699b.get(i10);
            if (aVar2 != null) {
                ArrayList<z3.d.b> arrayList = aVar2.f19701b;
                int i12 = aVar2.f19702c;
                if (f10 != -1.0f && f10 != -1.0f) {
                    Iterator<z3.d.b> it = arrayList.iterator();
                    z3.d.b bVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (bVar != null) {
                                i11 = bVar.f19706e;
                                break;
                            } else {
                                i11 = i12;
                                break;
                            }
                        }
                        z3.d.b next = it.next();
                        if (next.a(f10, f10)) {
                            if (i11 == next.f19706e) {
                                break;
                            } else {
                                bVar = next;
                            }
                        }
                    }
                } else if (i12 != i11) {
                    Iterator<z3.d.b> it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            i11 = i12;
                            break;
                        }
                    } while (i11 != it2.next().f19706e);
                }
            } else {
                i11 = i10;
            }
            if (i11 != -1) {
                i10 = i11;
            }
        }
        int i13 = this.f3016u;
        if (i13 == i10) {
            return;
        }
        if (this.t == i10) {
            p(0.0f);
            return;
        }
        if (this.f3017v == i10) {
            p(1.0f);
            return;
        }
        this.f3017v = i10;
        if (i13 != -1) {
            z(i13, i10);
            p(1.0f);
            this.D = 0.0f;
            p(1.0f);
            return;
        }
        this.L = false;
        this.F = 1.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = getNanoTime();
        this.A = getNanoTime();
        this.G = false;
        this.f3012r = null;
        androidx.constraintlayout.motion.widget.a aVar3 = this.f3011q;
        androidx.constraintlayout.motion.widget.a.b bVar2 = aVar3.f3059c;
        this.B = (bVar2 != null ? bVar2.f3080h : aVar3.f3065j) / 1000.0f;
        this.t = -1;
        aVar3.k(-1, this.f3017v);
        this.f3011q.g();
        int childCount = getChildCount();
        HashMap<View, n> map = this.f3024z;
        map.clear();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            map.put(childAt, new n(childAt));
        }
        this.H = true;
        androidx.constraintlayout.widget.a aVarB = this.f3011q.b(i10);
        e eVar = this.B0;
        eVar.d(null, aVarB);
        y();
        eVar.a();
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            n nVar = map.get(childAt2);
            if (nVar != null) {
                p pVar = nVar.d;
                pVar.f16968c = 0.0f;
                pVar.d = 0.0f;
                float x = childAt2.getX();
                float y7 = childAt2.getY();
                float width = childAt2.getWidth();
                float height = childAt2.getHeight();
                pVar.f16969e = x;
                pVar.f16970f = y7;
                pVar.f16971g = width;
                pVar.f16972h = height;
                m mVar = nVar.f16946f;
                mVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                mVar.f16928c = childAt2.getVisibility();
                mVar.f16926a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                mVar.d = childAt2.getElevation();
                mVar.f16929e = childAt2.getRotation();
                mVar.f16930f = childAt2.getRotationX();
                mVar.f16931g = childAt2.getRotationY();
                mVar.f16932h = childAt2.getScaleX();
                mVar.f16933i = childAt2.getScaleY();
                mVar.f16934j = childAt2.getPivotX();
                mVar.f16935k = childAt2.getPivotY();
                mVar.f16936l = childAt2.getTranslationX();
                mVar.f16937m = childAt2.getTranslationY();
                mVar.f16938n = childAt2.getTranslationZ();
            }
        }
        int width2 = getWidth();
        int height2 = getHeight();
        for (int i16 = 0; i16 < childCount; i16++) {
            n nVar2 = map.get(getChildAt(i16));
            this.f3011q.e(nVar2);
            nVar2.f(width2, height2, getNanoTime());
        }
        androidx.constraintlayout.motion.widget.a.b bVar3 = this.f3011q.f3059c;
        float f11 = bVar3 != null ? bVar3.f3081i : 0.0f;
        if (f11 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i17 = 0; i17 < childCount; i17++) {
                p pVar2 = map.get(getChildAt(i17)).f16945e;
                float f12 = pVar2.f16970f + pVar2.f16969e;
                fMin = Math.min(fMin, f12);
                fMax = Math.max(fMax, f12);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                n nVar3 = map.get(getChildAt(i18));
                p pVar3 = nVar3.f16945e;
                float f13 = pVar3.f16969e;
                float f14 = pVar3.f16970f;
                nVar3.f16952l = 1.0f / (1.0f - f11);
                nVar3.f16951k = f11 - ((((f13 + f14) - fMin) * f11) / (fMax - fMin));
            }
        }
        this.C = 0.0f;
        this.D = 0.0f;
        this.H = true;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:109:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:120:0x0300  */
    /* JADX WARN: Code duplicated, block: B:122:0x0314  */
    /* JADX WARN: Code duplicated, block: B:125:0x0324  */
    /* JADX WARN: Code duplicated, block: B:127:0x032b  */
    /* JADX WARN: Code duplicated, block: B:128:0x032f  */
    /* JADX WARN: Code duplicated, block: B:131:0x033c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0346 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0348  */
    /* JADX WARN: Code duplicated, block: B:135:0x0353  */
    /* JADX WARN: Code duplicated, block: B:136:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0361  */
    /* JADX WARN: Code duplicated, block: B:179:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x02f3 A[SYNTHETIC] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Iterator<n> it;
        Canvas canvas2;
        int i10;
        int i11;
        Canvas canvas3;
        Paint paint;
        Canvas canvas4;
        char c4;
        Paint paint2;
        Paint paint3;
        int i12;
        double d10;
        u3.c cVar;
        double d11;
        double dA;
        u3.a aVar;
        ArrayList<p> arrayList;
        int i13;
        double[] dArr;
        u3.c cVar2;
        float f10;
        Canvas canvas5 = canvas;
        char c10 = 0;
        q(false);
        super.dispatchDraw(canvas);
        if (this.f3011q == null) {
            return;
        }
        if ((this.J & 1) == 1 && !isInEditMode()) {
            this.f3005k0++;
            long nanoTime = getNanoTime();
            long j10 = this.f3006l0;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.f3007m0 = ((int) ((this.f3005k0 / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f3005k0 = 0;
                    this.f3006l0 = nanoTime;
                }
            } else {
                this.f3006l0 = nanoTime;
            }
            Paint paint4 = new Paint();
            paint4.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sbH = a.a.h(this.f3007m0 + " fps " + v3.a.d(this, this.t) + " -> ");
            sbH.append(v3.a.d(this, this.f3017v));
            sbH.append(" (progress: ");
            sbH.append(progress);
            sbH.append(" ) state=");
            int i14 = this.f3016u;
            sbH.append(i14 == -1 ? "undefined" : v3.a.d(this, i14));
            String string = sbH.toString();
            paint4.setColor(-16777216);
            canvas5.drawText(string, 11.0f, getHeight() - 29, paint4);
            paint4.setColor(-7864184);
            canvas5.drawText(string, 10.0f, getHeight() - 30, paint4);
        }
        if (this.J > 1) {
            if (this.K == null) {
                this.K = new d();
            }
            d dVar = this.K;
            HashMap<View, n> map = this.f3024z;
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            androidx.constraintlayout.motion.widget.a.b bVar = aVar2.f3059c;
            int i15 = bVar != null ? bVar.f3080h : aVar2.f3065j;
            int i16 = this.J;
            dVar.getClass();
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            MotionLayout motionLayout = MotionLayout.this;
            boolean zIsInEditMode = motionLayout.isInEditMode();
            Paint paint5 = dVar.f3035e;
            if (!zIsInEditMode && (i16 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f3017v) + ":" + motionLayout.getProgress();
                canvas5.drawText(str, 10.0f, motionLayout.getHeight() - 30, dVar.f3038h);
                canvas5.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint5);
            }
            Iterator<n> it2 = map.values().iterator();
            Canvas canvas6 = canvas5;
            Canvas canvas7 = canvas6;
            d dVar2 = dVar;
            while (it2.hasNext()) {
                n next = it2.next();
                int iMax = next.d.f16967b;
                ArrayList<p> arrayList2 = next.f16959s;
                Iterator<p> it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    iMax = Math.max(iMax, it3.next().f16967b);
                }
                int iMax2 = Math.max(iMax, next.f16945e.f16967b);
                if (i16 > 0 && iMax2 == 0) {
                    iMax2 = 1;
                }
                if (iMax2 == 0) {
                    it = it2;
                    canvas4 = canvas6;
                    i10 = i15;
                    i16 = i16;
                    canvas3 = canvas5;
                    paint = paint5;
                } else {
                    float[] fArr = dVar2.f3034c;
                    p pVar = next.d;
                    if (fArr != null) {
                        int[] iArr = dVar2.f3033b;
                        if (iArr != null) {
                            Iterator<p> it4 = arrayList2.iterator();
                            int i17 = 0;
                            while (it4.hasNext()) {
                                iArr[i17] = it4.next().f16976l;
                                i17++;
                                it2 = it2;
                            }
                        }
                        it = it2;
                        int i18 = 0;
                        int i19 = 0;
                        for (double[] dArrG = next.f16948h[c10].g(); i18 < dArrG.length; dArrG = dArrG) {
                            next.f16948h[0].c(dArrG[i18], next.f16954n);
                            pVar.c(next.f16953m, next.f16954n, fArr, i19);
                            i19 += 2;
                            i18++;
                            i15 = i15;
                            canvas6 = canvas6;
                        }
                        canvas2 = canvas6;
                        i10 = i15;
                        i11 = i19 / 2;
                    } else {
                        it = it2;
                        canvas2 = canvas6;
                        i10 = i15;
                        i11 = 0;
                    }
                    dVar2.f3041k = i11;
                    if (iMax2 >= 1) {
                        int i20 = i10 / 16;
                        float[] fArr2 = dVar2.f3032a;
                        if (fArr2 == null || fArr2.length != i20 * 2) {
                            dVar2.f3032a = new float[i20 * 2];
                            dVar2.d = new Path();
                        }
                        int i21 = dVar2.f3043m;
                        float f11 = i21;
                        canvas2.translate(f11, f11);
                        paint5.setColor(1996488704);
                        Paint paint6 = dVar2.f3039i;
                        paint6.setColor(1996488704);
                        Paint paint7 = dVar2.f3036f;
                        paint7.setColor(1996488704);
                        Paint paint8 = dVar2.f3037g;
                        paint8.setColor(1996488704);
                        float[] fArr3 = dVar2.f3032a;
                        float f12 = 1.0f / (i20 - 1);
                        HashMap<String, q> map2 = next.f16962w;
                        q qVar = map2 == null ? null : map2.get("translationX");
                        HashMap<String, q> map3 = next.f16962w;
                        q qVar2 = map3 == null ? null : map3.get("translationY");
                        HashMap<String, v3.g> map4 = next.x;
                        v3.g gVar = map4 == null ? null : map4.get("translationX");
                        HashMap<String, v3.g> map5 = next.x;
                        v3.g gVar2 = map5 == null ? null : map5.get("translationY");
                        int i22 = 0;
                        while (true) {
                            float f13 = 0.0f;
                            float f14 = Float.NaN;
                            if (i22 >= i20) {
                                break;
                            }
                            int i23 = i20;
                            float f15 = i22 * f12;
                            float f16 = f12;
                            float f17 = next.f16952l;
                            if (f17 != 1.0f) {
                                paint2 = paint7;
                                float f18 = next.f16951k;
                                if (f15 < f18) {
                                    f15 = 0.0f;
                                }
                                if (f15 > f18) {
                                    paint3 = paint5;
                                    i12 = iMax2;
                                    if (f15 < 1.0d) {
                                        f15 = (f15 - f18) * f17;
                                    }
                                }
                                d10 = f15;
                                cVar = pVar.f16966a;
                                for (p pVar2 : arrayList2) {
                                    double d12 = d10;
                                    cVar2 = pVar2.f16966a;
                                    if (cVar2 != null) {
                                        f10 = pVar2.f16968c;
                                        if (f10 < f15) {
                                            f13 = f10;
                                            cVar = cVar2;
                                        } else if (Float.isNaN(f14)) {
                                            f14 = pVar2.f16968c;
                                        }
                                    }
                                    d10 = d12;
                                }
                                d11 = d10;
                                if (cVar != null) {
                                    if (Float.isNaN(f14)) {
                                        f14 = 1.0f;
                                    }
                                    float f19 = f14 - f13;
                                    dA = (((float) cVar.a((f15 - f13) / f19)) * f19) + f13;
                                } else {
                                    dA = d11;
                                }
                                next.f16948h[0].c(dA, next.f16954n);
                                aVar = next.f16949i;
                                if (aVar != null) {
                                    dArr = next.f16954n;
                                    arrayList = arrayList2;
                                    if (dArr.length > 0) {
                                        aVar.c(dA, dArr);
                                    }
                                } else {
                                    arrayList = arrayList2;
                                }
                                i13 = i22 * 2;
                                pVar.c(next.f16953m, next.f16954n, fArr3, i13);
                                if (gVar != null) {
                                    fArr3[i13] = gVar.a(f15) + fArr3[i13];
                                } else if (qVar != null) {
                                    fArr3[i13] = qVar.a(f15) + fArr3[i13];
                                }
                                if (gVar2 != null) {
                                    int i24 = i13 + 1;
                                    fArr3[i24] = gVar2.a(f15) + fArr3[i24];
                                } else if (qVar2 != null) {
                                    int i25 = i13 + 1;
                                    fArr3[i25] = qVar2.a(f15) + fArr3[i25];
                                }
                                i22++;
                                i20 = i23;
                                f12 = f16;
                                paint7 = paint2;
                                paint5 = paint3;
                                iMax2 = i12;
                                arrayList2 = arrayList;
                            } else {
                                paint2 = paint7;
                            }
                            paint3 = paint5;
                            i12 = iMax2;
                            d10 = f15;
                            cVar = pVar.f16966a;
                            while (r12.hasNext()) {
                                double d13 = d10;
                                cVar2 = pVar2.f16966a;
                                if (cVar2 != null) {
                                    f10 = pVar2.f16968c;
                                    if (f10 < f15) {
                                        f13 = f10;
                                        cVar = cVar2;
                                    } else if (Float.isNaN(f14)) {
                                        f14 = pVar2.f16968c;
                                    }
                                }
                                d10 = d13;
                            }
                            d11 = d10;
                            if (cVar != null) {
                                if (Float.isNaN(f14)) {
                                    f14 = 1.0f;
                                }
                                float f110 = f14 - f13;
                                dA = (((float) cVar.a((f15 - f13) / f110)) * f110) + f13;
                            } else {
                                dA = d11;
                            }
                            next.f16948h[0].c(dA, next.f16954n);
                            aVar = next.f16949i;
                            if (aVar != null) {
                                dArr = next.f16954n;
                                arrayList = arrayList2;
                                if (dArr.length > 0) {
                                    aVar.c(dA, dArr);
                                }
                            } else {
                                arrayList = arrayList2;
                            }
                            i13 = i22 * 2;
                            pVar.c(next.f16953m, next.f16954n, fArr3, i13);
                            if (gVar != null) {
                                fArr3[i13] = gVar.a(f15) + fArr3[i13];
                            } else if (qVar != null) {
                                fArr3[i13] = qVar.a(f15) + fArr3[i13];
                            }
                            if (gVar2 != null) {
                                int i26 = i13 + 1;
                                fArr3[i26] = gVar2.a(f15) + fArr3[i26];
                            } else if (qVar2 != null) {
                                int i27 = i13 + 1;
                                fArr3[i27] = qVar2.a(f15) + fArr3[i27];
                            }
                            i22++;
                            i20 = i23;
                            f12 = f16;
                            paint7 = paint2;
                            paint5 = paint3;
                            iMax2 = i12;
                            arrayList2 = arrayList;
                        }
                        dVar.a(canvas7, iMax2, dVar.f3041k, next);
                        paint = paint5;
                        paint.setColor(-21965);
                        paint7.setColor(-2067046);
                        paint6.setColor(-2067046);
                        paint8.setColor(-13391360);
                        float f20 = -i21;
                        canvas7.translate(f20, f20);
                        dVar.a(canvas7, iMax2, dVar.f3041k, next);
                        if (iMax2 == 5) {
                            dVar.d.reset();
                            for (int i28 = 0; i28 <= 50; i28++) {
                                next.f16948h[0].c(next.a(i28 / 50, null), next.f16954n);
                                int[] iArr2 = next.f16953m;
                                double[] dArr2 = next.f16954n;
                                float f21 = pVar.f16969e;
                                float f22 = pVar.f16970f;
                                float f23 = pVar.f16971g;
                                float f24 = pVar.f16972h;
                                for (int i29 = 0; i29 < iArr2.length; i29++) {
                                    float f25 = (float) dArr2[i29];
                                    int i30 = iArr2[i29];
                                    if (i30 == 1) {
                                        f21 = f25;
                                    } else if (i30 == 2) {
                                        f22 = f25;
                                    } else if (i30 == 3) {
                                        f23 = f25;
                                    } else if (i30 == 4) {
                                        f24 = f25;
                                    }
                                }
                                float f26 = f23 + f21;
                                float f27 = f24 + f22;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f28 = f21 + 0.0f;
                                float f29 = f22 + 0.0f;
                                float f30 = f26 + 0.0f;
                                float f31 = f27 + 0.0f;
                                float[] fArr4 = dVar.f3040j;
                                fArr4[0] = f28;
                                fArr4[1] = f29;
                                fArr4[2] = f30;
                                fArr4[3] = f29;
                                fArr4[4] = f30;
                                fArr4[5] = f31;
                                fArr4[6] = f28;
                                fArr4[7] = f31;
                                dVar.d.moveTo(f28, f29);
                                dVar.d.lineTo(fArr4[2], fArr4[3]);
                                dVar.d.lineTo(fArr4[4], fArr4[5]);
                                dVar.d.lineTo(fArr4[6], fArr4[7]);
                                dVar.d.close();
                            }
                            c4 = 0;
                            paint.setColor(1140850688);
                            canvas3 = canvas;
                            canvas3.translate(2.0f, 2.0f);
                            canvas3.drawPath(dVar.d, paint);
                            canvas3.translate(-2.0f, -2.0f);
                            paint.setColor(-65536);
                            canvas3.drawPath(dVar.d, paint);
                            canvas7 = canvas3;
                        } else {
                            canvas3 = canvas;
                            c4 = 0;
                        }
                        c10 = c4;
                        dVar2 = dVar;
                        canvas4 = canvas7;
                    } else {
                        canvas3 = canvas5;
                        paint = paint5;
                        canvas4 = canvas2;
                        c10 = 0;
                    }
                }
                paint5 = paint;
                canvas5 = canvas3;
                i16 = i16;
                i15 = i10;
                canvas6 = canvas4;
                it2 = it;
            }
            canvas.restore();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void f(int i10) {
        this.f3380k = null;
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            return null;
        }
        SparseArray<androidx.constraintlayout.widget.a> sparseArray = aVar.f3062g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f3016u;
    }

    public ArrayList<androidx.constraintlayout.motion.widget.a.b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            return null;
        }
        return aVar.d;
    }

    public v3.b getDesignTool() {
        if (this.O == null) {
            this.O = new v3.b();
        }
        return this.O;
    }

    public int getEndState() {
        return this.f3017v;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.D;
    }

    public int getStartState() {
        return this.t;
    }

    public float getTargetPosition() {
        return this.F;
    }

    public Bundle getTransitionState() {
        if (this.f3025z0 == null) {
            this.f3025z0 = new g();
        }
        g gVar = this.f3025z0;
        MotionLayout motionLayout = MotionLayout.this;
        gVar.d = motionLayout.f3017v;
        gVar.f3055c = motionLayout.t;
        gVar.f3054b = motionLayout.getVelocity();
        gVar.f3053a = motionLayout.getProgress();
        g gVar2 = this.f3025z0;
        gVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", gVar2.f3053a);
        bundle.putFloat("motion.velocity", gVar2.f3054b);
        bundle.putInt("motion.StartState", gVar2.f3055c);
        bundle.putInt("motion.EndState", gVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null) {
            androidx.constraintlayout.motion.widget.a.b bVar = aVar.f3059c;
            this.B = (bVar != null ? bVar.f3080h : aVar.f3065j) / 1000.0f;
        }
        return (long) (this.B * 1000.0f);
    }

    public float getVelocity() {
        return this.f3013s;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // n4.g
    public final void j(int i10, View view) {
        androidx.constraintlayout.motion.widget.b bVar;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            return;
        }
        float f10 = this.c0;
        float f11 = this.f3000f0;
        float f12 = f10 / f11;
        float f13 = this.f2998d0 / f11;
        androidx.constraintlayout.motion.widget.a.b bVar2 = aVar.f3059c;
        if (bVar2 == null || (bVar = bVar2.f3084l) == null) {
            return;
        }
        bVar.f3105k = false;
        MotionLayout motionLayout = bVar.f3109o;
        float progress = motionLayout.getProgress();
        bVar.f3109o.t(bVar.d, progress, bVar.f3102h, bVar.f3101g, bVar.f3106l);
        float f14 = bVar.f3103i;
        float[] fArr = bVar.f3106l;
        float f15 = f14 != 0.0f ? (f12 * f14) / fArr[0] : (f13 * bVar.f3104j) / fArr[1];
        if (!Float.isNaN(f15)) {
            progress += f15 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z10 = progress != 1.0f;
            int i11 = bVar.f3098c;
            if ((i11 != 3) && z10) {
                motionLayout.A(i11, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f15);
            }
        }
    }

    @Override // n4.h
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f2997b0 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f2997b0 = false;
    }

    @Override // n4.g
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // n4.g
    public final boolean m(View view, View view2, int i10, int i11) {
        androidx.constraintlayout.motion.widget.a.b bVar;
        androidx.constraintlayout.motion.widget.b bVar2;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        return (aVar == null || (bVar = aVar.f3059c) == null || (bVar2 = bVar.f3084l) == null || (bVar2.t & 2) != 0) ? false : true;
    }

    @Override // n4.g
    public final void n(View view, View view2, int i10, int i11) {
    }

    @Override // n4.g
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        androidx.constraintlayout.motion.widget.a.b bVar;
        boolean z10;
        androidx.constraintlayout.motion.widget.b bVar2;
        float f10;
        androidx.constraintlayout.motion.widget.b bVar3;
        androidx.constraintlayout.motion.widget.b bVar4;
        int i13;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null || (bVar = aVar.f3059c) == null || !((z10 = !bVar.f3087o))) {
            return;
        }
        if (!z10 || (bVar4 = bVar.f3084l) == null || (i13 = bVar4.f3099e) == -1 || view.getId() == i13) {
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            if (aVar2 != null) {
                androidx.constraintlayout.motion.widget.a.b bVar5 = aVar2.f3059c;
                if ((bVar5 == null || (bVar3 = bVar5.f3084l) == null) ? false : bVar3.f3112r) {
                    float f11 = this.C;
                    if ((f11 == 1.0f || f11 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
            }
            if (bVar.f3084l != null) {
                androidx.constraintlayout.motion.widget.b bVar6 = this.f3011q.f3059c.f3084l;
                if ((bVar6.t & 1) != 0) {
                    float f12 = i10;
                    float f13 = i11;
                    bVar6.f3109o.t(bVar6.d, bVar6.f3109o.getProgress(), bVar6.f3102h, bVar6.f3101g, bVar6.f3106l);
                    float f14 = bVar6.f3103i;
                    float[] fArr = bVar6.f3106l;
                    if (f14 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f10 = (f12 * f14) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f10 = (f13 * bVar6.f3104j) / fArr[1];
                    }
                    float f15 = this.D;
                    if ((f15 <= 0.0f && f10 < 0.0f) || (f15 >= 1.0f && f10 > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new a(view));
                        return;
                    }
                }
            }
            float f16 = this.C;
            long nanoTime = getNanoTime();
            float f17 = i10;
            this.c0 = f17;
            float f18 = i11;
            this.f2998d0 = f18;
            this.f3000f0 = (float) ((nanoTime - this.f2999e0) * 1.0E-9d);
            this.f2999e0 = nanoTime;
            androidx.constraintlayout.motion.widget.a.b bVar7 = this.f3011q.f3059c;
            if (bVar7 != null && (bVar2 = bVar7.f3084l) != null) {
                MotionLayout motionLayout = bVar2.f3109o;
                float progress = motionLayout.getProgress();
                if (!bVar2.f3105k) {
                    bVar2.f3105k = true;
                    motionLayout.setProgress(progress);
                }
                bVar2.f3109o.t(bVar2.d, progress, bVar2.f3102h, bVar2.f3101g, bVar2.f3106l);
                float f19 = bVar2.f3103i;
                float[] fArr2 = bVar2.f3106l;
                if (Math.abs((bVar2.f3104j * fArr2[1]) + (f19 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f20 = bVar2.f3103i;
                float fMax = Math.max(Math.min(progress + (f20 != 0.0f ? (f17 * f20) / fArr2[0] : (f18 * bVar2.f3104j) / fArr2[1]), 1.0f), 0.0f);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f16 != this.C) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            q(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f2997b0 = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i10;
        super.onAttachedToWindow();
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null && (i10 = this.f3016u) != -1) {
            androidx.constraintlayout.widget.a aVarB = aVar.b(i10);
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            int i11 = 0;
            while (true) {
                SparseArray<androidx.constraintlayout.widget.a> sparseArray = aVar2.f3062g;
                boolean z10 = true;
                if (i11 >= sparseArray.size()) {
                    for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                        androidx.constraintlayout.widget.a aVarValueAt = sparseArray.valueAt(i12);
                        aVarValueAt.getClass();
                        int childCount = getChildCount();
                        for (int i13 = 0; i13 < childCount; i13++) {
                            View childAt = getChildAt(i13);
                            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
                            int id2 = childAt.getId();
                            if (aVarValueAt.f3445b && id2 == -1) {
                                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                            }
                            HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map = aVarValueAt.f3446c;
                            if (!map.containsKey(Integer.valueOf(id2))) {
                                map.put(Integer.valueOf(id2), new androidx.constraintlayout.widget.a.C0021a());
                            }
                            androidx.constraintlayout.widget.a.C0021a c0021a = map.get(Integer.valueOf(id2));
                            if (!c0021a.d.f3455b) {
                                c0021a.b(id2, bVar);
                                boolean z11 = childAt instanceof ConstraintHelper;
                                androidx.constraintlayout.widget.a.b bVar2 = c0021a.d;
                                if (z11) {
                                    bVar2.f3460e0 = ((ConstraintHelper) childAt).getReferencedIds();
                                    if (childAt instanceof Barrier) {
                                        Barrier barrier = (Barrier) childAt;
                                        bVar2.f3470j0 = barrier.f3355j.f3212k0;
                                        bVar2.f3456b0 = barrier.getType();
                                        bVar2.c0 = barrier.getMargin();
                                    }
                                }
                                bVar2.f3455b = true;
                            }
                            androidx.constraintlayout.widget.a.d dVar = c0021a.f3448b;
                            if (!dVar.f3492a) {
                                dVar.f3493b = childAt.getVisibility();
                                dVar.d = childAt.getAlpha();
                                dVar.f3492a = true;
                            }
                            androidx.constraintlayout.widget.a.e eVar = c0021a.f3450e;
                            if (!eVar.f3497a) {
                                eVar.f3497a = true;
                                eVar.f3498b = childAt.getRotation();
                                eVar.f3499c = childAt.getRotationX();
                                eVar.d = childAt.getRotationY();
                                eVar.f3500e = childAt.getScaleX();
                                eVar.f3501f = childAt.getScaleY();
                                float pivotX = childAt.getPivotX();
                                float pivotY = childAt.getPivotY();
                                if (pivotX != 0.0d || pivotY != 0.0d) {
                                    eVar.f3502g = pivotX;
                                    eVar.f3503h = pivotY;
                                }
                                eVar.f3504i = childAt.getTranslationX();
                                eVar.f3505j = childAt.getTranslationY();
                                eVar.f3506k = childAt.getTranslationZ();
                                if (eVar.f3507l) {
                                    eVar.f3508m = childAt.getElevation();
                                }
                            }
                        }
                    }
                    break;
                }
                int iKeyAt = sparseArray.keyAt(i11);
                SparseIntArray sparseIntArray = aVar2.f3064i;
                int i14 = sparseIntArray.get(iKeyAt);
                int size = sparseIntArray.size();
                while (true) {
                    if (i14 <= 0) {
                        z10 = false;
                        break;
                    } else {
                        if (i14 == iKeyAt) {
                            break;
                        }
                        int i15 = size - 1;
                        if (size < 0) {
                            break;
                        }
                        i14 = sparseIntArray.get(i14);
                        size = i15;
                    }
                }
                if (z10) {
                    Log.e("MotionScene", "Cannot be derived from yourself");
                    break;
                } else {
                    aVar2.j(iKeyAt);
                    i11++;
                }
            }
            if (aVarB != null) {
                aVarB.b(this);
            }
            this.t = this.f3016u;
        }
        w();
        g gVar = this.f3025z0;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.a.b bVar;
        androidx.constraintlayout.motion.widget.b bVar2;
        int i10;
        RectF rectFA;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null && this.f3022y && (bVar = aVar.f3059c) != null && (!bVar.f3087o) && (bVar2 = bVar.f3084l) != null && ((motionEvent.getAction() != 0 || (rectFA = bVar2.a(this, new RectF())) == null || rectFA.contains(motionEvent.getX(), motionEvent.getY())) && (i10 = bVar2.f3099e) != -1)) {
            View view = this.E0;
            if (view == null || view.getId() != i10) {
                this.E0 = findViewById(i10);
            }
            View view2 = this.E0;
            if (view2 != null) {
                RectF rectF = this.D0;
                rectF.set(view2.getLeft(), this.E0.getTop(), this.E0.getRight(), this.E0.getBottom());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && !u(0.0f, 0.0f, this.E0, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f3023y0 = true;
        try {
            if (this.f3011q == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (this.P != i14 || this.f2996a0 != i15) {
                y();
                q(true);
            }
            this.P = i14;
            this.f2996a0 = i15;
        } finally {
            this.f3023y0 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.f3011q == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f3019w == i10 && this.x == i11) ? false : true;
        if (this.C0) {
            this.C0 = false;
            w();
            x();
            z12 = true;
        }
        if (this.f3377h) {
            z12 = true;
        }
        this.f3019w = i10;
        this.x = i11;
        int iG = this.f3011q.g();
        androidx.constraintlayout.motion.widget.a.b bVar = this.f3011q.f3059c;
        int i12 = bVar == null ? -1 : bVar.f3076c;
        e eVar = this.B0;
        if (!z12) {
            if (!((iG == eVar.f3048e && i12 == eVar.f3049f) ? false : true)) {
                z10 = true;
            } else if (this.t != -1) {
                super.onMeasure(i10, i11);
                eVar.d(this.f3011q.b(iG), this.f3011q.b(i12));
                eVar.e();
                eVar.f3048e = iG;
                eVar.f3049f = i12;
                z10 = false;
            } else {
                z10 = true;
            }
        } else if (this.t != -1) {
            super.onMeasure(i10, i11);
            eVar.d(this.f3011q.b(iG), this.f3011q.b(i12));
            eVar.e();
            eVar.f3048e = iG;
            eVar.f3049f = i12;
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.f3010p0 || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingRight = getPaddingRight() + getPaddingLeft();
            androidx.constraintlayout.solver.widgets.d dVar = this.f3373c;
            int iO = dVar.o() + paddingRight;
            int iM = dVar.m() + paddingBottom;
            int i13 = this.u0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                int i14 = this.q0;
                iO = (int) ((this.f3020w0 * (this.f3014s0 - i14)) + i14);
                requestLayout();
            }
            int i15 = this.f3018v0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                int i16 = this.r0;
                iM = (int) ((this.f3020w0 * (this.f3015t0 - i16)) + i16);
                requestLayout();
            }
            setMeasuredDimension(iO, iM);
        }
        float fSignum = Math.signum(this.F - this.D);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f3012r;
        float interpolation = this.D + (!(interpolator instanceof u3.g) ? (((nanoTime - this.E) * fSignum) * 1.0E-9f) / this.B : 0.0f);
        if (this.G) {
            interpolation = this.F;
        }
        if ((fSignum <= 0.0f || interpolation < this.F) && (fSignum > 0.0f || interpolation > this.F)) {
            z11 = false;
        } else {
            interpolation = this.F;
        }
        if (interpolator != null && !z11) {
            interpolation = this.L ? interpolator.getInterpolation((nanoTime - this.A) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.F) || (fSignum <= 0.0f && interpolation <= this.F)) {
            interpolation = this.F;
        }
        this.f3020w0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            n nVar = this.f3024z.get(childAt);
            if (nVar != null) {
                nVar.d(interpolation, nanoTime2, childAt, this.f3021x0);
            }
        }
        if (this.f3010p0) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        androidx.constraintlayout.motion.widget.b bVar;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null) {
            boolean zE = e();
            aVar.f3070o = zE;
            androidx.constraintlayout.motion.widget.a.b bVar2 = aVar.f3059c;
            if (bVar2 == null || (bVar = bVar2.f3084l) == null) {
                return;
            }
            bVar.b(zE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0390  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f fVar;
        androidx.constraintlayout.motion.widget.b bVar;
        char c4;
        char c10;
        int i10;
        char c11;
        char c12;
        char c13;
        char c14;
        RectF rectF;
        View viewFindViewById;
        MotionEvent motionEvent2;
        androidx.constraintlayout.motion.widget.a.b bVar2;
        int iA;
        Iterator it;
        androidx.constraintlayout.motion.widget.b bVar3;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null || !this.f3022y || !aVar.l()) {
            return super.onTouchEvent(motionEvent);
        }
        androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
        androidx.constraintlayout.motion.widget.a.b bVar4 = aVar2.f3059c;
        if (bVar4 != null && !(!bVar4.f3087o)) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF2 = new RectF();
        f fVar2 = aVar2.f3069n;
        MotionLayout motionLayout = aVar2.f3057a;
        if (fVar2 == null) {
            motionLayout.getClass();
            f fVar3 = f.f3051b;
            fVar3.f3052a = VelocityTracker.obtain();
            aVar2.f3069n = fVar3;
        }
        VelocityTracker velocityTracker = aVar2.f3069n.f3052a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                aVar2.f3071p = motionEvent.getRawX();
                aVar2.f3072q = motionEvent.getRawY();
                aVar2.f3067l = motionEvent;
                androidx.constraintlayout.motion.widget.b bVar5 = aVar2.f3059c.f3084l;
                if (bVar5 == null) {
                    return true;
                }
                int i11 = bVar5.f3100f;
                if (i11 == -1 || (viewFindViewById = motionLayout.findViewById(i11)) == null) {
                    rectF = null;
                } else {
                    rectF2.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
                    rectF = rectF2;
                }
                if (rectF != null && !rectF.contains(aVar2.f3067l.getX(), aVar2.f3067l.getY())) {
                    aVar2.f3067l = null;
                    return true;
                }
                RectF rectFA = aVar2.f3059c.f3084l.a(motionLayout, rectF2);
                aVar2.f3068m = (rectFA == null || rectFA.contains(aVar2.f3067l.getX(), aVar2.f3067l.getY())) ? false : true;
                androidx.constraintlayout.motion.widget.b bVar6 = aVar2.f3059c.f3084l;
                float f10 = aVar2.f3071p;
                float f11 = aVar2.f3072q;
                bVar6.f3107m = f10;
                bVar6.f3108n = f11;
                return true;
            }
            if (action == 2) {
                float rawY = motionEvent.getRawY() - aVar2.f3072q;
                float rawX = motionEvent.getRawX() - aVar2.f3071p;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = aVar2.f3067l) == null) {
                    return true;
                }
                if (currentState != -1) {
                    z3.d dVar = aVar2.f3058b;
                    if (dVar == null || (iA = dVar.a(currentState)) == -1) {
                        iA = currentState;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (androidx.constraintlayout.motion.widget.a.b bVar7 : aVar2.d) {
                        if (bVar7.d == iA || bVar7.f3076c == iA) {
                            arrayList.add(bVar7);
                        }
                    }
                    RectF rectF3 = new RectF();
                    Iterator it2 = arrayList.iterator();
                    float f12 = 0.0f;
                    bVar2 = null;
                    while (it2.hasNext()) {
                        androidx.constraintlayout.motion.widget.a.b bVar8 = (androidx.constraintlayout.motion.widget.a.b) it2.next();
                        if (bVar8.f3087o || (bVar3 = bVar8.f3084l) == null) {
                            it = it2;
                        } else {
                            bVar3.b(aVar2.f3070o);
                            RectF rectFA2 = bVar8.f3084l.a(motionLayout, rectF3);
                            if (rectFA2 != null) {
                                it = it2;
                                if (!rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                }
                            } else {
                                it = it2;
                            }
                            RectF rectFA3 = bVar8.f3084l.a(motionLayout, rectF3);
                            if (rectFA3 == null || rectFA3.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                androidx.constraintlayout.motion.widget.b bVar9 = bVar8.f3084l;
                                float f13 = ((bVar9.f3104j * rawY) + (bVar9.f3103i * rawX)) * (bVar8.f3076c == currentState ? -1.0f : 1.1f);
                                if (f13 > f12) {
                                    f12 = f13;
                                    bVar2 = bVar8;
                                }
                            }
                        }
                        it2 = it;
                    }
                } else {
                    bVar2 = aVar2.f3059c;
                }
                if (bVar2 != null) {
                    setTransition(bVar2);
                    RectF rectFA4 = aVar2.f3059c.f3084l.a(motionLayout, rectF2);
                    aVar2.f3068m = (rectFA4 == null || rectFA4.contains(aVar2.f3067l.getX(), aVar2.f3067l.getY())) ? false : true;
                    androidx.constraintlayout.motion.widget.b bVar10 = aVar2.f3059c.f3084l;
                    float f14 = aVar2.f3071p;
                    float f15 = aVar2.f3072q;
                    bVar10.f3107m = f14;
                    bVar10.f3108n = f15;
                    bVar10.f3105k = false;
                }
            }
        }
        androidx.constraintlayout.motion.widget.a.b bVar11 = aVar2.f3059c;
        if (bVar11 != null && (bVar = bVar11.f3084l) != null && !aVar2.f3068m) {
            f fVar4 = aVar2.f3069n;
            VelocityTracker velocityTracker2 = fVar4.f3052a;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                float[] fArr = bVar.f3106l;
                MotionLayout motionLayout2 = bVar.f3109o;
                if (action2 == 1) {
                    bVar.f3105k = false;
                    fVar4.f3052a.computeCurrentVelocity(1000);
                    float xVelocity = fVar4.f3052a.getXVelocity();
                    float yVelocity = fVar4.f3052a.getYVelocity();
                    float progress = motionLayout2.getProgress();
                    int i12 = bVar.d;
                    if (i12 != -1) {
                        bVar.f3109o.t(i12, progress, bVar.f3102h, bVar.f3101g, bVar.f3106l);
                        c10 = 0;
                        c4 = 1;
                    } else {
                        float fMin = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                        c4 = 1;
                        fArr[1] = bVar.f3104j * fMin;
                        c10 = 0;
                        fArr[0] = fMin * bVar.f3103i;
                    }
                    float f16 = bVar.f3103i != 0.0f ? xVelocity / fArr[c10] : yVelocity / fArr[c4];
                    float f17 = !Float.isNaN(f16) ? (f16 / 3.0f) + progress : progress;
                    if (f17 != 0.0f && f17 != 1.0f && (i10 = bVar.f3098c) != 3) {
                        motionLayout2.A(i10, ((double) f17) < 0.5d ? 0.0f : 1.0f, f16);
                        if (0.0f >= progress || 1.0f <= progress) {
                            motionLayout2.setState(TransitionState.FINISHED);
                        }
                    } else if (0.0f >= f17 || 1.0f <= f17) {
                        motionLayout2.setState(TransitionState.FINISHED);
                    }
                } else if (action2 == 2) {
                    float rawY2 = motionEvent.getRawY() - bVar.f3108n;
                    float rawX2 = motionEvent.getRawX() - bVar.f3107m;
                    if (Math.abs((bVar.f3104j * rawY2) + (bVar.f3103i * rawX2)) > bVar.f3114u || bVar.f3105k) {
                        float progress2 = motionLayout2.getProgress();
                        if (!bVar.f3105k) {
                            bVar.f3105k = true;
                            motionLayout2.setProgress(progress2);
                        }
                        int i13 = bVar.d;
                        if (i13 != -1) {
                            bVar.f3109o.t(i13, progress2, bVar.f3102h, bVar.f3101g, bVar.f3106l);
                            c12 = 0;
                            c11 = 1;
                        } else {
                            float fMin2 = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                            c11 = 1;
                            fArr[1] = bVar.f3104j * fMin2;
                            c12 = 0;
                            fArr[0] = fMin2 * bVar.f3103i;
                        }
                        if (Math.abs(((bVar.f3104j * fArr[c11]) + (bVar.f3103i * fArr[c12])) * bVar.f3113s) < 0.01d) {
                            c13 = 0;
                            fArr[0] = 0.01f;
                            c14 = 1;
                            fArr[1] = 0.01f;
                        } else {
                            c13 = 0;
                            c14 = 1;
                        }
                        float fMax = Math.max(Math.min(progress2 + (bVar.f3103i != 0.0f ? rawX2 / fArr[c13] : rawY2 / fArr[c14]), 1.0f), 0.0f);
                        if (fMax != motionLayout2.getProgress()) {
                            motionLayout2.setProgress(fMax);
                            fVar4.f3052a.computeCurrentVelocity(1000);
                            motionLayout2.f3013s = bVar.f3103i != 0.0f ? fVar4.f3052a.getXVelocity() / fArr[0] : fVar4.f3052a.getYVelocity() / fArr[1];
                        } else {
                            motionLayout2.f3013s = 0.0f;
                        }
                        bVar.f3107m = motionEvent.getRawX();
                        bVar.f3108n = motionEvent.getRawY();
                    }
                }
            } else {
                bVar.f3107m = motionEvent.getRawX();
                bVar.f3108n = motionEvent.getRawY();
                bVar.f3105k = false;
            }
        }
        aVar2.f3071p = motionEvent.getRawX();
        aVar2.f3072q = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (fVar = aVar2.f3069n) == null) {
            return true;
        }
        fVar.f3052a.recycle();
        fVar.f3052a = null;
        aVar2.f3069n = null;
        int i14 = this.f3016u;
        if (i14 == -1) {
            return true;
        }
        aVar2.a(this, i14);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f3004j0 == null) {
                this.f3004j0 = new ArrayList<>();
            }
            this.f3004j0.add(motionHelper);
            if (motionHelper.f2992h) {
                if (this.f3002h0 == null) {
                    this.f3002h0 = new ArrayList<>();
                }
                this.f3002h0.add(motionHelper);
            }
            if (motionHelper.f2993i) {
                if (this.f3003i0 == null) {
                    this.f3003i0 = new ArrayList<>();
                }
                this.f3003i0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f3002h0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f3003i0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void p(float f10) {
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            return;
        }
        float f11 = this.D;
        float f12 = this.C;
        if (f11 != f12 && this.G) {
            this.D = f12;
        }
        float f13 = this.D;
        if (f13 == f10) {
            return;
        }
        this.L = false;
        this.F = f10;
        androidx.constraintlayout.motion.widget.a.b bVar = aVar.f3059c;
        this.B = (bVar != null ? bVar.f3080h : aVar.f3065j) / 1000.0f;
        setProgress(f10);
        this.f3012r = this.f3011q.d();
        this.G = false;
        this.A = getNanoTime();
        this.H = true;
        this.C = f13;
        this.D = f13;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:141:0x020d A[PHI: r2
  0x020d: PHI (r2v53 int) = (r2v51 int), (r2v54 int) binds: [B:146:0x021a, B:139:0x020a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void q(boolean z10) {
        float f10;
        boolean z11;
        int i10;
        float interpolation;
        int i11;
        if (this.E == -1) {
            this.E = getNanoTime();
        }
        float f11 = this.D;
        if (f11 > 0.0f && f11 < 1.0f) {
            this.f3016u = -1;
        }
        boolean z12 = true;
        boolean z13 = false;
        if (this.f3001g0 || (this.H && (z10 || this.F != f11))) {
            float fSignum = Math.signum(this.F - f11);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f3012r;
            if (interpolator instanceof o) {
                f10 = 0.0f;
            } else {
                f10 = (((nanoTime - this.E) * fSignum) * 1.0E-9f) / this.B;
                this.f3013s = f10;
            }
            float f12 = this.D + f10;
            if (this.G) {
                f12 = this.F;
            }
            if ((fSignum <= 0.0f || f12 < this.F) && (fSignum > 0.0f || f12 > this.F)) {
                z11 = false;
            } else {
                f12 = this.F;
                this.H = false;
                z11 = true;
            }
            this.D = f12;
            this.C = f12;
            this.E = nanoTime;
            if (interpolator != null && !z11) {
                if (this.L) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.A) * 1.0E-9f);
                    this.D = interpolation;
                    this.E = nanoTime;
                    Interpolator interpolator2 = this.f3012r;
                    if (interpolator2 instanceof o) {
                        float fA = ((o) interpolator2).a();
                        this.f3013s = fA;
                        if (Math.abs(fA) * this.B <= 1.0E-5f) {
                            this.H = false;
                        }
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.D = 1.0f;
                            this.H = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.D = 0.0f;
                            this.H = false;
                            f12 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                    Interpolator interpolator3 = this.f3012r;
                    this.f3013s = interpolator3 instanceof o ? ((o) interpolator3).a() : ((interpolator3.getInterpolation(f12 + f10) - interpolation) * fSignum) / f10;
                }
                f12 = interpolation;
            }
            if (Math.abs(this.f3013s) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((fSignum > 0.0f && f12 >= this.F) || (fSignum <= 0.0f && f12 <= this.F)) {
                f12 = this.F;
                this.H = false;
            }
            if (f12 >= 1.0f || f12 <= 0.0f) {
                this.H = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.f3001g0 = false;
            long nanoTime2 = getNanoTime();
            this.f3020w0 = f12;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                n nVar = this.f3024z.get(childAt);
                if (nVar != null) {
                    this.f3001g0 = nVar.d(f12, nanoTime2, childAt, this.f3021x0) | this.f3001g0;
                }
            }
            boolean z14 = (fSignum > 0.0f && f12 >= this.F) || (fSignum <= 0.0f && f12 <= this.F);
            if (!this.f3001g0 && !this.H && z14) {
                setState(TransitionState.FINISHED);
            }
            if (this.f3010p0) {
                requestLayout();
            }
            this.f3001g0 = (!z14) | this.f3001g0;
            if (f12 <= 0.0f && (i10 = this.t) != -1 && this.f3016u != i10) {
                this.f3016u = i10;
                this.f3011q.b(i10).a(this);
                setState(TransitionState.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                int i13 = this.f3016u;
                int i14 = this.f3017v;
                if (i13 != i14) {
                    this.f3016u = i14;
                    this.f3011q.b(i14).a(this);
                    setState(TransitionState.FINISHED);
                    z13 = true;
                }
            }
            if (this.f3001g0 || this.H) {
                invalidate();
            } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                setState(TransitionState.FINISHED);
            }
            if ((!this.f3001g0 && this.H && fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                w();
            }
        }
        float f13 = this.D;
        if (f13 >= 1.0f) {
            int i15 = this.f3016u;
            i11 = this.f3017v;
            if (i15 == i11) {
                z12 = z13;
            }
            this.f3016u = i11;
            z13 = z12;
        } else if (f13 <= 0.0f) {
            int i16 = this.f3016u;
            i11 = this.t;
            if (i16 == i11) {
                z12 = z13;
            }
            this.f3016u = i11;
            z13 = z12;
        }
        this.C0 |= z13;
        if (z13 && !this.f3023y0) {
            requestLayout();
        }
        this.C = this.D;
    }

    public final void r() {
        ArrayList<h> arrayList;
        if ((this.I == null && ((arrayList = this.f3004j0) == null || arrayList.isEmpty())) || this.f3009o0 == this.C) {
            return;
        }
        if (this.f3008n0 != -1) {
            h hVar = this.I;
            if (hVar != null) {
                hVar.b();
            }
            ArrayList<h> arrayList2 = this.f3004j0;
            if (arrayList2 != null) {
                Iterator<h> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            }
        }
        this.f3008n0 = -1;
        this.f3009o0 = this.C;
        h hVar2 = this.I;
        if (hVar2 != null) {
            hVar2.a();
        }
        ArrayList<h> arrayList3 = this.f3004j0;
        if (arrayList3 != null) {
            Iterator<h> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        androidx.constraintlayout.motion.widget.a aVar;
        androidx.constraintlayout.motion.widget.a.b bVar;
        if (this.f3010p0 || this.f3016u != -1 || (aVar = this.f3011q) == null || (bVar = aVar.f3059c) == null || bVar.f3089q != 0) {
            super.requestLayout();
        }
    }

    public final void s() {
        ArrayList<h> arrayList;
        if ((this.I != null || ((arrayList = this.f3004j0) != null && !arrayList.isEmpty())) && this.f3008n0 == -1) {
            this.f3008n0 = this.f3016u;
            ArrayList<Integer> arrayList2 = this.F0;
            int iIntValue = !arrayList2.isEmpty() ? arrayList2.get(arrayList2.size() - 1).intValue() : -1;
            int i10 = this.f3016u;
            if (iIntValue != i10 && i10 != -1) {
                arrayList2.add(Integer.valueOf(i10));
            }
        }
        x();
    }

    public void setDebugMode(int i10) {
        this.J = i10;
        invalidate();
    }

    public void setInteractionEnabled(boolean z10) {
        this.f3022y = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f3011q != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorD = this.f3011q.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<MotionHelper> arrayList = this.f3003i0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3003i0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<MotionHelper> arrayList = this.f3002h0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3002h0.get(i10).setProgress(f10);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r3.D == 0.0f) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r3.D == 1.0f) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setProgress(float r4) {
        /*
            r3 = this;
            boolean r0 = r3.isAttachedToWindow()
            if (r0 != 0) goto L16
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = r3.f3025z0
            if (r0 != 0) goto L11
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = new androidx.constraintlayout.motion.widget.MotionLayout$g
            r0.<init>()
            r3.f3025z0 = r0
        L11:
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = r3.f3025z0
            r0.f3053a = r4
            return
        L16:
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 > 0) goto L28
            int r1 = r3.t
            r3.f3016u = r1
            float r1 = r3.D
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L41
        L25:
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            goto L3e
        L28:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 < 0) goto L39
            int r1 = r3.f3017v
            r3.f3016u = r1
            float r1 = r3.D
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L41
            goto L25
        L39:
            r0 = -1
            r3.f3016u = r0
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
        L3e:
            r3.setState(r0)
        L41:
            androidx.constraintlayout.motion.widget.a r0 = r3.f3011q
            if (r0 != 0) goto L46
            return
        L46:
            r0 = 1
            r3.G = r0
            r3.F = r4
            r3.C = r4
            r1 = -1
            r3.E = r1
            r3.A = r1
            r4 = 0
            r3.f3012r = r4
            r3.H = r0
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.setProgress(float):void");
    }

    public void setScene(androidx.constraintlayout.motion.widget.a aVar) {
        androidx.constraintlayout.motion.widget.b bVar;
        this.f3011q = aVar;
        boolean zE = e();
        aVar.f3070o = zE;
        androidx.constraintlayout.motion.widget.a.b bVar2 = aVar.f3059c;
        if (bVar2 != null && (bVar = bVar2.f3084l) != null) {
            bVar.b(zE);
        }
        y();
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f3016u == -1) {
            return;
        }
        TransitionState transitionState3 = this.A0;
        this.A0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            r();
        }
        int i10 = b.f3028a[transitionState3.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (transitionState == transitionState4) {
                r();
            }
            if (transitionState != transitionState2) {
                return;
            }
        } else if (i10 != 3 || transitionState != transitionState2) {
            return;
        }
        s();
    }

    public void setTransition(int i10) {
        androidx.constraintlayout.motion.widget.a.b next;
        float f10;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null) {
            Iterator<androidx.constraintlayout.motion.widget.a.b> it = aVar.d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.f3074a != i10);
            this.t = next.d;
            this.f3017v = next.f3076c;
            if (!isAttachedToWindow()) {
                if (this.f3025z0 == null) {
                    this.f3025z0 = new g();
                }
                g gVar = this.f3025z0;
                gVar.f3055c = this.t;
                gVar.d = this.f3017v;
                return;
            }
            int i11 = this.f3016u;
            if (i11 == this.t) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f3017v ? 1.0f : Float.NaN;
            }
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            aVar2.f3059c = next;
            androidx.constraintlayout.motion.widget.b bVar = next.f3084l;
            if (bVar != null) {
                bVar.b(aVar2.f3070o);
            }
            this.B0.d(this.f3011q.b(this.t), this.f3011q.b(this.f3017v));
            y();
            this.D = Float.isNaN(f10) ? 0.0f : f10;
            if (!Float.isNaN(f10)) {
                setProgress(f10);
                return;
            }
            Log.v("MotionLayout", v3.a.a() + " transitionToStart ");
            p(0.0f);
        }
    }

    public void setTransitionDuration(int i10) {
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        androidx.constraintlayout.motion.widget.a.b bVar = aVar.f3059c;
        if (bVar != null) {
            bVar.f3080h = i10;
        } else {
            aVar.f3065j = i10;
        }
    }

    public void setTransitionListener(h hVar) {
        this.I = hVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f3025z0 == null) {
            this.f3025z0 = new g();
        }
        g gVar = this.f3025z0;
        gVar.getClass();
        gVar.f3053a = bundle.getFloat("motion.progress");
        gVar.f3054b = bundle.getFloat("motion.velocity");
        gVar.f3055c = bundle.getInt("motion.StartState");
        gVar.d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.f3025z0.a();
        }
    }

    public final void t(int i10, float f10, float f11, float f12, float[] fArr) {
        View viewB = b(i10);
        n nVar = this.f3024z.get(viewB);
        if (nVar != null) {
            nVar.b(f10, f11, f12, fArr);
            viewB.getY();
        } else {
            Log.w("MotionLayout", "WARNING could not find view id " + (viewB == null ? alldocumentreader.office.viewer.filereader.utils.d.b("", i10) : viewB.getContext().getResources().getResourceName(i10)));
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return v3.a.b(context, this.t) + "->" + v3.a.b(context, this.f3017v) + " (pos:" + this.D + " Dpos/Dt:" + this.f3013s;
    }

    public final boolean u(float f10, float f11, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (u(view.getLeft() + f10, view.getTop() + f11, viewGroup.getChildAt(i10), motionEvent)) {
                    return true;
                }
            }
        }
        float left = view.getLeft() + f10;
        float top = view.getTop() + f11;
        float right = f10 + view.getRight();
        float bottom = f11 + view.getBottom();
        RectF rectF = this.D0;
        rectF.set(left, top, right, bottom);
        if (motionEvent.getAction() == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void v(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.a aVar;
        String string;
        G0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18519q);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 2) {
                    this.f3011q = new androidx.constraintlayout.motion.widget.a(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f3016u = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.F = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.H = true;
                } else if (index == 0) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == 5) {
                    if (this.J == 0) {
                        this.J = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f3011q == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.f3011q = null;
            }
        }
        if (this.J != 0) {
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            if (aVar2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iG = aVar2.g();
                androidx.constraintlayout.motion.widget.a aVar3 = this.f3011q;
                androidx.constraintlayout.widget.a aVarB = aVar3.b(aVar3.g());
                String strB = v3.a.b(getContext(), iG);
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    int id2 = childAt.getId();
                    if (id2 == -1) {
                        StringBuilder sbF = alldocumentreader.office.viewer.filereader.utils.d.f("CHECK: ", strB, " ALL VIEWS SHOULD HAVE ID's ");
                        sbF.append(childAt.getClass().getName());
                        sbF.append(" does not!");
                        Log.w("MotionLayout", sbF.toString());
                    }
                    HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map = aVarB.f3446c;
                    if ((map.containsKey(Integer.valueOf(id2)) ? map.get(Integer.valueOf(id2)) : null) == null) {
                        StringBuilder sbF2 = alldocumentreader.office.viewer.filereader.utils.d.f("CHECK: ", strB, " NO CONSTRAINTS for ");
                        sbF2.append(v3.a.c(childAt));
                        Log.w("MotionLayout", sbF2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) aVarB.f3446c.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i12 = 0; i12 < length; i12++) {
                    iArr[i12] = numArr[i12].intValue();
                }
                for (int i13 = 0; i13 < length; i13++) {
                    int i14 = iArr[i13];
                    String strB2 = v3.a.b(getContext(), i14);
                    if (findViewById(iArr[i13]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strB + " NO View matches id " + strB2);
                    }
                    if (aVarB.g(i14).d.d == -1) {
                        Log.w("MotionLayout", "CHECK: " + strB + "(" + strB2 + ") no LAYOUT_HEIGHT");
                    }
                    if (aVarB.g(i14).d.f3457c == -1) {
                        Log.w("MotionLayout", "CHECK: " + strB + "(" + strB2 + ") no LAYOUT_HEIGHT");
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                for (androidx.constraintlayout.motion.widget.a.b bVar : this.f3011q.d) {
                    if (bVar == this.f3011q.f3059c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    StringBuilder sb2 = new StringBuilder("CHECK: transition = ");
                    Context context = getContext();
                    String resourceEntryName = bVar.d == -1 ? "null" : context.getResources().getResourceEntryName(bVar.d);
                    if (bVar.f3076c == -1) {
                        string = androidx.appcompat.widget.wps.fc.codec.a.h(resourceEntryName, " -> null");
                    } else {
                        StringBuilder sbK = a.a.k(resourceEntryName, " -> ");
                        sbK.append(context.getResources().getResourceEntryName(bVar.f3076c));
                        string = sbK.toString();
                    }
                    sb2.append(string);
                    Log.v("MotionLayout", sb2.toString());
                    Log.v("MotionLayout", "CHECK: transition.setDuration = " + bVar.f3080h);
                    if (bVar.d == bVar.f3076c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i15 = bVar.d;
                    int i16 = bVar.f3076c;
                    String strB3 = v3.a.b(getContext(), i15);
                    String strB4 = v3.a.b(getContext(), i16);
                    if (sparseIntArray.get(i15) == i16) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strB3 + "->" + strB4);
                    }
                    if (sparseIntArray2.get(i16) == i15) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strB3 + "->" + strB4);
                    }
                    sparseIntArray.put(i15, i16);
                    sparseIntArray2.put(i16, i15);
                    if (this.f3011q.b(i15) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strB3);
                    }
                    if (this.f3011q.b(i16) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strB3);
                    }
                }
            }
        }
        if (this.f3016u != -1 || (aVar = this.f3011q) == null) {
            return;
        }
        this.f3016u = aVar.g();
        this.t = this.f3011q.g();
        androidx.constraintlayout.motion.widget.a.b bVar2 = this.f3011q.f3059c;
        this.f3017v = bVar2 != null ? bVar2.f3076c : -1;
    }

    public final void w() {
        androidx.constraintlayout.motion.widget.a.b bVar;
        androidx.constraintlayout.motion.widget.b bVar2;
        View viewFindViewById;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar == null) {
            return;
        }
        if (aVar.a(this, this.f3016u)) {
            requestLayout();
            return;
        }
        int i10 = this.f3016u;
        if (i10 != -1) {
            androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
            ArrayList<androidx.constraintlayout.motion.widget.a.b> arrayList = aVar2.d;
            for (androidx.constraintlayout.motion.widget.a.b bVar3 : arrayList) {
                if (bVar3.f3085m.size() > 0) {
                    Iterator<androidx.constraintlayout.motion.widget.a.b.ViewOnClickListenerC0020a> it = bVar3.f3085m.iterator();
                    while (it.hasNext()) {
                        it.next().b(this);
                    }
                }
            }
            ArrayList<androidx.constraintlayout.motion.widget.a.b> arrayList2 = aVar2.f3061f;
            for (androidx.constraintlayout.motion.widget.a.b bVar4 : arrayList2) {
                if (bVar4.f3085m.size() > 0) {
                    Iterator<androidx.constraintlayout.motion.widget.a.b.ViewOnClickListenerC0020a> it2 = bVar4.f3085m.iterator();
                    while (it2.hasNext()) {
                        it2.next().b(this);
                    }
                }
            }
            for (androidx.constraintlayout.motion.widget.a.b bVar5 : arrayList) {
                if (bVar5.f3085m.size() > 0) {
                    Iterator<androidx.constraintlayout.motion.widget.a.b.ViewOnClickListenerC0020a> it3 = bVar5.f3085m.iterator();
                    while (it3.hasNext()) {
                        it3.next().a(this, i10, bVar5);
                    }
                }
            }
            for (androidx.constraintlayout.motion.widget.a.b bVar6 : arrayList2) {
                if (bVar6.f3085m.size() > 0) {
                    Iterator<androidx.constraintlayout.motion.widget.a.b.ViewOnClickListenerC0020a> it4 = bVar6.f3085m.iterator();
                    while (it4.hasNext()) {
                        it4.next().a(this, i10, bVar6);
                    }
                }
            }
        }
        if (!this.f3011q.l() || (bVar = this.f3011q.f3059c) == null || (bVar2 = bVar.f3084l) == null) {
            return;
        }
        int i11 = bVar2.d;
        if (i11 != -1) {
            MotionLayout motionLayout = bVar2.f3109o;
            viewFindViewById = motionLayout.findViewById(i11);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + v3.a.b(motionLayout.getContext(), bVar2.d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new s());
            nestedScrollView.setOnScrollChangeListener(new t());
        }
    }

    public final void x() {
        ArrayList<h> arrayList;
        if (this.I == null && ((arrayList = this.f3004j0) == null || arrayList.isEmpty())) {
            return;
        }
        ArrayList<Integer> arrayList2 = this.F0;
        for (Integer num : arrayList2) {
            h hVar = this.I;
            if (hVar != null) {
                num.intValue();
                hVar.c();
            }
            ArrayList<h> arrayList3 = this.f3004j0;
            if (arrayList3 != null) {
                for (h hVar2 : arrayList3) {
                    num.intValue();
                    hVar2.c();
                }
            }
        }
        arrayList2.clear();
    }

    public final void y() {
        this.B0.e();
        invalidate();
    }

    public final void z(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f3025z0 == null) {
                this.f3025z0 = new g();
            }
            g gVar = this.f3025z0;
            gVar.f3055c = i10;
            gVar.d = i11;
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        if (aVar != null) {
            this.t = i10;
            this.f3017v = i11;
            aVar.k(i10, i11);
            this.B0.d(this.f3011q.b(i10), this.f3011q.b(i11));
            y();
            this.D = 0.0f;
            p(0.0f);
        }
    }

    public void setTransition(androidx.constraintlayout.motion.widget.a.b bVar) {
        androidx.constraintlayout.motion.widget.b bVar2;
        androidx.constraintlayout.motion.widget.a aVar = this.f3011q;
        aVar.f3059c = bVar;
        if (bVar != null && (bVar2 = bVar.f3084l) != null) {
            bVar2.b(aVar.f3070o);
        }
        setState(TransitionState.SETUP);
        int i10 = this.f3016u;
        androidx.constraintlayout.motion.widget.a.b bVar3 = this.f3011q.f3059c;
        float f10 = i10 == (bVar3 == null ? -1 : bVar3.f3076c) ? 1.0f : 0.0f;
        this.D = f10;
        this.C = f10;
        this.F = f10;
        this.E = (bVar.f3090r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.f3011q.g();
        androidx.constraintlayout.motion.widget.a aVar2 = this.f3011q;
        androidx.constraintlayout.motion.widget.a.b bVar4 = aVar2.f3059c;
        int i11 = bVar4 != null ? bVar4.f3076c : -1;
        if (iG == this.t && i11 == this.f3017v) {
            return;
        }
        this.t = iG;
        this.f3017v = i11;
        aVar2.k(iG, i11);
        androidx.constraintlayout.widget.a aVarB = this.f3011q.b(this.t);
        androidx.constraintlayout.widget.a aVarB2 = this.f3011q.b(this.f3017v);
        e eVar = this.B0;
        eVar.d(aVarB, aVarB2);
        int i12 = this.t;
        int i13 = this.f3017v;
        eVar.f3048e = i12;
        eVar.f3049f = i13;
        eVar.e();
        y();
    }
}
