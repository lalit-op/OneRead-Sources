package gc;

import android.view.View;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;
import qc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements k.b {
    @Override // qc.k.b
    public final x a(View view, x xVar, k.c cVar) {
        int iA = xVar.a() + cVar.d;
        cVar.d = iA;
        int i10 = cVar.f15586a;
        int i11 = cVar.f15588c;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.d.k(view, i10, cVar.f15587b, i11, iA);
        return xVar;
    }
}
