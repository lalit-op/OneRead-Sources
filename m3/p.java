package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class p extends l {
    public p(i2.g gVar) {
        super(gVar);
    }

    @Override // m3.l, j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL != null && i13 > eVarL.getY()) {
            while (eVarL != null) {
                if (i13 >= eVarL.getY()) {
                    if (i13 < eVarL.a((byte) 1) + eVarL.getY()) {
                        break;
                    }
                }
                eVarL = eVarL.l();
            }
        }
        if (eVarL == null) {
            eVarL = this.f12670m;
        }
        if (eVarL != null) {
            return eVarL.C(i12, i13, z10);
        }
        return -1L;
    }

    @Override // m3.l, j2.a, j2.e
    public final void dispose() {
        super.dispose();
    }

    @Override // m3.l, j2.e
    public final short getType() {
        return (short) 9;
    }

    @Override // m3.l, j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        boolean z10;
        float f11;
        float f12;
        p pVar = this;
        float f13 = (pVar.f12660b * f10) + i10;
        float f14 = (pVar.f12661c * f10) + i11;
        m mVar = (m) pVar.f12670m;
        Rect clipBounds = canvas.getClipBounds();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        b1.c.b(paint);
        m mVar2 = mVar;
        while (mVar2 != null) {
            float f15 = (mVar2.f12660b * f10) + f13;
            float f16 = (mVar2.f12661c * f10) + f14;
            float f17 = mVar2.f12662e * f10;
            float f18 = 0.0f;
            c cVar = (c) mVar2.f12670m;
            float f19 = 0.0f;
            while (true) {
                boolean z11 = true;
                while (true) {
                    if (cVar != null) {
                        int i12 = (int) f15;
                        float f20 = f14;
                        int i13 = (int) f16;
                        if (!cVar.f(clipBounds, i12, i13, f10)) {
                            f17 = f17;
                            f13 = f13;
                            f15 = f15;
                            cVar = cVar;
                        } else if (!cVar.f14292q || cVar.f14291p) {
                            float f21 = (cVar.f12661c * f10) + f16;
                            if (z11) {
                                f11 = (cVar.f12660b * f10) + f15;
                                z10 = false;
                            } else {
                                z10 = z11;
                                f11 = f19 + f18;
                            }
                            float fA = cVar.a((byte) 0) * f10;
                            float fMax = Math.max(cVar.f12662e * f10, f17);
                            float f22 = f11 + fA;
                            if (cVar.G() && Math.abs(f22 - ((pVar.d * f10) + f13)) <= 10.0f) {
                                f22 = (pVar.d * f10) + f13;
                            }
                            float f23 = f22;
                            if (cVar.f14294s != -1) {
                                int color = paint.getColor();
                                paint.setColor(cVar.f14294s);
                                paint.setStyle(Paint.Style.FILL);
                                f12 = f23;
                                canvas.drawRect(f11, f21, f12, f21 + fMax, paint);
                                paint.setColor(color);
                            } else {
                                f12 = f23;
                            }
                            paint.setStyle(Paint.Style.STROKE);
                            float f24 = f21 + fMax;
                            canvas.drawRect(f11, f21, f12, f24, paint);
                            canvas.save();
                            f19 = f11;
                            canvas.clipRect(f19, f21, f12, f24);
                            cVar.s(i12, i13, f10, canvas);
                            canvas.restore();
                            f18 = fA;
                            z11 = z10;
                        } else {
                            cVar = (c) cVar.f12672o;
                            f14 = f20;
                        }
                        cVar = (c) cVar.f12672o;
                        pVar = this;
                        f14 = f20;
                        clipBounds = clipBounds;
                        f17 = f17;
                        f13 = f13;
                        f15 = f15;
                    }
                }
            }
            mVar2 = (m) mVar2.f12672o;
            pVar = this;
            f14 = f14;
            clipBounds = clipBounds;
            f13 = f13;
        }
    }

    @Override // m3.l, j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarV = v(j10, 10, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
