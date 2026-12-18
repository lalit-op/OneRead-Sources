package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import sc.d;
import vc.g;
import vc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g implements Drawable.Callback, qc.g.b {
    public static final int[] N0 = {R.attr.state_enabled};
    public static final ShapeDrawable O0 = new ShapeDrawable(new OvalShape());
    public float A;
    public int A0;
    public ColorStateList B;
    public ColorFilter B0;
    public float C;
    public PorterDuffColorFilter C0;
    public ColorStateList D;
    public ColorStateList D0;
    public CharSequence E;
    public PorterDuff.Mode E0;
    public boolean F;
    public int[] F0;
    public Drawable G;
    public boolean G0;
    public ColorStateList H;
    public ColorStateList H0;
    public float I;
    public WeakReference<InterfaceC0076a> I0;
    public boolean J;
    public TextUtils.TruncateAt J0;
    public boolean K;
    public boolean K0;
    public Drawable L;
    public int L0;
    public RippleDrawable M;
    public boolean M0;
    public ColorStateList N;
    public float O;
    public SpannableStringBuilder P;
    public boolean X;
    public boolean Y;
    public Drawable Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f7649a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public bc.g f7650b0;
    public bc.g c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f7651d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f7652e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f7653f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f7654g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f7655h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f7656i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f7657j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f7658k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Context f7659l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Paint f7660m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final Paint.FontMetrics f7661n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final RectF f7662o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final PointF f7663p0;
    public final Path q0;
    public final qc.g r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f7664s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f7665t0;
    public int u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f7666v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f7667w0;
    public ColorStateList x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f7668x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f7669y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f7670y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f7671z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f7672z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0076a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_Chip_Action);
        this.A = -1.0f;
        this.f7660m0 = new Paint(1);
        this.f7661n0 = new Paint.FontMetrics();
        this.f7662o0 = new RectF();
        this.f7663p0 = new PointF();
        this.q0 = new Path();
        this.A0 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        this.E0 = PorterDuff.Mode.SRC_IN;
        this.I0 = new WeakReference<>(null);
        i(context);
        this.f7659l0 = context;
        qc.g gVar = new qc.g(this);
        this.r0 = gVar;
        this.E = "";
        gVar.f15572a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = N0;
        setState(iArr);
        if (!Arrays.equals(this.F0, iArr)) {
            this.F0 = iArr;
            if (Z()) {
                C(getState(), iArr);
            }
        }
        this.K0 = true;
        int[] iArr2 = tc.a.f16296a;
        O0.setTint(-1);
    }

    public static boolean A(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void a0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean z(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public final void B() {
        InterfaceC0076a interfaceC0076a = this.I0.get();
        if (interfaceC0076a != null) {
            interfaceC0076a.a();
        }
    }

    public final boolean C(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.x;
        int colorForState = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f7664s0) : 0;
        boolean state = true;
        if (this.f7664s0 != colorForState) {
            this.f7664s0 = colorForState;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f7669y;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f7665t0) : 0;
        if (this.f7665t0 != colorForState2) {
            this.f7665t0 = colorForState2;
            zOnStateChange = true;
        }
        int iB = g4.a.b(colorForState2, colorForState);
        if ((this.u0 != iB) | (this.f17187a.f17210c == null)) {
            this.u0 = iB;
            l(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState3 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f7666v0) : 0;
        if (this.f7666v0 != colorForState3) {
            this.f7666v0 = colorForState3;
            zOnStateChange = true;
        }
        int colorForState4 = (this.H0 == null || !tc.a.d(iArr)) ? 0 : this.H0.getColorForState(iArr, this.f7667w0);
        if (this.f7667w0 != colorForState4) {
            this.f7667w0 = colorForState4;
            if (this.G0) {
                zOnStateChange = true;
            }
        }
        d dVar = this.r0.f15576f;
        int colorForState5 = (dVar == null || (colorStateList = dVar.f16051b) == null) ? 0 : colorStateList.getColorForState(iArr, this.f7668x0);
        if (this.f7668x0 != colorForState5) {
            this.f7668x0 = colorForState5;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                }
                if (state2[i10] == 16842912) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        } else {
            z10 = false;
            break;
        }
        boolean z12 = z10 && this.X;
        if (this.f7670y0 == z12 || this.Z == null) {
            z11 = false;
        } else {
            float fW = w();
            this.f7670y0 = z12;
            if (fW != w()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                zOnStateChange = true;
                z11 = false;
            }
        }
        ColorStateList colorStateList5 = this.D0;
        int colorForState6 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f7672z0) : 0;
        if (this.f7672z0 != colorForState6) {
            this.f7672z0 = colorForState6;
            ColorStateList colorStateList6 = this.D0;
            PorterDuff.Mode mode = this.E0;
            this.C0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (A(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (A(this.Z)) {
            state |= this.Z.setState(iArr);
        }
        if (A(this.L)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.L.setState(iArr3);
        }
        int[] iArr4 = tc.a.f16296a;
        if (A(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            B();
        }
        return state;
    }

    public final void D(boolean z10) {
        if (this.X != z10) {
            this.X = z10;
            float fW = w();
            if (!z10 && this.f7670y0) {
                this.f7670y0 = false;
            }
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void E(Drawable drawable) {
        if (this.Z != drawable) {
            float fW = w();
            this.Z = drawable;
            float fW2 = w();
            a0(this.Z);
            u(this.Z);
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        if (this.f7649a0 != colorStateList) {
            this.f7649a0 = colorStateList;
            if (this.Y && this.Z != null && this.X) {
                this.Z.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void G(boolean z10) {
        if (this.Y != z10) {
            boolean zX = X();
            this.Y = z10;
            boolean zX2 = X();
            if (zX != zX2) {
                if (zX2) {
                    u(this.Z);
                } else {
                    a0(this.Z);
                }
                invalidateSelf();
                B();
            }
        }
    }

    @Deprecated
    public final void H(float f10) {
        if (this.A != f10) {
            this.A = f10;
            setShapeAppearanceModel(this.f17187a.f17208a.f(f10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void I(Drawable drawable) {
        ?? B;
        Object obj = this.G;
        if (obj != null) {
            boolean z10 = obj instanceof h4.d;
            B = obj;
            if (z10) {
                B = ((h4.d) obj).b();
            }
        } else {
            B = 0;
        }
        if (B != drawable) {
            float fW = w();
            this.G = drawable != null ? h4.a.g(drawable).mutate() : null;
            float fW2 = w();
            a0(B);
            if (Y()) {
                u(this.G);
            }
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void J(float f10) {
        if (this.I != f10) {
            float fW = w();
            this.I = f10;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        this.J = true;
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (Y()) {
                this.G.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void L(boolean z10) {
        if (this.F != z10) {
            boolean zY = Y();
            this.F = z10;
            boolean zY2 = Y();
            if (zY != zY2) {
                if (zY2) {
                    u(this.G);
                } else {
                    a0(this.G);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.M0) {
                q(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(float f10) {
        if (this.C != f10) {
            this.C = f10;
            this.f7660m0.setStrokeWidth(f10);
            if (this.M0) {
                this.f17187a.f17217k = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void O(Drawable drawable) {
        ?? B;
        Object obj = this.L;
        if (obj != null) {
            boolean z10 = obj instanceof h4.d;
            B = obj;
            if (z10) {
                B = ((h4.d) obj).b();
            }
        } else {
            B = 0;
        }
        if (B != drawable) {
            float fX = x();
            this.L = drawable != null ? h4.a.g(drawable).mutate() : null;
            int[] iArr = tc.a.f16296a;
            this.M = new RippleDrawable(tc.a.c(this.D), this.L, O0);
            float fX2 = x();
            a0(B);
            if (Z()) {
                u(this.L);
            }
            invalidateSelf();
            if (fX != fX2) {
                B();
            }
        }
    }

    public final void P(float f10) {
        if (this.f7657j0 != f10) {
            this.f7657j0 = f10;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void Q(float f10) {
        if (this.O != f10) {
            this.O = f10;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void R(float f10) {
        if (this.f7656i0 != f10) {
            this.f7656i0 = f10;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (Z()) {
                this.L.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void T(boolean z10) {
        if (this.K != z10) {
            boolean Z = Z();
            this.K = z10;
            boolean Z2 = Z();
            if (Z != Z2) {
                if (Z2) {
                    u(this.L);
                } else {
                    a0(this.L);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void U(float f10) {
        if (this.f7653f0 != f10) {
            float fW = w();
            this.f7653f0 = f10;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void V(float f10) {
        if (this.f7652e0 != f10) {
            float fW = w();
            this.f7652e0 = f10;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void W(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.H0 = this.G0 ? tc.a.c(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final boolean X() {
        return this.Y && this.Z != null && this.f7670y0;
    }

    public final boolean Y() {
        return this.F && this.G != null;
    }

    public final boolean Z() {
        return this.K && this.L != null;
    }

    @Override // qc.g.b
    public final void a() {
        B();
        invalidateSelf();
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i10;
        int iSaveLayerAlpha;
        int i11;
        RectF rectF;
        int i12;
        int i13;
        int iSave;
        float f10;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.A0) == 0) {
            return;
        }
        if (i10 < 255) {
            float f11 = bounds.left;
            float f12 = bounds.top;
            float f13 = bounds.right;
            float f14 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f11, f12, f13, f14, i10) : canvas.saveLayerAlpha(f11, f12, f13, f14, i10, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.M0;
        Paint paint = this.f7660m0;
        RectF rectF2 = this.f7662o0;
        if (!z10) {
            paint.setColor(this.f7664s0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, y(), y(), paint);
        }
        if (!this.M0) {
            paint.setColor(this.f7665t0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.B0;
            if (colorFilter == null) {
                colorFilter = this.C0;
            }
            paint.setColorFilter(colorFilter);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, y(), y(), paint);
        }
        if (this.M0) {
            super.draw(canvas);
        }
        if (this.C > 0.0f && !this.M0) {
            paint.setColor(this.f7666v0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.M0) {
                ColorFilter colorFilter2 = this.B0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.C0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f15 = bounds.left;
            float f16 = this.C / 2.0f;
            rectF2.set(f15 + f16, bounds.top + f16, bounds.right - f16, bounds.bottom - f16);
            float f17 = this.A - (this.C / 2.0f);
            canvas.drawRoundRect(rectF2, f17, f17, paint);
        }
        paint.setColor(this.f7667w0);
        paint.setStyle(Paint.Style.FILL);
        rectF2.set(bounds);
        if (this.M0) {
            RectF rectF3 = new RectF(bounds);
            Path path = this.q0;
            l lVar = this.f17203r;
            g.b bVar = this.f17187a;
            lVar.a(bVar.f17208a, bVar.f17216j, rectF3, this.f17202q, path);
            i11 = 0;
            e(canvas, paint, path, this.f17187a.f17208a, f());
        } else {
            canvas.drawRoundRect(rectF2, y(), y(), paint);
            i11 = 0;
        }
        if (Y()) {
            v(bounds, rectF2);
            float f18 = rectF2.left;
            float f19 = rectF2.top;
            canvas.translate(f18, f19);
            this.G.setBounds(i11, i11, (int) rectF2.width(), (int) rectF2.height());
            this.G.draw(canvas);
            canvas.translate(-f18, -f19);
        }
        if (X()) {
            v(bounds, rectF2);
            float f20 = rectF2.left;
            float f21 = rectF2.top;
            canvas.translate(f20, f21);
            this.Z.setBounds(i11, i11, (int) rectF2.width(), (int) rectF2.height());
            this.Z.draw(canvas);
            canvas.translate(-f20, -f21);
        }
        if (!this.K0 || this.E == null) {
            rectF = rectF2;
            i12 = iSaveLayerAlpha;
            i13 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        } else {
            PointF pointF = this.f7663p0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.E;
            qc.g gVar = this.r0;
            if (charSequence != null) {
                float fW = w() + this.f7651d0 + this.f7654g0;
                if (h4.a.b(this) == 0) {
                    pointF.x = bounds.left + fW;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fW;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = gVar.f15572a;
                Paint.FontMetrics fontMetrics = this.f7661n0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF2.setEmpty();
            if (this.E != null) {
                float fW2 = w() + this.f7651d0 + this.f7654g0;
                float fX = x() + this.f7658k0 + this.f7655h0;
                if (h4.a.b(this) == 0) {
                    rectF2.left = bounds.left + fW2;
                    f10 = bounds.right - fX;
                } else {
                    rectF2.left = bounds.left + fX;
                    f10 = bounds.right - fW2;
                }
                rectF2.right = f10;
                rectF2.top = bounds.top;
                rectF2.bottom = bounds.bottom;
            }
            d dVar = gVar.f15576f;
            TextPaint textPaint2 = gVar.f15572a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                gVar.f15576f.c(this.f7659l0, textPaint2, gVar.f15573b);
            }
            textPaint2.setTextAlign(align);
            boolean z11 = Math.round(gVar.a(this.E.toString())) > Math.round(rectF2.width());
            if (z11) {
                iSave = canvas.save();
                canvas.clipRect(rectF2);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.E;
            if (z11 && this.J0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF2.width(), this.J0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f22 = pointF.x;
            float f23 = pointF.y;
            i13 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            rectF = rectF2;
            i12 = iSaveLayerAlpha;
            canvas.drawText(charSequence2, 0, length, f22, f23, textPaint2);
            if (z11) {
                canvas.restoreToCount(iSave);
            }
        }
        if (Z()) {
            rectF.setEmpty();
            if (Z()) {
                float f24 = this.f7658k0 + this.f7657j0;
                if (h4.a.b(this) == 0) {
                    float f25 = bounds.right - f24;
                    rectF.right = f25;
                    rectF.left = f25 - this.O;
                } else {
                    float f26 = bounds.left + f24;
                    rectF.left = f26;
                    rectF.right = f26 + this.O;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f27 = this.O;
                float f28 = fExactCenterY - (f27 / 2.0f);
                rectF.top = f28;
                rectF.bottom = f28 + f27;
            }
            float f29 = rectF.left;
            float f30 = rectF.top;
            canvas.translate(f29, f30);
            this.L.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = tc.a.f16296a;
            this.M.setBounds(this.L.getBounds());
            this.M.jumpToCurrentState();
            this.M.draw(canvas);
            canvas.translate(-f29, -f30);
        }
        if (this.A0 < i13) {
            canvas.restoreToCount(i12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f7671z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(x() + this.r0.a(this.E.toString()) + w() + this.f7651d0 + this.f7654g0 + this.f7655h0 + this.f7658k0), this.L0);
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        if (this.M0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f7671z, this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
        }
        outline.setAlpha(this.A0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (z(this.x) || z(this.f7669y) || z(this.B)) {
            return true;
        }
        if (this.G0 && z(this.H0)) {
            return true;
        }
        d dVar = this.r0.f15576f;
        if ((dVar == null || (colorStateList = dVar.f16051b) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        return (this.Y && this.Z != null && this.X) || A(this.G) || A(this.Z) || z(this.D0);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (Y()) {
            zOnLayoutDirectionChanged |= h4.a.c(this.G, i10);
        }
        if (X()) {
            zOnLayoutDirectionChanged |= h4.a.c(this.Z, i10);
        }
        if (Z()) {
            zOnLayoutDirectionChanged |= h4.a.c(this.L, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (Y()) {
            zOnLevelChange |= this.G.setLevel(i10);
        }
        if (X()) {
            zOnLevelChange |= this.Z.setLevel(i10);
        }
        if (Z()) {
            zOnLevelChange |= this.L.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // vc.g, android.graphics.drawable.Drawable, qc.g.b
    public final boolean onStateChange(int[] iArr) {
        if (this.M0) {
            super.onStateChange(iArr);
        }
        return C(iArr, this.F0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.A0 != i10) {
            this.A0 = i10;
            invalidateSelf();
        }
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.B0 != colorFilter) {
            this.B0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.E0 != mode) {
            this.E0 = mode;
            ColorStateList colorStateList = this.D0;
            this.C0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (Y()) {
            visible |= this.G.setVisible(z10, z11);
        }
        if (X()) {
            visible |= this.Z.setVisible(z10, z11);
        }
        if (Z()) {
            visible |= this.L.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        h4.a.c(drawable, h4.a.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.L) {
            if (drawable.isStateful()) {
                drawable.setState(this.F0);
            }
            drawable.setTintList(this.N);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.G;
        if (drawable == drawable2 && this.J) {
            drawable2.setTintList(this.H);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Y() || X()) {
            float f10 = this.f7651d0 + this.f7652e0;
            if (h4.a.b(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + this.I;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - this.I;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.I;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    public final float w() {
        if (Y() || X()) {
            return this.f7652e0 + this.I + this.f7653f0;
        }
        return 0.0f;
    }

    public final float x() {
        if (Z()) {
            return this.f7656i0 + this.O + this.f7657j0;
        }
        return 0.0f;
    }

    public final float y() {
        return this.M0 ? h() : this.A;
    }
}
