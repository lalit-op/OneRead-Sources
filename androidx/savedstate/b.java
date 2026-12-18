package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4213b = new a();

    public b(c cVar) {
        this.f4212a = cVar;
    }

    public final void a(Bundle bundle) {
        c cVar = this.f4212a;
        Lifecycle lifecycle = cVar.getLifecycle();
        if (((g) lifecycle).f3874b != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(cVar));
        final a aVar = this.f4213b;
        if (aVar.f4211c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f4210b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        lifecycle.a(new d() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.d
            public final void a(f fVar, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START || event == Lifecycle.Event.ON_STOP) {
                    aVar.getClass();
                }
            }
        });
        aVar.f4211c = true;
    }

    public final void b(Bundle bundle) {
        a aVar = this.f4213b;
        aVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f4210b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        o3.b<String, a.b> bVar = aVar.f4209a;
        bVar.getClass();
        o3.b.d dVar = new o3.b.d();
        bVar.f14956c.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
