package vc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements h4.c, o {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Paint f17186w = new Paint(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f17187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.f[] f17188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n.f[] f17189c;
    public final BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f17191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f17192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f17193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f17194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f17195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f17196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f17197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f17198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f17199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f17200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final uc.a f17201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f17202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f17203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f17204s;
    public PorterDuffColorFilter t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f17205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f17206v;

    public class a {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f17208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public nc.a f17209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f17210c;
        public ColorStateList d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ColorStateList f17211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f17212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public PorterDuff.Mode f17213g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Rect f17214h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f17215i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f17216j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f17217k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f17218l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f17219m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f17220n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final float f17221o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f17222p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f17223q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f17224r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f17225s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Paint.Style f17226u;

        public b(b bVar) {
            this.f17210c = null;
            this.d = null;
            this.f17211e = null;
            this.f17212f = null;
            this.f17213g = PorterDuff.Mode.SRC_IN;
            this.f17214h = null;
            this.f17215i = 1.0f;
            this.f17216j = 1.0f;
            this.f17218l = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.f17219m = 0.0f;
            this.f17220n = 0.0f;
            this.f17221o = 0.0f;
            this.f17222p = 0;
            this.f17223q = 0;
            this.f17224r = 0;
            this.f17225s = 0;
            this.t = false;
            this.f17226u = Paint.Style.FILL_AND_STROKE;
            this.f17208a = bVar.f17208a;
            this.f17209b = bVar.f17209b;
            this.f17217k = bVar.f17217k;
            this.f17210c = bVar.f17210c;
            this.d = bVar.d;
            this.f17213g = bVar.f17213g;
            this.f17212f = bVar.f17212f;
            this.f17218l = bVar.f17218l;
            this.f17215i = bVar.f17215i;
            this.f17224r = bVar.f17224r;
            this.f17222p = bVar.f17222p;
            this.t = bVar.t;
            this.f17216j = bVar.f17216j;
            this.f17219m = bVar.f17219m;
            this.f17220n = bVar.f17220n;
            this.f17221o = bVar.f17221o;
            this.f17223q = bVar.f17223q;
            this.f17225s = bVar.f17225s;
            this.f17211e = bVar.f17211e;
            this.f17226u = bVar.f17226u;
            if (bVar.f17214h != null) {
                this.f17214h = new Rect(bVar.f17214h);
            }
        }

        public b(k kVar) {
            this.f17210c = null;
            this.d = null;
            this.f17211e = null;
            this.f17212f = null;
            this.f17213g = PorterDuff.Mode.SRC_IN;
            this.f17214h = null;
            this.f17215i = 1.0f;
            this.f17216j = 1.0f;
            this.f17218l = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.f17219m = 0.0f;
            this.f17220n = 0.0f;
            this.f17221o = 0.0f;
            this.f17222p = 0;
            this.f17223q = 0;
            this.f17224r = 0;
            this.f17225s = 0;
            this.t = false;
            this.f17226u = Paint.Style.FILL_AND_STROKE;
            this.f17208a = kVar;
            this.f17209b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f17190e = true;
            return gVar;
        }
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.b(context, attributeSet, i10, i11).a());
    }

    public g(b bVar) {
        this.f17188b = new n.f[4];
        this.f17189c = new n.f[4];
        this.d = new BitSet(8);
        this.f17191f = new Matrix();
        this.f17192g = new Path();
        this.f17193h = new Path();
        this.f17194i = new RectF();
        this.f17195j = new RectF();
        this.f17196k = new Region();
        this.f17197l = new Region();
        Paint paint = new Paint(1);
        this.f17199n = paint;
        Paint paint2 = new Paint(1);
        this.f17200o = paint2;
        this.f17201p = new uc.a();
        this.f17203r = new l();
        this.f17205u = new RectF();
        this.f17206v = true;
        this.f17187a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f17186w;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        s();
        r(getState());
        this.f17202q = new a();
    }

    public g(k kVar) {
        this(new b(kVar));
    }

    public final void b(RectF rectF, Path path) {
        l lVar = this.f17203r;
        b bVar = this.f17187a;
        lVar.a(bVar.f17208a, bVar.f17216j, rectF, this.f17202q, path);
        if (this.f17187a.f17215i != 1.0f) {
            Matrix matrix = this.f17191f;
            matrix.reset();
            float f10 = this.f17187a.f17215i;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f17205u, true);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z10) {
                b bVar = this.f17187a;
                float f10 = bVar.f17220n + bVar.f17221o + bVar.f17219m;
                nc.a aVar = bVar.f17209b;
                if (aVar != null) {
                    colorForState = aVar.a(f10, colorForState);
                }
            }
            return new PorterDuffColorFilter(colorForState, mode);
        }
        if (z10) {
            int color = paint.getColor();
            b bVar2 = this.f17187a;
            float f11 = bVar2.f17220n + bVar2.f17221o + bVar2.f17219m;
            nc.a aVar2 = bVar2.f17209b;
            int iA = aVar2 != null ? aVar2.a(f11, color) : color;
            if (iA != color) {
                porterDuffColorFilter = new PorterDuffColorFilter(iA, PorterDuff.Mode.SRC_IN);
            } else {
                porterDuffColorFilter = null;
            }
        } else {
            porterDuffColorFilter = null;
        }
        return porterDuffColorFilter;
    }

    public final void d(Canvas canvas) {
        if (this.d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i10 = this.f17187a.f17224r;
        Path path = this.f17192g;
        uc.a aVar = this.f17201p;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f16729a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            n.f fVar = this.f17188b[i11];
            int i12 = this.f17187a.f17223q;
            Matrix matrix = n.f.f17283a;
            fVar.a(matrix, aVar, i12, canvas);
            this.f17189c[i11].a(matrix, aVar, this.f17187a.f17223q, canvas);
        }
        if (this.f17206v) {
            b bVar = this.f17187a;
            int iSin = (int) (Math.sin(Math.toRadians(bVar.f17225s)) * ((double) bVar.f17224r));
            int iG = g();
            canvas.translate(-iSin, -iG);
            canvas.drawPath(path, f17186w);
            canvas.translate(iSin, iG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f17199n;
        paint.setColorFilter(this.f17204s);
        int alpha = paint.getAlpha();
        int i10 = this.f17187a.f17218l;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f17200o;
        paint2.setColorFilter(this.t);
        paint2.setStrokeWidth(this.f17187a.f17217k);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f17187a.f17218l;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z11 = this.f17190e;
        Path path = this.f17193h;
        Path path2 = this.f17192g;
        RectF rectF = this.f17195j;
        if (z11) {
            Paint.Style style = this.f17187a.f17226u;
            float f10 = -((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f17187a.f17208a;
            kVar.getClass();
            k.a aVar = new k.a(kVar);
            c bVar = kVar.f17234e;
            if (!(bVar instanceof i)) {
                bVar = new vc.b(f10, bVar);
            }
            aVar.f17245e = bVar;
            c bVar2 = kVar.f17235f;
            if (!(bVar2 instanceof i)) {
                bVar2 = new vc.b(f10, bVar2);
            }
            aVar.f17246f = bVar2;
            c bVar3 = kVar.f17237h;
            if (!(bVar3 instanceof i)) {
                bVar3 = new vc.b(f10, bVar3);
            }
            aVar.f17248h = bVar3;
            c bVar4 = kVar.f17236g;
            if (!(bVar4 instanceof i)) {
                bVar4 = new vc.b(f10, bVar4);
            }
            aVar.f17247g = bVar4;
            k kVar2 = new k(aVar);
            this.f17198m = kVar2;
            float f11 = this.f17187a.f17216j;
            rectF.set(f());
            Paint.Style style2 = this.f17187a.f17226u;
            float strokeWidth = (style2 == Paint.Style.FILL_AND_STROKE || style2 == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f17203r.a(kVar2, f11, rectF, null, path);
            b(f(), path2);
            this.f17190e = false;
        }
        b bVar5 = this.f17187a;
        int i12 = bVar5.f17222p;
        if (i12 == 1 || bVar5.f17223q <= 0) {
            z10 = false;
        } else {
            if (i12 != 2) {
                if (!((j() || path2.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true)) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        if (z10) {
            canvas.save();
            b bVar6 = this.f17187a;
            canvas.translate((int) (Math.sin(Math.toRadians(bVar6.f17225s)) * ((double) bVar6.f17224r)), g());
            if (this.f17206v) {
                RectF rectF2 = this.f17205u;
                int iWidth = (int) (rectF2.width() - getBounds().width());
                int iHeight = (int) (rectF2.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f17187a.f17223q * 2) + ((int) rectF2.width()) + iWidth, (this.f17187a.f17223q * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f12 = (getBounds().left - this.f17187a.f17223q) - iWidth;
                float f13 = (getBounds().top - this.f17187a.f17223q) - iHeight;
                canvas2.translate(-f12, -f13);
                d(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f12, f13, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                d(canvas);
            }
            canvas.restore();
        }
        b bVar7 = this.f17187a;
        Paint.Style style3 = bVar7.f17226u;
        if (style3 == Paint.Style.FILL_AND_STROKE || style3 == Paint.Style.FILL) {
            e(canvas, paint, path2, bVar7.f17208a, f());
        }
        Paint.Style style4 = this.f17187a.f17226u;
        if ((style4 == Paint.Style.FILL_AND_STROKE || style4 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
            k kVar3 = this.f17198m;
            rectF.set(f());
            Paint.Style style5 = this.f17187a.f17226u;
            float strokeWidth2 = (style5 == Paint.Style.FILL_AND_STROKE || style5 == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            e(canvas, paint2, path, kVar3, rectF);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.e(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.f17235f.a(rectF) * this.f17187a.f17216j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public final RectF f() {
        RectF rectF = this.f17194i;
        rectF.set(getBounds());
        return rectF;
    }

    public final int g() {
        b bVar = this.f17187a;
        return (int) (Math.cos(Math.toRadians(bVar.f17225s)) * ((double) bVar.f17224r));
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f17187a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f17187a.f17222p == 2) {
            return;
        }
        if (j()) {
            outline.setRoundRect(getBounds(), h() * this.f17187a.f17216j);
            return;
        }
        RectF rectFF = f();
        Path path = this.f17192g;
        b(rectFF, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f17187a.f17214h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f17196k;
        region.set(bounds);
        RectF rectFF = f();
        Path path = this.f17192g;
        b(rectFF, path);
        Region region2 = this.f17197l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        return this.f17187a.f17208a.f17234e.a(f());
    }

    public final void i(Context context) {
        this.f17187a.f17209b = new nc.a(context);
        t();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f17190e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f17187a.f17212f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f17187a.f17211e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f17187a.d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f17187a.f17210c) != null && colorStateList4.isStateful())));
    }

    public final boolean j() {
        return this.f17187a.f17208a.e(f());
    }

    public final void k(float f10) {
        b bVar = this.f17187a;
        if (bVar.f17220n != f10) {
            bVar.f17220n = f10;
            t();
        }
    }

    public final void l(ColorStateList colorStateList) {
        b bVar = this.f17187a;
        if (bVar.f17210c != colorStateList) {
            bVar.f17210c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m(float f10) {
        b bVar = this.f17187a;
        if (bVar.f17216j != f10) {
            bVar.f17216j = f10;
            this.f17190e = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f17187a = new b(this.f17187a);
        return this;
    }

    public final void n(Paint.Style style) {
        this.f17187a.f17226u = style;
        super.invalidateSelf();
    }

    public final void o() {
        this.f17201p.a(-12303292);
        this.f17187a.t = false;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f17190e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, qc.g.b
    public boolean onStateChange(int[] iArr) {
        boolean z10 = r(iArr) || s();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public final void p() {
        b bVar = this.f17187a;
        if (bVar.f17222p != 2) {
            bVar.f17222p = 2;
            super.invalidateSelf();
        }
    }

    public final void q(ColorStateList colorStateList) {
        b bVar = this.f17187a;
        if (bVar.d != colorStateList) {
            bVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean r(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f17187a.f17210c == null || color2 == (colorForState2 = this.f17187a.f17210c.getColorForState(iArr, (color2 = (paint2 = this.f17199n).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f17187a.d == null || color == (colorForState = this.f17187a.d.getColorForState(iArr, (color = (paint = this.f17200o).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean s() {
        PorterDuffColorFilter porterDuffColorFilter = this.f17204s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        b bVar = this.f17187a;
        this.f17204s = c(bVar.f17212f, bVar.f17213g, this.f17199n, true);
        b bVar2 = this.f17187a;
        this.t = c(bVar2.f17211e, bVar2.f17213g, this.f17200o, false);
        b bVar3 = this.f17187a;
        if (bVar3.t) {
            this.f17201p.a(bVar3.f17212f.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f17204s) && Objects.equals(porterDuffColorFilter2, this.t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        b bVar = this.f17187a;
        if (bVar.f17218l != i10) {
            bVar.f17218l = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17187a.getClass();
        super.invalidateSelf();
    }

    @Override // vc.o
    public final void setShapeAppearanceModel(k kVar) {
        this.f17187a.f17208a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f17187a.f17212f = colorStateList;
        s();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f17187a;
        if (bVar.f17213g != mode) {
            bVar.f17213g = mode;
            s();
            super.invalidateSelf();
        }
    }

    public final void t() {
        b bVar = this.f17187a;
        float f10 = bVar.f17220n + bVar.f17221o;
        bVar.f17223q = (int) Math.ceil(0.75f * f10);
        this.f17187a.f17224r = (int) Math.ceil(f10 * 0.25f);
        s();
        super.invalidateSelf();
    }
}
