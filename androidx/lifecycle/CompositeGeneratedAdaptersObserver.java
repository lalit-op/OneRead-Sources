package androidx.lifecycle;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f3845a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f3845a = cVarArr;
    }

    @Override // androidx.lifecycle.d
    public final void a(f fVar, Lifecycle.Event event) {
        new HashMap();
        c[] cVarArr = this.f3845a;
        for (c cVar : cVarArr) {
            cVar.a();
        }
        for (c cVar2 : cVarArr) {
            cVar2.a();
        }
    }
}
