package m6;

import android.graphics.PointF;
import e6.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f14382a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (!((i10 ^ i11) >= 0) && i13 != 0) {
            i12--;
        }
        return i10 - (i11 * i12);
    }

    public static void d(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2, j jVar) {
        if (dVar.a(i10, jVar.getName())) {
            String name = jVar.getName();
            dVar2.getClass();
            h6.d dVar3 = new h6.d(dVar2);
            dVar3.f11810a.add(name);
            h6.d dVar4 = new h6.d(dVar3);
            dVar4.f11811b = jVar;
            arrayList.add(dVar4);
        }
    }
}
