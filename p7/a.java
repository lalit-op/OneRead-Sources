package p7;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<i> f15221a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15223c;

    @Override // p7.h
    public final void a(i iVar) {
        this.f15221a.add(iVar);
        if (this.f15223c) {
            iVar.onDestroy();
        } else if (this.f15222b) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    @Override // p7.h
    public final void b(i iVar) {
        this.f15221a.remove(iVar);
    }

    public final void c() {
        this.f15223c = true;
        Iterator it = w7.j.d(this.f15221a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onDestroy();
        }
    }

    public final void d() {
        this.f15222b = true;
        Iterator it = w7.j.d(this.f15221a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStart();
        }
    }

    public final void e() {
        this.f15222b = false;
        Iterator it = w7.j.d(this.f15221a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStop();
        }
    }
}
