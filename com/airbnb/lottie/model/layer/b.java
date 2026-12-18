package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c6.e;
import c6.k;
import c6.p;
import java.util.ArrayList;
import java.util.List;
import k6.c;
import k6.d;
import k6.f;
import m6.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.airbnb.lottie.model.layer.a {
    public final Paint A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public f6.a<Float, Float> f5309w;
    public final ArrayList x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f5310y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f5311z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5312a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f5312a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5312a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(k kVar, Layer layer, List<Layer> list, e eVar) {
        com.airbnb.lottie.model.layer.a aVar;
        com.airbnb.lottie.model.layer.a dVar;
        super(kVar, layer);
        this.x = new ArrayList();
        this.f5310y = new RectF();
        this.f5311z = new RectF();
        this.A = new Paint();
        i6.b bVar = layer.f5282s;
        if (bVar != null) {
            f6.a<Float, Float> aVarE = bVar.e();
            this.f5309w = aVarE;
            d(aVarE);
            this.f5309w.a(this);
        } else {
            this.f5309w = null;
        }
        t3.e eVar2 = new t3.e(eVar.f4909i.size());
        int size = list.size() - 1;
        com.airbnb.lottie.model.layer.a aVar2 = null;
        while (true) {
            if (size < 0) {
                for (int i10 = 0; i10 < eVar2.g(); i10++) {
                    if (eVar2.f16191a) {
                        eVar2.d();
                    }
                    com.airbnb.lottie.model.layer.a aVar3 = (com.airbnb.lottie.model.layer.a) eVar2.e(eVar2.f16192b[i10], null);
                    if (aVar3 != null && (aVar = (com.airbnb.lottie.model.layer.a) eVar2.e(aVar3.f5299n.f5269f, null)) != null) {
                        aVar3.f5303r = aVar;
                    }
                }
                return;
            }
            Layer layer2 = list.get(size);
            switch (com.airbnb.lottie.model.layer.a.C0048a.f5307a[layer2.f5268e.ordinal()]) {
                case 1:
                    dVar = new d(kVar, layer2);
                    break;
                case 2:
                    dVar = new b(kVar, layer2, eVar.f4904c.get(layer2.f5270g), eVar);
                    break;
                case 3:
                    dVar = new k6.e(kVar, layer2);
                    break;
                case 4:
                    dVar = new k6.b(kVar, layer2);
                    break;
                case 5:
                    dVar = new c(kVar, layer2);
                    break;
                case 6:
                    dVar = new f(kVar, layer2);
                    break;
                default:
                    StringBuilder sb2 = new StringBuilder("Unknown layer type ");
                    sb2.append(layer2.f5268e);
                    m6.c.b(sb2.toString());
                    dVar = null;
                    break;
            }
            if (dVar != null) {
                eVar2.f(dVar.f5299n.d, dVar);
                if (aVar2 != null) {
                    aVar2.f5302q = dVar;
                    aVar2 = null;
                } else {
                    this.x.add(0, dVar);
                    int i11 = a.f5312a[layer2.f5283u.ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        aVar2 = dVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        ArrayList arrayList = this.x;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f5310y;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((com.airbnb.lottie.model.layer.a) arrayList.get(size)).c(rectF2, this.f5297l, true);
            rectF.union(rectF2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        super.g(cVar, obj);
        if (obj == p.A) {
            if (cVar == null) {
                f6.a<Float, Float> aVar = this.f5309w;
                if (aVar != null) {
                    aVar.j(null);
                    return;
                }
                return;
            }
            f6.p pVar = new f6.p(cVar, null);
            this.f5309w = pVar;
            pVar.a(this);
            d(this.f5309w);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        RectF rectF = this.f5311z;
        Layer layer = this.f5299n;
        rectF.set(0.0f, 0.0f, layer.f5278o, layer.f5279p);
        matrix.mapRect(rectF);
        boolean z10 = this.f5298m.f4945p;
        ArrayList arrayList = this.x;
        boolean z11 = z10 && arrayList.size() > 1 && i10 != 255;
        if (z11) {
            Paint paint = this.A;
            paint.setAlpha(i10);
            g.e(canvas, rectF, paint, 31);
        } else {
            canvas.save();
        }
        if (z11) {
            i10 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!rectF.isEmpty() ? canvas.clipRect(rectF) : true) {
                ((com.airbnb.lottie.model.layer.a) arrayList.get(size)).f(canvas, matrix, i10);
            }
        }
        canvas.restore();
        fd.b.v();
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void n(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.x;
            if (i11 >= arrayList2.size()) {
                return;
            }
            ((com.airbnb.lottie.model.layer.a) arrayList2.get(i11)).e(dVar, i10, arrayList, dVar2);
            i11++;
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void o(float f10) {
        super.o(f10);
        f6.a<Float, Float> aVar = this.f5309w;
        Layer layer = this.f5299n;
        if (aVar != null) {
            e eVar = this.f5298m.f4932b;
            f10 = ((aVar.f().floatValue() * layer.f5266b.f4913m) - layer.f5266b.f4911k) / ((eVar.f4912l - eVar.f4911k) + 0.01f);
        }
        if (this.f5309w == null) {
            e eVar2 = layer.f5266b;
            f10 -= layer.f5277n / (eVar2.f4912l - eVar2.f4911k);
        }
        float f11 = layer.f5276m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((com.airbnb.lottie.model.layer.a) arrayList.get(size)).o(f10);
            }
        }
    }
}
