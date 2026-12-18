package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.C0026a f3864b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f3863a = obj;
        this.f3864b = a.f3866c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.d
    public final void a(f fVar, Lifecycle.Event event) {
        HashMap map = this.f3864b.f3869a;
        List list = (List) map.get(event);
        Object obj = this.f3863a;
        a.C0026a.a(list, fVar, event, obj);
        a.C0026a.a((List) map.get(Lifecycle.Event.ON_ANY), fVar, event, obj);
    }
}
