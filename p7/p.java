package p7;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<t7.c<?>> f15252a = Collections.newSetFromMap(new WeakHashMap());

    @Override // p7.i
    public final void onDestroy() {
        Iterator it = w7.j.d(this.f15252a).iterator();
        while (it.hasNext()) {
            ((t7.c) it.next()).onDestroy();
        }
    }

    @Override // p7.i
    public final void onStart() {
        Iterator it = w7.j.d(this.f15252a).iterator();
        while (it.hasNext()) {
            ((t7.c) it.next()).onStart();
        }
    }

    @Override // p7.i
    public final void onStop() {
        Iterator it = w7.j.d(this.f15252a).iterator();
        while (it.hasNext()) {
            ((t7.c) it.next()).onStop();
        }
    }
}
