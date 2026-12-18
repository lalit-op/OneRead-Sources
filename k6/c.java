package k6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import c6.k;
import com.airbnb.lottie.model.layer.Layer;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.airbnb.lottie.model.layer.a {
    public c(k kVar, Layer layer) {
        super(kVar, layer);
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
    }
}
