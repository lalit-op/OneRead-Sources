package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Paint f14295v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Path f14296w;

    public d(i2.g gVar, i2.g gVar2) {
        super(gVar, gVar2);
    }

    @Override // m3.f
    public final void L(i2.g gVar, i2.g gVar2) {
        super.L(gVar, gVar2);
        Paint paint = new Paint();
        this.f14295v = paint;
        paint.setColor(this.f14300p.d);
        this.f14295v.setStyle(Paint.Style.STROKE);
        this.f14295v.setAntiAlias(true);
        b1.c.b(this.f14295v);
        this.f14296w = new Path();
    }

    @Override // m3.f, j2.a, j2.e
    public final void dispose() {
        super.dispose();
        this.f14301q = null;
    }

    @Override // m3.f, j2.e
    public final short getType() {
        return (short) 14;
    }

    @Override // m3.f, j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        super.s(i10, i11, f10, canvas);
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        int i14 = (int) (this.d * f10);
        int i15 = (int) (this.f12662e * f10);
        byte b10 = this.f14300p.f12684m;
        if (b10 == 0) {
            canvas.drawArc(new RectF(i12, i13, i12 + i14, i13 + i15), 0.0f, 360.0f, false, this.f14295v);
            return;
        }
        if (b10 == 1) {
            canvas.drawRect(i12, i13, i12 + i14, i13 + i15, this.f14295v);
            return;
        }
        if (b10 == 2) {
            this.f14296w.reset();
            this.f14296w.moveTo((i14 / 2) + i12, i13);
            float f11 = i13 + i15;
            this.f14296w.lineTo(i12, f11);
            this.f14296w.lineTo(i12 + i14, f11);
        } else {
            if (b10 != 3) {
                return;
            }
            this.f14296w.reset();
            float f12 = (i14 / 2) + i12;
            this.f14296w.moveTo(f12, i13);
            float f13 = (i15 / 2) + i13;
            this.f14296w.lineTo(i12, f13);
            this.f14296w.lineTo(f12, i13 + i15);
            this.f14296w.lineTo(i12 + i14, f13);
        }
        this.f14296w.close();
        canvas.drawPath(this.f14296w, this.f14295v);
    }
}
