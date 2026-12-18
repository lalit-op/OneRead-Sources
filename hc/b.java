package hc;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import n4.x;
import qc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f12238a;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.f12238a = bottomSheetBehavior;
    }

    @Override // qc.k.b
    public final x a(View view, x xVar, k.c cVar) {
        int i10 = xVar.f14753a.f().d;
        BottomSheetBehavior bottomSheetBehavior = this.f12238a;
        bottomSheetBehavior.f7545j = i10;
        bottomSheetBehavior.M();
        return xVar;
    }
}
