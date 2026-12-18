package com.google.firebase.storage;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f8622c = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8623a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8624b = new Object();

    public final void a(n<?> nVar) {
        synchronized (this.f8624b) {
            this.f8623a.put(nVar.u().toString(), new WeakReference(nVar));
        }
    }

    public final void b(n<?> nVar) {
        synchronized (this.f8624b) {
            String string = nVar.u().toString();
            WeakReference weakReference = (WeakReference) this.f8623a.get(string);
            n<?> nVar2 = weakReference != null ? (n) weakReference.get() : null;
            if (nVar2 == null || nVar2 == nVar) {
                this.f8623a.remove(string);
            }
        }
    }
}
