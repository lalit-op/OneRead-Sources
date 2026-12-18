package e6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d, l, f6.a.InterfaceC0111a, h6.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d6.a f10597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f10598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f10599c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f10600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f10601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f10603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c6.k f10604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f10605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f6.o f10606k;

    public c(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.i iVar) {
        i6.i iVar2;
        String str = iVar.f12879a;
        boolean z10 = iVar.f12881c;
        List<j6.b> list = iVar.f12880b;
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVarA = list.get(i10).a(kVar, aVar);
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            j6.b bVar = list.get(i11);
            if (bVar instanceof i6.i) {
                iVar2 = (i6.i) bVar;
                this(kVar, aVar, str, z10, arrayList, iVar2);
            }
        }
        iVar2 = null;
        this(kVar, aVar, str, z10, arrayList, iVar2);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10604i.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        int size = list.size();
        List<b> list3 = this.f10603h;
        ArrayList arrayList = new ArrayList(list3.size() + size);
        arrayList.addAll(list);
        for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
            b bVar = list3.get(size2);
            bVar.b(arrayList, list3.subList(0, size2));
            arrayList.add(bVar);
        }
    }

    @Override // e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f10599c;
        matrix2.set(matrix);
        f6.o oVar = this.f10606k;
        if (oVar != null) {
            matrix2.preConcat(oVar.d());
        }
        RectF rectF2 = this.f10600e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        List<b> list = this.f10603h;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            b bVar = list.get(size);
            if (bVar instanceof d) {
                ((d) bVar).c(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    public final List<l> d() {
        if (this.f10605j == null) {
            this.f10605j = new ArrayList();
            int i10 = 0;
            while (true) {
                List<b> list = this.f10603h;
                if (i10 >= list.size()) {
                    break;
                }
                b bVar = list.get(i10);
                if (bVar instanceof l) {
                    this.f10605j.add((l) bVar);
                }
                i10++;
            }
        }
        return this.f10605j;
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        String str = this.f10601f;
        if (!dVar.c(i10, str)) {
            return;
        }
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
        if (!dVar.d(i10, str)) {
            return;
        }
        int iB = dVar.b(i10, str) + i10;
        int i11 = 0;
        while (true) {
            List<b> list = this.f10603h;
            if (i11 >= list.size()) {
                return;
            }
            b bVar = list.get(i11);
            if (bVar instanceof h6.e) {
                ((h6.e) bVar).e(dVar, iB, arrayList, dVar2);
            }
            i11++;
        }
    }

    @Override // e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        if (this.f10602g) {
            return;
        }
        Matrix matrix2 = this.f10599c;
        matrix2.set(matrix);
        f6.o oVar = this.f10606k;
        if (oVar != null) {
            matrix2.preConcat(oVar.d());
            f6.a<Integer, Integer> aVar = oVar.f11093j;
            i10 = (int) a.a.a((aVar == null ? 100 : aVar.f().intValue()) / 100.0f, i10, 255.0f, 255.0f);
        }
        boolean z11 = this.f10604i.f4945p;
        boolean z12 = false;
        List<b> list = this.f10603h;
        if (z11) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 >= list.size()) {
                    z10 = false;
                    break;
                } else {
                    if ((list.get(i11) instanceof d) && (i12 = i12 + 1) >= 2) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
            }
            if (z10 && i10 != 255) {
                z12 = true;
            }
        }
        if (z12) {
            RectF rectF = this.f10598b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            c(rectF, matrix2, true);
            d6.a aVar2 = this.f10597a;
            aVar2.setAlpha(i10);
            m6.g.e(canvas, rectF, aVar2, 31);
        }
        if (z12) {
            i10 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof d) {
                ((d) bVar).f(canvas, matrix2, i10);
            }
        }
        if (z12) {
            canvas.restore();
        }
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.o oVar = this.f10606k;
        if (oVar != null) {
            oVar.c(cVar, obj);
        }
    }

    @Override // e6.b
    public final String getName() {
        return this.f10601f;
    }

    @Override // e6.l
    public final Path getPath() {
        Matrix matrix = this.f10599c;
        matrix.reset();
        f6.o oVar = this.f10606k;
        if (oVar != null) {
            matrix.set(oVar.d());
        }
        Path path = this.d;
        path.reset();
        if (this.f10602g) {
            return path;
        }
        List<b> list = this.f10603h;
        for (int size = list.size() - 1; size >= 0; size--) {
            b bVar = list.get(size);
            if (bVar instanceof l) {
                path.addPath(((l) bVar).getPath(), matrix);
            }
        }
        return path;
    }

    public c(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, String str, boolean z10, ArrayList arrayList, i6.i iVar) {
        this.f10597a = new d6.a();
        this.f10598b = new RectF();
        this.f10599c = new Matrix();
        this.d = new Path();
        this.f10600e = new RectF();
        this.f10601f = str;
        this.f10604i = kVar;
        this.f10602g = z10;
        this.f10603h = arrayList;
        if (iVar != null) {
            f6.o oVar = new f6.o(iVar);
            this.f10606k = oVar;
            oVar.a(aVar);
            oVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = (b) arrayList.get(size);
            if (bVar instanceof i) {
                arrayList2.add((i) bVar);
            }
        }
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            } else {
                ((i) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
            }
        }
    }
}
