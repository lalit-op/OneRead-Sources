package qc;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15583c;
    public final /* synthetic */ k.b d;

    public j(boolean z10, boolean z11, boolean z12, BottomAppBar.c cVar) {
        this.f15581a = z10;
        this.f15582b = z11;
        this.f15583c = z12;
        this.d = cVar;
    }

    @Override // qc.k.b
    public final x a(View view, x xVar, k.c cVar) {
        if (this.f15581a) {
            cVar.d = xVar.a() + cVar.d;
        }
        boolean zE = k.e(view);
        if (this.f15582b) {
            if (zE) {
                cVar.f15588c = xVar.b() + cVar.f15588c;
            } else {
                cVar.f15586a = xVar.b() + cVar.f15586a;
            }
        }
        if (this.f15583c) {
            if (zE) {
                cVar.f15586a = xVar.c() + cVar.f15586a;
            } else {
                cVar.f15588c = xVar.c() + cVar.f15588c;
            }
        }
        int i10 = cVar.f15586a;
        int i11 = cVar.f15588c;
        int i12 = cVar.d;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.d.k(view, i10, cVar.f15587b, i11, i12);
        k.b bVar = this.d;
        return bVar != null ? bVar.a(view, xVar, cVar) : xVar;
    }
}
