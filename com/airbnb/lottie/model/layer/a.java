package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c6.k;
import c6.t;
import com.airbnb.lottie.model.content.Mask;
import e6.d;
import f6.c;
import f6.g;
import f6.o;
import h6.e;
import i6.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d, f6.a.InterfaceC0111a, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5287a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f5288b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d6.a f5289c = new d6.a(1);
    public final d6.a d = new d6.a(PorterDuff.Mode.DST_IN, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d6.a f5290e = new d6.a(PorterDuff.Mode.DST_OUT, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d6.a f5291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d6.a f5292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f5293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f5294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f5295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f5296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f5297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f5298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Layer f5299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g f5300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f5301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f5302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f5303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<a> f5304s;
    public final ArrayList t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o f5305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5306v;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0048a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5308b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f5308b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5308b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5308b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5308b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f5307a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5307a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5307a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5307a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5307a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5307a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5307a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(k kVar, Layer layer) {
        d6.a aVar = new d6.a(1);
        this.f5291f = aVar;
        this.f5292g = new d6.a(PorterDuff.Mode.CLEAR);
        this.f5293h = new RectF();
        this.f5294i = new RectF();
        this.f5295j = new RectF();
        this.f5296k = new RectF();
        this.f5297l = new Matrix();
        this.t = new ArrayList();
        this.f5306v = true;
        this.f5298m = kVar;
        this.f5299n = layer;
        alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), layer.f5267c, "#draw");
        aVar.setXfermode(layer.f5283u == Layer.MatteType.INVERT ? new PorterDuffXfermode(PorterDuff.Mode.DST_OUT) : new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        i iVar = layer.f5272i;
        iVar.getClass();
        o oVar = new o(iVar);
        this.f5305u = oVar;
        oVar.b(this);
        List<Mask> list = layer.f5271h;
        if (list != null && !list.isEmpty()) {
            g gVar = new g(list);
            this.f5300o = gVar;
            Iterator it = ((List) gVar.f11069a).iterator();
            while (it.hasNext()) {
                ((f6.a) it.next()).a(this);
            }
            for (f6.a<?, ?> aVar2 : (List) this.f5300o.f11070b) {
                d(aVar2);
                aVar2.a(this);
            }
        }
        Layer layer2 = this.f5299n;
        if (layer2.t.isEmpty()) {
            if (true != this.f5306v) {
                this.f5306v = true;
                this.f5298m.invalidateSelf();
                return;
            }
            return;
        }
        c cVar = new c(layer2.t);
        this.f5301p = cVar;
        cVar.f11057b = true;
        cVar.a(new k6.a(this));
        boolean z10 = this.f5301p.f().floatValue() == 1.0f;
        if (z10 != this.f5306v) {
            this.f5306v = z10;
            this.f5298m.invalidateSelf();
        }
        d(this.f5301p);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f5298m.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<e6.b> list, List<e6.b> list2) {
    }

    @Override // e6.d
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f5293h.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.f5297l;
        matrix2.set(matrix);
        if (z10) {
            List<a> list = this.f5304s;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        matrix2.preConcat(this.f5304s.get(size).f5305u.d());
                    }
                }
            } else {
                a aVar = this.f5303r;
                if (aVar != null) {
                    matrix2.preConcat(aVar.f5305u.d());
                }
            }
        }
        matrix2.preConcat(this.f5305u.d());
    }

    public final void d(f6.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.t.add(aVar);
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        Layer layer = this.f5299n;
        if (dVar.c(i10, layer.f5267c)) {
            String str = layer.f5267c;
            if (!"__container".equals(str)) {
                dVar2.getClass();
                h6.d dVar3 = new h6.d(dVar2);
                dVar3.f11810a.add(str);
                if (dVar.a(i10, str)) {
                    h6.d dVar4 = new h6.d(dVar3);
                    dVar4.f11811b = this;
                    arrayList.add(dVar4);
                }
                dVar2 = dVar3;
            }
            if (dVar.d(i10, str)) {
                n(dVar, dVar.b(i10, str) + i10, arrayList, dVar2);
            }
        }
    }

    @Override // e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        float f10;
        boolean z10;
        if (this.f5306v) {
            Layer layer = this.f5299n;
            if (!layer.f5284v) {
                h();
                Matrix matrix2 = this.f5288b;
                matrix2.reset();
                matrix2.set(matrix);
                int i11 = 1;
                for (int size = this.f5304s.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.f5304s.get(size).f5305u.d());
                }
                fd.b.v();
                o oVar = this.f5305u;
                f6.a<Integer, Integer> aVar = oVar.f11093j;
                int iA = (int) a.a.a(i10 / 255.0f, aVar == null ? 100 : aVar.f().intValue(), 100.0f, 255.0f);
                if ((this.f5302q != null) || k()) {
                    RectF rectF = this.f5293h;
                    c(rectF, matrix2, false);
                    if ((this.f5302q != null) && layer.f5283u != Layer.MatteType.INVERT) {
                        RectF rectF2 = this.f5295j;
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        this.f5302q.c(rectF2, matrix, true);
                        if (!rectF.intersect(rectF2)) {
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                    matrix2.preConcat(oVar.d());
                    RectF rectF3 = this.f5294i;
                    rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                    boolean zK = k();
                    Path path = this.f5287a;
                    int i12 = 2;
                    g gVar = this.f5300o;
                    if (!zK) {
                        f10 = 0.0f;
                        break;
                    }
                    int size2 = ((List) gVar.f11071c).size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size2) {
                            Mask mask = (Mask) ((List) gVar.f11071c).get(i13);
                            path.set((Path) ((f6.a) ((List) gVar.f11069a).get(i13)).f());
                            path.transform(matrix2);
                            int i14 = C0048a.f5308b[mask.f5218a.ordinal()];
                            if (i14 != i11 && i14 != i12 && ((i14 != 3 && i14 != 4) || !mask.d)) {
                                RectF rectF4 = this.f5296k;
                                path.computeBounds(rectF4, false);
                                if (i13 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                                i13++;
                                i11 = 1;
                                i12 = 2;
                            }
                        } else if (!rectF.intersect(rectF3)) {
                            f10 = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            break;
                        }
                        f10 = 0.0f;
                        break;
                    }
                    if (!rectF.intersect(f10, f10, canvas.getWidth(), canvas.getHeight())) {
                        rectF.set(f10, f10, f10, f10);
                    }
                    fd.b.v();
                    if (!rectF.isEmpty()) {
                        d6.a aVar2 = this.f5289c;
                        aVar2.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                        m6.g.e(canvas, rectF, aVar2, 31);
                        fd.b.v();
                        i(canvas);
                        j(canvas, matrix2, iA);
                        fd.b.v();
                        if (k()) {
                            d6.a aVar3 = this.d;
                            m6.g.e(canvas, rectF, aVar3, 19);
                            if (Build.VERSION.SDK_INT < 28) {
                                i(canvas);
                            }
                            fd.b.v();
                            for (int i15 = 0; i15 < ((List) gVar.f11071c).size(); i15++) {
                                Mask mask2 = (Mask) ((List) gVar.f11071c).get(i15);
                                f6.a aVar4 = (f6.a) ((List) gVar.f11069a).get(i15);
                                f6.a aVar5 = (f6.a) ((List) gVar.f11070b).get(i15);
                                int i16 = C0048a.f5308b[mask2.f5218a.ordinal()];
                                if (i16 != 1) {
                                    d6.a aVar6 = this.f5290e;
                                    boolean z11 = mask2.d;
                                    if (i16 == 2) {
                                        if (i15 == 0) {
                                            aVar2.setColor(-16777216);
                                            aVar2.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                                            canvas.drawRect(rectF, aVar2);
                                        }
                                        if (z11) {
                                            m6.g.e(canvas, rectF, aVar6, 31);
                                            canvas.drawRect(rectF, aVar2);
                                            aVar6.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                            path.set((Path) aVar4.f());
                                            path.transform(matrix2);
                                            canvas.drawPath(path, aVar6);
                                            canvas.restore();
                                        } else {
                                            path.set((Path) aVar4.f());
                                            path.transform(matrix2);
                                            canvas.drawPath(path, aVar6);
                                        }
                                    } else if (i16 != 3) {
                                        if (i16 == 4) {
                                            if (z11) {
                                                m6.g.e(canvas, rectF, aVar2, 31);
                                                canvas.drawRect(rectF, aVar2);
                                                path.set((Path) aVar4.f());
                                                path.transform(matrix2);
                                                aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                                canvas.drawPath(path, aVar6);
                                                canvas.restore();
                                            } else {
                                                path.set((Path) aVar4.f());
                                                path.transform(matrix2);
                                                aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                                canvas.drawPath(path, aVar2);
                                            }
                                        }
                                    } else if (z11) {
                                        m6.g.e(canvas, rectF, aVar3, 31);
                                        canvas.drawRect(rectF, aVar2);
                                        aVar6.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar6);
                                        canvas.restore();
                                    } else {
                                        m6.g.e(canvas, rectF, aVar3, 31);
                                        path.set((Path) aVar4.f());
                                        path.transform(matrix2);
                                        aVar2.setAlpha((int) (((Integer) aVar5.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, aVar2);
                                        canvas.restore();
                                    }
                                } else {
                                    if (((List) gVar.f11069a).isEmpty()) {
                                        z10 = false;
                                        break;
                                    }
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= ((List) gVar.f11071c).size()) {
                                            z10 = true;
                                            break;
                                        } else {
                                            if (((Mask) ((List) gVar.f11071c).get(i17)).f5218a != Mask.MaskMode.MASK_MODE_NONE) {
                                                z10 = false;
                                                break;
                                            }
                                            i17++;
                                        }
                                    }
                                    if (z10) {
                                        aVar2.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                                        canvas.drawRect(rectF, aVar2);
                                    }
                                }
                            }
                            canvas.restore();
                            fd.b.v();
                        }
                        if (this.f5302q != null) {
                            m6.g.e(canvas, rectF, this.f5291f, 19);
                            fd.b.v();
                            i(canvas);
                            this.f5302q.f(canvas, matrix, iA);
                            canvas.restore();
                            fd.b.v();
                            fd.b.v();
                        }
                        canvas.restore();
                    }
                    fd.b.v();
                    l();
                    return;
                }
                matrix2.preConcat(oVar.d());
                j(canvas, matrix2, iA);
                fd.b.v();
                fd.b.v();
                l();
                return;
            }
        }
        fd.b.v();
    }

    @Override // h6.e
    public void g(n6.c cVar, Object obj) {
        this.f5305u.c(cVar, obj);
    }

    @Override // e6.b
    public final String getName() {
        return this.f5299n.f5267c;
    }

    public final void h() {
        if (this.f5304s != null) {
            return;
        }
        if (this.f5303r == null) {
            this.f5304s = Collections.emptyList();
            return;
        }
        this.f5304s = new ArrayList();
        for (a aVar = this.f5303r; aVar != null; aVar = aVar.f5303r) {
            this.f5304s.add(aVar);
        }
    }

    public final void i(Canvas canvas) {
        RectF rectF = this.f5293h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f5292g);
        fd.b.v();
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i10);

    public final boolean k() {
        g gVar = this.f5300o;
        return (gVar == null || ((List) gVar.f11069a).isEmpty()) ? false : true;
    }

    public final void l() {
        t tVar = this.f5298m.f4932b.f4902a;
        String str = this.f5299n.f5267c;
        if (!tVar.f5009a) {
            return;
        }
        HashMap map = tVar.f5011c;
        m6.e eVar = (m6.e) map.get(str);
        if (eVar == null) {
            eVar = new m6.e();
            map.put(str, eVar);
        }
        int i10 = eVar.f14381a + 1;
        eVar.f14381a = i10;
        if (i10 == Integer.MAX_VALUE) {
            eVar.f14381a = i10 / 2;
        }
        if (!str.equals("__container")) {
            return;
        }
        Iterator it = tVar.f5010b.iterator();
        while (true) {
            t3.g.a aVar = (t3.g.a) it;
            if (!aVar.hasNext()) {
                return;
            } else {
                ((t.a) aVar.next()).a();
            }
        }
    }

    public final void m(f6.a<?, ?> aVar) {
        this.t.remove(aVar);
    }

    public void n(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
    }

    public void o(float f10) {
        o oVar = this.f5305u;
        f6.a<Integer, Integer> aVar = oVar.f11093j;
        if (aVar != null) {
            aVar.i(f10);
        }
        f6.a<?, Float> aVar2 = oVar.f11096m;
        if (aVar2 != null) {
            aVar2.i(f10);
        }
        f6.a<?, Float> aVar3 = oVar.f11097n;
        if (aVar3 != null) {
            aVar3.i(f10);
        }
        f6.a<PointF, PointF> aVar4 = oVar.f11089f;
        if (aVar4 != null) {
            aVar4.i(f10);
        }
        f6.a<?, PointF> aVar5 = oVar.f11090g;
        if (aVar5 != null) {
            aVar5.i(f10);
        }
        f6.a<n6.d, n6.d> aVar6 = oVar.f11091h;
        if (aVar6 != null) {
            aVar6.i(f10);
        }
        f6.a<Float, Float> aVar7 = oVar.f11092i;
        if (aVar7 != null) {
            aVar7.i(f10);
        }
        c cVar = oVar.f11094k;
        if (cVar != null) {
            cVar.i(f10);
        }
        c cVar2 = oVar.f11095l;
        if (cVar2 != null) {
            cVar2.i(f10);
        }
        int i10 = 0;
        g gVar = this.f5300o;
        if (gVar != null) {
            for (int i11 = 0; i11 < ((List) gVar.f11069a).size(); i11++) {
                ((f6.a) ((List) gVar.f11069a).get(i11)).i(f10);
            }
        }
        float f11 = this.f5299n.f5276m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        c cVar3 = this.f5301p;
        if (cVar3 != null) {
            cVar3.i(f10 / f11);
        }
        a aVar8 = this.f5302q;
        if (aVar8 != null) {
            aVar8.o(aVar8.f5299n.f5276m * f10);
        }
        while (true) {
            ArrayList arrayList = this.t;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((f6.a) arrayList.get(i10)).i(f10);
            i10++;
        }
    }
}
