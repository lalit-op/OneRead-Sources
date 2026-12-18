package com.google.android.material.internal;

import a.i;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.WeakHashMap;
import l4.d;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public Bitmap A;
    public float B;
    public float C;
    public int[] D;
    public boolean E;
    public final TextPaint F;
    public final TextPaint G;
    public TimeInterpolator H;
    public TimeInterpolator I;
    public float J;
    public float K;
    public float L;
    public ColorStateList M;
    public float N;
    public float O;
    public float P;
    public ColorStateList Q;
    public StaticLayout R;
    public float S;
    public float T;
    public float U;
    public CharSequence V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7877c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f7878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f7879f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f7884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f7885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7887n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f7891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f7892s;
    public Typeface t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f7893u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public sc.a f7894v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public sc.a f7895w;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f7896y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7897z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7880g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7881h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7882i = 15.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7883j = 15.0f;
    public int W = 1;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    public class C0080a implements sc.a.InterfaceC0196a {
        public C0080a() {
        }

        @Override // sc.a.InterfaceC0196a
        public final void a(Typeface typeface) {
            a aVar = a.this;
            sc.a aVar2 = aVar.f7895w;
            boolean z10 = true;
            if (aVar2 != null) {
                aVar2.f16049c = true;
            }
            if (aVar.f7892s != typeface) {
                aVar.f7892s = typeface;
            } else {
                z10 = false;
            }
            if (z10) {
                aVar.i();
            }
        }
    }

    public class b implements sc.a.InterfaceC0196a {
        public b() {
        }

        @Override // sc.a.InterfaceC0196a
        public final void a(Typeface typeface) {
            a aVar = a.this;
            sc.a aVar2 = aVar.f7894v;
            boolean z10 = true;
            if (aVar2 != null) {
                aVar2.f16049c = true;
            }
            if (aVar.t != typeface) {
                aVar.t = typeface;
            } else {
                z10 = false;
            }
            if (z10) {
                aVar.i();
            }
        }
    }

    public a(View view) {
        this.f7875a = view;
        TextPaint textPaint = new TextPaint(129);
        this.F = textPaint;
        this.G = new TextPaint(textPaint);
        this.f7878e = new Rect();
        this.d = new Rect();
        this.f7879f = new RectF();
    }

    public static int a(int i10, float f10, int i11) {
        float f11 = 1.0f - f10;
        return Color.argb((int) ((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), (int) ((Color.red(i11) * f10) + (Color.red(i10) * f11)), (int) ((Color.green(i11) * f10) + (Color.green(i10) * f11)), (int) ((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    public static float g(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        return i.b(f11, f10, f12, f10);
    }

    public final float b() {
        if (this.x == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.G;
        textPaint.setTextSize(this.f7883j);
        textPaint.setTypeface(this.f7892s);
        CharSequence charSequence = this.x;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return (n.d.d(this.f7875a) == 1 ? d.d : d.f13731c).b(charSequence, charSequence.length());
    }

    public final void d(float f10) {
        boolean z10;
        float f11;
        StaticLayout staticLayoutA;
        if (this.x == null) {
            return;
        }
        float fWidth = this.f7878e.width();
        float fWidth2 = this.d.width();
        if (Math.abs(f10 - this.f7883j) < 0.001f) {
            f11 = this.f7883j;
            this.B = 1.0f;
            Typeface typeface = this.f7893u;
            Typeface typeface2 = this.f7892s;
            if (typeface != typeface2) {
                this.f7893u = typeface2;
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            float f12 = this.f7882i;
            Typeface typeface3 = this.f7893u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.f7893u = typeface4;
                z10 = true;
            } else {
                z10 = false;
            }
            if (Math.abs(f10 - f12) < 0.001f) {
                this.B = 1.0f;
            } else {
                this.B = f10 / this.f7882i;
            }
            float f13 = this.f7883j / this.f7882i;
            fWidth = fWidth2 * f13 > fWidth ? Math.min(fWidth / f13, fWidth2) : fWidth2;
            f11 = f12;
        }
        if (fWidth > 0.0f) {
            z10 = this.C != f11 || this.E || z10;
            this.C = f11;
            this.E = false;
        }
        if (this.f7896y == null || z10) {
            TextPaint textPaint = this.F;
            textPaint.setTextSize(this.C);
            textPaint.setTypeface(this.f7893u);
            textPaint.setLinearText(this.B != 1.0f);
            boolean zC = c(this.x);
            this.f7897z = zC;
            int i10 = this.W;
            int i11 = i10 > 1 && !zC ? i10 : 1;
            try {
                StaticLayoutBuilderCompat staticLayoutBuilderCompat = new StaticLayoutBuilderCompat(this.x, textPaint, (int) fWidth);
                staticLayoutBuilderCompat.f7873i = TextUtils.TruncateAt.END;
                staticLayoutBuilderCompat.f7872h = zC;
                staticLayoutBuilderCompat.f7869e = Layout.Alignment.ALIGN_NORMAL;
                staticLayoutBuilderCompat.f7871g = false;
                staticLayoutBuilderCompat.f7870f = i11;
                staticLayoutA = staticLayoutBuilderCompat.a();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e4) {
                Log.e("CollapsingTextHelper", e4.getCause().getMessage(), e4);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.R = staticLayoutA;
            this.f7896y = staticLayoutA.getText();
        }
    }

    public final void e(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f7896y == null || !this.f7876b) {
            return;
        }
        float lineLeft = (this.R.getLineLeft(0) + this.f7890q) - (this.U * 2.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.C);
        float f10 = this.f7890q;
        float f11 = this.f7891r;
        float f12 = this.B;
        if (f12 != 1.0f) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (this.W > 1 && !this.f7897z) {
            int alpha = textPaint.getAlpha();
            canvas.translate(lineLeft, f11);
            float f13 = alpha;
            textPaint.setAlpha((int) (this.T * f13));
            this.R.draw(canvas);
            textPaint.setAlpha((int) (this.S * f13));
            int lineBaseline = this.R.getLineBaseline(0);
            CharSequence charSequence = this.V;
            float f14 = lineBaseline;
            canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f14, textPaint);
            String strTrim = this.V.toString().trim();
            if (strTrim.endsWith("…")) {
                strTrim = strTrim.substring(0, strTrim.length() - 1);
            }
            String str = strTrim;
            textPaint.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.R.getLineEnd(0), str.length()), 0.0f, f14, (Paint) textPaint);
        } else {
            canvas.translate(f10, f11);
            this.R.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.D;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void h() {
        boolean z10;
        Rect rect = this.f7878e;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z10 = false;
        } else {
            Rect rect2 = this.d;
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f7876b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0103  */
    /* JADX WARN: Code duplicated, block: B:64:0x0111  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa  */
    public final void i() {
        float fCenterX;
        StaticLayout staticLayout;
        float height;
        CharSequence charSequence;
        float width;
        StaticLayout staticLayout2;
        StaticLayout staticLayout3;
        float lineLeft;
        int i10;
        Rect rect;
        float fDescent;
        int i11;
        float fCenterX2;
        float f10;
        Bitmap bitmap;
        float f11;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int iF;
        StaticLayout staticLayout4;
        View view = this.f7875a;
        if (view.getHeight() <= 0 || view.getWidth() <= 0) {
            return;
        }
        float f12 = this.C;
        d(this.f7883j);
        CharSequence charSequence2 = this.f7896y;
        TextPaint textPaint = this.F;
        if (charSequence2 != null && (staticLayout4 = this.R) != null) {
            this.V = TextUtils.ellipsize(charSequence2, textPaint, staticLayout4.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence3 = this.V;
        float fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f7881h, this.f7897z ? 1 : 0);
        int i12 = absoluteGravity & ShapeTypes.BORDER_CALLOUT_2;
        Rect rect2 = this.f7878e;
        if (i12 != 48) {
            this.f7887n = i12 != 80 ? rect2.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f) : textPaint.ascent() + rect2.bottom;
        } else {
            this.f7887n = rect2.top;
        }
        int i13 = absoluteGravity & 8388615;
        if (i13 != 1) {
            if (i13 != 5) {
                this.f7889p = rect2.left;
            } else {
                fCenterX = rect2.right;
            }
            d(this.f7882i);
            staticLayout = this.R;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            charSequence = this.f7896y;
            if (charSequence != null) {
                width = textPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                width = 0.0f;
            }
            staticLayout2 = this.R;
            if (staticLayout2 != null && this.W > 1 && !this.f7897z) {
                width = staticLayout2.getWidth();
            }
            staticLayout3 = this.R;
            if (staticLayout3 != null) {
                lineLeft = staticLayout3.getLineLeft(0);
            } else {
                lineLeft = 0.0f;
            }
            this.U = lineLeft;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f7880g, this.f7897z ? 1 : 0);
            i10 = absoluteGravity2 & ShapeTypes.BORDER_CALLOUT_2;
            rect = this.d;
            if (i10 != 48) {
                if (i10 != 80) {
                    this.f7886m = rect.centerY() - (height / 2.0f);
                } else {
                    fDescent = textPaint.descent() + (rect.bottom - height);
                }
                i11 = absoluteGravity2 & 8388615;
                if (i11 != 1) {
                    if (i11 != 5) {
                        f10 = rect.left;
                    } else {
                        fCenterX2 = rect.right;
                    }
                    this.f7888o = f10;
                    bitmap = this.A;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.A = null;
                    }
                    n(f12);
                    f11 = this.f7877c;
                    RectF rectF = this.f7879f;
                    rectF.left = g(rect.left, rect2.left, f11, this.H);
                    rectF.top = g(this.f7886m, this.f7887n, f11, this.H);
                    rectF.right = g(rect.right, rect2.right, f11, this.H);
                    rectF.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
                    this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
                    this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
                    n(g(this.f7882i, this.f7883j, f11, this.I));
                    u4.b bVar = bc.a.f4760b;
                    this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar);
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    n.c.k(view);
                    this.T = g(1.0f, 0.0f, f11, bVar);
                    n.c.k(view);
                    colorStateList = this.f7885l;
                    colorStateList2 = this.f7884k;
                    if (colorStateList != colorStateList2) {
                        iF = a(f(colorStateList2), f11, f(this.f7885l));
                    } else {
                        iF = f(colorStateList);
                    }
                    textPaint.setColor(iF);
                    textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
                    n.c.k(view);
                }
                fCenterX2 = rect.centerX();
                width /= 2.0f;
                f10 = fCenterX2 - width;
                this.f7888o = f10;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                n(f12);
                f11 = this.f7877c;
                RectF rectF2 = this.f7879f;
                rectF2.left = g(rect.left, rect2.left, f11, this.H);
                rectF2.top = g(this.f7886m, this.f7887n, f11, this.H);
                rectF2.right = g(rect.right, rect2.right, f11, this.H);
                rectF2.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
                this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
                this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
                n(g(this.f7882i, this.f7883j, f11, this.I));
                u4.b bVar2 = bc.a.f4760b;
                this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar2);
                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                n.c.k(view);
                this.T = g(1.0f, 0.0f, f11, bVar2);
                n.c.k(view);
                colorStateList = this.f7885l;
                colorStateList2 = this.f7884k;
                if (colorStateList != colorStateList2) {
                    iF = a(f(colorStateList2), f11, f(this.f7885l));
                } else {
                    iF = f(colorStateList);
                }
                textPaint.setColor(iF);
                textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
                n.c.k(view);
            }
            fDescent = rect.top;
            this.f7886m = fDescent;
            i11 = absoluteGravity2 & 8388615;
            if (i11 != 1) {
                if (i11 != 5) {
                    f10 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.f7888o = f10;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                n(f12);
                f11 = this.f7877c;
                RectF rectF3 = this.f7879f;
                rectF3.left = g(rect.left, rect2.left, f11, this.H);
                rectF3.top = g(this.f7886m, this.f7887n, f11, this.H);
                rectF3.right = g(rect.right, rect2.right, f11, this.H);
                rectF3.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
                this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
                this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
                n(g(this.f7882i, this.f7883j, f11, this.I));
                u4.b bVar3 = bc.a.f4760b;
                this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar3);
                WeakHashMap<View, s> weakHashMap3 = n.f14736a;
                n.c.k(view);
                this.T = g(1.0f, 0.0f, f11, bVar3);
                n.c.k(view);
                colorStateList = this.f7885l;
                colorStateList2 = this.f7884k;
                if (colorStateList != colorStateList2) {
                    iF = a(f(colorStateList2), f11, f(this.f7885l));
                } else {
                    iF = f(colorStateList);
                }
                textPaint.setColor(iF);
                textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
                n.c.k(view);
            }
            fCenterX2 = rect.centerX();
            width /= 2.0f;
            f10 = fCenterX2 - width;
            this.f7888o = f10;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            n(f12);
            f11 = this.f7877c;
            RectF rectF4 = this.f7879f;
            rectF4.left = g(rect.left, rect2.left, f11, this.H);
            rectF4.top = g(this.f7886m, this.f7887n, f11, this.H);
            rectF4.right = g(rect.right, rect2.right, f11, this.H);
            rectF4.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
            this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
            this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
            n(g(this.f7882i, this.f7883j, f11, this.I));
            u4.b bVar4 = bc.a.f4760b;
            this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar4);
            WeakHashMap<View, s> weakHashMap4 = n.f14736a;
            n.c.k(view);
            this.T = g(1.0f, 0.0f, f11, bVar4);
            n.c.k(view);
            colorStateList = this.f7885l;
            colorStateList2 = this.f7884k;
            if (colorStateList != colorStateList2) {
                iF = a(f(colorStateList2), f11, f(this.f7885l));
            } else {
                iF = f(colorStateList);
            }
            textPaint.setColor(iF);
            textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
            n.c.k(view);
        }
        fCenterX = rect2.centerX();
        fMeasureText /= 2.0f;
        this.f7889p = fCenterX - fMeasureText;
        d(this.f7882i);
        staticLayout = this.R;
        if (staticLayout != null) {
            height = staticLayout.getHeight();
        } else {
            height = 0.0f;
        }
        charSequence = this.f7896y;
        if (charSequence != null) {
            width = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            width = 0.0f;
        }
        staticLayout2 = this.R;
        if (staticLayout2 != null) {
            width = staticLayout2.getWidth();
        }
        staticLayout3 = this.R;
        if (staticLayout3 != null) {
            lineLeft = staticLayout3.getLineLeft(0);
        } else {
            lineLeft = 0.0f;
        }
        this.U = lineLeft;
        int absoluteGravity3 = Gravity.getAbsoluteGravity(this.f7880g, this.f7897z ? 1 : 0);
        i10 = absoluteGravity3 & ShapeTypes.BORDER_CALLOUT_2;
        rect = this.d;
        if (i10 != 48) {
            if (i10 != 80) {
                this.f7886m = rect.centerY() - (height / 2.0f);
            } else {
                fDescent = textPaint.descent() + (rect.bottom - height);
            }
            i11 = absoluteGravity3 & 8388615;
            if (i11 != 1) {
                if (i11 != 5) {
                    f10 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.f7888o = f10;
                bitmap = this.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.A = null;
                }
                n(f12);
                f11 = this.f7877c;
                RectF rectF5 = this.f7879f;
                rectF5.left = g(rect.left, rect2.left, f11, this.H);
                rectF5.top = g(this.f7886m, this.f7887n, f11, this.H);
                rectF5.right = g(rect.right, rect2.right, f11, this.H);
                rectF5.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
                this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
                this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
                n(g(this.f7882i, this.f7883j, f11, this.I));
                u4.b bVar5 = bc.a.f4760b;
                this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar5);
                WeakHashMap<View, s> weakHashMap5 = n.f14736a;
                n.c.k(view);
                this.T = g(1.0f, 0.0f, f11, bVar5);
                n.c.k(view);
                colorStateList = this.f7885l;
                colorStateList2 = this.f7884k;
                if (colorStateList != colorStateList2) {
                    iF = a(f(colorStateList2), f11, f(this.f7885l));
                } else {
                    iF = f(colorStateList);
                }
                textPaint.setColor(iF);
                textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
                n.c.k(view);
            }
            fCenterX2 = rect.centerX();
            width /= 2.0f;
            f10 = fCenterX2 - width;
            this.f7888o = f10;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            n(f12);
            f11 = this.f7877c;
            RectF rectF6 = this.f7879f;
            rectF6.left = g(rect.left, rect2.left, f11, this.H);
            rectF6.top = g(this.f7886m, this.f7887n, f11, this.H);
            rectF6.right = g(rect.right, rect2.right, f11, this.H);
            rectF6.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
            this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
            this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
            n(g(this.f7882i, this.f7883j, f11, this.I));
            u4.b bVar6 = bc.a.f4760b;
            this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar6);
            WeakHashMap<View, s> weakHashMap6 = n.f14736a;
            n.c.k(view);
            this.T = g(1.0f, 0.0f, f11, bVar6);
            n.c.k(view);
            colorStateList = this.f7885l;
            colorStateList2 = this.f7884k;
            if (colorStateList != colorStateList2) {
                iF = a(f(colorStateList2), f11, f(this.f7885l));
            } else {
                iF = f(colorStateList);
            }
            textPaint.setColor(iF);
            textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
            n.c.k(view);
        }
        fDescent = rect.top;
        this.f7886m = fDescent;
        i11 = absoluteGravity3 & 8388615;
        if (i11 != 1) {
            if (i11 != 5) {
                f10 = rect.left;
            } else {
                fCenterX2 = rect.right;
            }
            this.f7888o = f10;
            bitmap = this.A;
            if (bitmap != null) {
                bitmap.recycle();
                this.A = null;
            }
            n(f12);
            f11 = this.f7877c;
            RectF rectF7 = this.f7879f;
            rectF7.left = g(rect.left, rect2.left, f11, this.H);
            rectF7.top = g(this.f7886m, this.f7887n, f11, this.H);
            rectF7.right = g(rect.right, rect2.right, f11, this.H);
            rectF7.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
            this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
            this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
            n(g(this.f7882i, this.f7883j, f11, this.I));
            u4.b bVar7 = bc.a.f4760b;
            this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar7);
            WeakHashMap<View, s> weakHashMap7 = n.f14736a;
            n.c.k(view);
            this.T = g(1.0f, 0.0f, f11, bVar7);
            n.c.k(view);
            colorStateList = this.f7885l;
            colorStateList2 = this.f7884k;
            if (colorStateList != colorStateList2) {
                iF = a(f(colorStateList2), f11, f(this.f7885l));
            } else {
                iF = f(colorStateList);
            }
            textPaint.setColor(iF);
            textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
            n.c.k(view);
        }
        fCenterX2 = rect.centerX();
        width /= 2.0f;
        f10 = fCenterX2 - width;
        this.f7888o = f10;
        bitmap = this.A;
        if (bitmap != null) {
            bitmap.recycle();
            this.A = null;
        }
        n(f12);
        f11 = this.f7877c;
        RectF rectF8 = this.f7879f;
        rectF8.left = g(rect.left, rect2.left, f11, this.H);
        rectF8.top = g(this.f7886m, this.f7887n, f11, this.H);
        rectF8.right = g(rect.right, rect2.right, f11, this.H);
        rectF8.bottom = g(rect.bottom, rect2.bottom, f11, this.H);
        this.f7890q = g(this.f7888o, this.f7889p, f11, this.H);
        this.f7891r = g(this.f7886m, this.f7887n, f11, this.H);
        n(g(this.f7882i, this.f7883j, f11, this.I));
        u4.b bVar8 = bc.a.f4760b;
        this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar8);
        WeakHashMap<View, s> weakHashMap8 = n.f14736a;
        n.c.k(view);
        this.T = g(1.0f, 0.0f, f11, bVar8);
        n.c.k(view);
        colorStateList = this.f7885l;
        colorStateList2 = this.f7884k;
        if (colorStateList != colorStateList2) {
            iF = a(f(colorStateList2), f11, f(this.f7885l));
        } else {
            iF = f(colorStateList);
        }
        textPaint.setColor(iF);
        textPaint.setShadowLayer(g(this.N, this.J, f11, null), g(this.O, this.K, f11, null), g(this.P, this.L, f11, null), a(f(this.Q), f11, f(this.M)));
        n.c.k(view);
    }

    public final void j(int i10) {
        View view = this.f7875a;
        sc.d dVar = new sc.d(view.getContext(), i10);
        ColorStateList colorStateList = dVar.f16051b;
        if (colorStateList != null) {
            this.f7885l = colorStateList;
        }
        float f10 = dVar.f16050a;
        if (f10 != 0.0f) {
            this.f7883j = f10;
        }
        ColorStateList colorStateList2 = dVar.f16054f;
        if (colorStateList2 != null) {
            this.M = colorStateList2;
        }
        this.K = dVar.f16055g;
        this.L = dVar.f16056h;
        this.J = dVar.f16057i;
        sc.a aVar = this.f7895w;
        if (aVar != null) {
            aVar.f16049c = true;
        }
        C0080a c0080a = new C0080a();
        dVar.a();
        this.f7895w = new sc.a(c0080a, dVar.f16060l);
        dVar.b(view.getContext(), this.f7895w);
        i();
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f7885l != colorStateList) {
            this.f7885l = colorStateList;
            i();
        }
    }

    public final void l(int i10) {
        View view = this.f7875a;
        sc.d dVar = new sc.d(view.getContext(), i10);
        ColorStateList colorStateList = dVar.f16051b;
        if (colorStateList != null) {
            this.f7884k = colorStateList;
        }
        float f10 = dVar.f16050a;
        if (f10 != 0.0f) {
            this.f7882i = f10;
        }
        ColorStateList colorStateList2 = dVar.f16054f;
        if (colorStateList2 != null) {
            this.Q = colorStateList2;
        }
        this.O = dVar.f16055g;
        this.P = dVar.f16056h;
        this.N = dVar.f16057i;
        sc.a aVar = this.f7894v;
        if (aVar != null) {
            aVar.f16049c = true;
        }
        b bVar = new b();
        dVar.a();
        this.f7894v = new sc.a(bVar, dVar.f16060l);
        dVar.b(view.getContext(), this.f7894v);
        i();
    }

    public final void m(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        } else if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f10 != this.f7877c) {
            this.f7877c = f10;
            RectF rectF = this.f7879f;
            Rect rect = this.d;
            float f11 = rect.left;
            Rect rect2 = this.f7878e;
            rectF.left = g(f11, rect2.left, f10, this.H);
            rectF.top = g(this.f7886m, this.f7887n, f10, this.H);
            rectF.right = g(rect.right, rect2.right, f10, this.H);
            rectF.bottom = g(rect.bottom, rect2.bottom, f10, this.H);
            this.f7890q = g(this.f7888o, this.f7889p, f10, this.H);
            this.f7891r = g(this.f7886m, this.f7887n, f10, this.H);
            n(g(this.f7882i, this.f7883j, f10, this.I));
            u4.b bVar = bc.a.f4760b;
            this.S = 1.0f - g(0.0f, 1.0f, 1.0f - f10, bVar);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            View view = this.f7875a;
            n.c.k(view);
            this.T = g(1.0f, 0.0f, f10, bVar);
            n.c.k(view);
            ColorStateList colorStateList = this.f7885l;
            ColorStateList colorStateList2 = this.f7884k;
            TextPaint textPaint = this.F;
            textPaint.setColor(colorStateList != colorStateList2 ? a(f(colorStateList2), f10, f(this.f7885l)) : f(colorStateList));
            textPaint.setShadowLayer(g(this.N, this.J, f10, null), g(this.O, this.K, f10, null), g(this.P, this.L, f10, null), a(f(this.Q), f10, f(this.M)));
            n.c.k(view);
        }
    }

    public final void n(float f10) {
        d(f10);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.k(this.f7875a);
    }

    public final boolean o(int[] iArr) {
        ColorStateList colorStateList;
        this.D = iArr;
        ColorStateList colorStateList2 = this.f7885l;
        if (!((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f7884k) != null && colorStateList.isStateful()))) {
            return false;
        }
        i();
        return true;
    }
}
