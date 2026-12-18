package pc;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import vc.k;
import vc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f15341b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15351m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f15353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f15354p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f15340a = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f15342c = new Path();
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f15343e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f15344f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15345g = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15352n = true;

    public class a extends Drawable.ConstantState {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return b.this;
        }
    }

    public b(k kVar) {
        this.f15353o = kVar;
        Paint paint = new Paint(1);
        this.f15341b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10 = this.f15352n;
        Paint paint = this.f15341b;
        Rect rect = this.d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f15346h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{g4.a.b(this.f15347i, this.f15351m), g4.a.b(this.f15348j, this.f15351m), g4.a.b(g4.a.d(this.f15348j, 0), this.f15351m), g4.a.b(g4.a.d(this.f15350l, 0), this.f15351m), g4.a.b(this.f15350l, this.f15351m), g4.a.b(this.f15349k, this.f15351m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f15352n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f15343e;
        rectF.set(rect);
        vc.c cVar = this.f15353o.f17234e;
        RectF rectF2 = this.f15344f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        k kVar = this.f15353o;
        rectF2.set(getBounds());
        if (kVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f15345g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f15346h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        k kVar = this.f15353o;
        RectF rectF = this.f15344f;
        rectF.set(getBounds());
        if (kVar.e(rectF)) {
            vc.c cVar = this.f15353o.f17234e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.d;
        copyBounds(rect);
        RectF rectF2 = this.f15343e;
        rectF2.set(rect);
        k kVar2 = this.f15353o;
        Path path = this.f15342c;
        this.f15340a.a(kVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        k kVar = this.f15353o;
        RectF rectF = this.f15344f;
        rectF.set(getBounds());
        if (!kVar.e(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f15346h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f15354p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f15352n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f15354p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f15351m)) != this.f15351m) {
            this.f15352n = true;
            this.f15351m = colorForState;
        }
        if (this.f15352n) {
            invalidateSelf();
        }
        return this.f15352n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f15341b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f15341b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
