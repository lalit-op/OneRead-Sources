package w1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f17416m = new ArrayList();

    @Override // w1.b, w1.g
    public final short getType() {
        return (short) 7;
    }

    public final void n(g gVar) {
        this.f17416m.add(gVar);
    }

    public final g[] o() {
        ArrayList arrayList = this.f17416m;
        return (g[]) arrayList.toArray(new g[arrayList.size()]);
    }
}
