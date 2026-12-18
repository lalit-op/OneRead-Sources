package hc;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends n4.a {
    public final /* synthetic */ com.google.android.material.bottomsheet.a d;

    public d(com.google.android.material.bottomsheet.a aVar) {
        this.d = aVar;
    }

    @Override // n4.a
    public final void d(View view, o4.b bVar) {
        boolean z10;
        this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
        if (this.d.f7574e) {
            bVar.a(1048576);
            z10 = true;
        } else {
            z10 = false;
        }
        bVar.i(z10);
    }

    @Override // n4.a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 == 1048576) {
            com.google.android.material.bottomsheet.a aVar = this.d;
            if (aVar.f7574e) {
                aVar.cancel();
                return true;
            }
        }
        return super.g(view, i10, bundle);
    }
}
