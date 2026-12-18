package p7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<s7.b> f15244a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f15245b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15246c;

    public final boolean a(s7.b bVar) {
        boolean z10 = true;
        if (bVar == null) {
            return true;
        }
        boolean zRemove = this.f15244a.remove(bVar);
        if (!this.f15245b.remove(bVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            bVar.clear();
        }
        return z10;
    }

    public final void b() {
        for (s7.b bVar : w7.j.d(this.f15244a)) {
            if (!bVar.b() && !bVar.i()) {
                bVar.clear();
                if (this.f15246c) {
                    this.f15245b.add(bVar);
                } else {
                    bVar.j();
                }
            }
        }
    }

    public final String toString() {
        return super.toString() + "{numRequests=" + this.f15244a.size() + ", isPaused=" + this.f15246c + "}";
    }
}
