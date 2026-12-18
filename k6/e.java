package k6;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import c6.k;
import com.airbnb.lottie.model.layer.Layer;
import f6.p;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.airbnb.lottie.model.layer.a {
    public final Layer A;
    public p B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f13341w;
    public final d6.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f13342y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Path f13343z;

    public e(k kVar, Layer layer) {
        super(kVar, layer);
        this.f13341w = new RectF();
        d6.a aVar = new d6.a();
        this.x = aVar;
        this.f13342y = new float[8];
        this.f13343z = new Path();
        this.A = layer;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(layer.f5275l);
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        RectF rectF2 = this.f13341w;
        Layer layer = this.A;
        rectF2.set(0.0f, 0.0f, layer.f5273j, layer.f5274k);
        this.f5297l.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // com.airbnb.lottie.model.layer.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        super.g(cVar, obj);
        if (obj == c6.p.C) {
            if (cVar == null) {
                this.B = null;
            } else {
                this.B = new p(cVar, null);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        Layer layer = this.A;
        int iAlpha = Color.alpha(layer.f5275l);
        if (iAlpha == 0) {
            return;
        }
        f6.a<Integer, Integer> aVar = this.f5305u.f11093j;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (aVar == null ? 100 : aVar.f().intValue())) / 100.0f) * (i10 / 255.0f) * 255.0f);
        d6.a aVar2 = this.x;
        aVar2.setAlpha(iIntValue);
        p pVar = this.B;
        if (pVar != null) {
            aVar2.setColorFilter((ColorFilter) pVar.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f13342y;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f10 = layer.f5273j;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = f10;
            float f11 = layer.f5274k;
            fArr[5] = f11;
            fArr[6] = 0.0f;
            fArr[7] = f11;
            matrix.mapPoints(fArr);
            Path path = this.f13343z;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, aVar2);
        }
    }
}
