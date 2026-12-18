package f6;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a<j6.g, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j6.g f11080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f11081j;

    public l(List<n6.a<j6.g>> list) {
        super(list);
        this.f11080i = new j6.g();
        this.f11081j = new Path();
    }

    @Override // f6.a
    public final Path g(n6.a<j6.g> aVar, float f10) {
        j6.g gVar = aVar.f14781b;
        j6.g gVar2 = aVar.f14782c;
        j6.g gVar3 = this.f11080i;
        if (gVar3.f12872b == null) {
            gVar3.f12872b = new PointF();
        }
        gVar3.f12873c = gVar.f12873c || gVar2.f12873c;
        ArrayList arrayList = gVar.f12871a;
        int size = arrayList.size();
        int size2 = gVar2.f12871a.size();
        ArrayList arrayList2 = gVar2.f12871a;
        if (size != size2) {
            m6.c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = gVar3.f12871a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new h6.a());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = gVar.f12872b;
        PointF pointF2 = gVar2.f12872b;
        float f11 = pointF.x;
        float f12 = pointF2.x;
        PointF pointF3 = m6.f.f14382a;
        float fB = a.i.b(f12, f11, f10, f11);
        float f13 = pointF.y;
        float fB2 = a.i.b(pointF2.y, f13, f10, f13);
        if (gVar3.f12872b == null) {
            gVar3.f12872b = new PointF();
        }
        gVar3.f12872b.set(fB, fB2);
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            h6.a aVar2 = (h6.a) arrayList.get(size5);
            h6.a aVar3 = (h6.a) arrayList2.get(size5);
            PointF pointF4 = aVar2.f11800a;
            PointF pointF5 = aVar3.f11800a;
            h6.a aVar4 = (h6.a) arrayList3.get(size5);
            float f14 = pointF4.x;
            float fB3 = a.i.b(pointF5.x, f14, f10, f14);
            float f15 = pointF4.y;
            aVar4.f11800a.set(fB3, a.i.b(pointF5.y, f15, f10, f15));
            h6.a aVar5 = (h6.a) arrayList3.get(size5);
            PointF pointF6 = aVar2.f11801b;
            float f16 = pointF6.x;
            PointF pointF7 = aVar3.f11801b;
            float fB4 = a.i.b(pointF7.x, f16, f10, f16);
            float f17 = pointF6.y;
            aVar5.f11801b.set(fB4, a.i.b(pointF7.y, f17, f10, f17));
            h6.a aVar6 = (h6.a) arrayList3.get(size5);
            PointF pointF8 = aVar2.f11802c;
            float f18 = pointF8.x;
            PointF pointF9 = aVar3.f11802c;
            float fB5 = a.i.b(pointF9.x, f18, f10, f18);
            float f19 = pointF8.y;
            aVar6.f11802c.set(fB5, a.i.b(pointF9.y, f19, f10, f19));
        }
        Path path = this.f11081j;
        path.reset();
        PointF pointF10 = gVar3.f12872b;
        path.moveTo(pointF10.x, pointF10.y);
        PointF pointF11 = m6.f.f14382a;
        pointF11.set(pointF10.x, pointF10.y);
        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
            h6.a aVar7 = (h6.a) arrayList3.get(i10);
            PointF pointF12 = aVar7.f11800a;
            boolean zEquals = pointF12.equals(pointF11);
            PointF pointF13 = aVar7.f11801b;
            PointF pointF14 = aVar7.f11802c;
            if (zEquals && pointF13.equals(pointF14)) {
                path.lineTo(pointF14.x, pointF14.y);
            } else {
                path.cubicTo(pointF12.x, pointF12.y, pointF13.x, pointF13.y, pointF14.x, pointF14.y);
            }
            pointF11.set(pointF14.x, pointF14.y);
        }
        if (gVar3.f12873c) {
            path.close();
        }
        return path;
    }
}
