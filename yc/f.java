package yc;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends vc.g {
    public final Paint x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f19264y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19265z;

    public f() {
        this(null);
    }

    public f(vc.k kVar) {
        super(kVar == null ? new vc.k() : kVar);
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f19264y = new RectF();
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        } else {
            this.f19265z = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas);
        canvas.drawRect(this.f19264y, this.x);
        if (getCallback() instanceof View) {
            return;
        }
        canvas.restoreToCount(this.f19265z);
    }

    public final void u(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f19264y;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }
}
