package s3;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15994a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f15996c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15997e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f16000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f16001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f16002j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15998f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15999g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f16003k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f15995b = new Paint(5);

    public b(float f10, ColorStateList colorStateList) {
        this.f15994a = f10;
        b(colorStateList);
        this.f15996c = new RectF();
        this.d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f16000h = colorStateList;
        this.f15995b.setColor(colorStateList.getColorForState(getState(), this.f16000h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f15996c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.d;
        rect2.set(rect);
        if (this.f15998f) {
            float fA = c.a(this.f15997e, this.f15994a, this.f15999g);
            float f10 = this.f15997e;
            float f11 = this.f15994a;
            if (this.f15999g) {
                f10 = (float) (((1.0d - c.f16004a) * ((double) f11)) + ((double) f10));
            }
            rect2.inset((int) Math.ceil(f10), (int) Math.ceil(fA));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f15995b;
        if (this.f16001i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f16001i);
            z10 = true;
        }
        RectF rectF = this.f15996c;
        float f10 = this.f15994a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.d, this.f15994a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f16002j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f16000h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f16000h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f15995b;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f16002j;
        if (colorStateList2 == null || (mode = this.f16003k) == null) {
            return z10;
        }
        this.f16001i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f15995b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f15995b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f16002j = colorStateList;
        this.f16001i = a(colorStateList, this.f16003k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f16003k = mode;
        this.f16001i = a(this.f16002j, mode);
        invalidateSelf();
    }
}
