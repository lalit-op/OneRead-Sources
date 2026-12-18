package k6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import c6.k;
import com.airbnb.lottie.model.layer.Layer;
import j6.i;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.airbnb.lottie.model.layer.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e6.c f13340w;

    public d(k kVar, Layer layer) {
        super(kVar, layer);
        e6.c cVar = new e6.c(kVar, this, new i(layer.f5265a, "__container", false));
        this.f13340w = cVar;
        cVar.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        this.f13340w.c(rectF, this.f5297l, z10);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        this.f13340w.f(canvas, matrix, i10);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void n(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        this.f13340w.e(dVar, i10, arrayList, dVar2);
    }
}
