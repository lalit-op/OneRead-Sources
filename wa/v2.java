package wa;

import com.google.android.gms.internal.ads.zzbjr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v2 extends zzbjr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f17807a;

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzb(List list) {
        int i10;
        ArrayList arrayList;
        synchronized (this.f17807a.f17810a) {
            w2 w2Var = this.f17807a;
            w2Var.f17812c = false;
            w2Var.d = true;
            arrayList = new ArrayList(this.f17807a.f17811b);
            this.f17807a.f17811b.clear();
        }
        w2.c(list);
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((ua.b) arrayList.get(i10)).a();
        }
    }
}
