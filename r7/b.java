package r7;

import c7.e;
import c7.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import w7.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j<?, ?, ?> f15760c = new j<>(Object.class, Object.class, Object.class, Collections.singletonList(new e(Object.class, Object.class, Object.class, Collections.emptyList(), new a0.a(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3.b<i, j<?, ?, ?>> f15761a = new t3.b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<i> f15762b = new AtomicReference<>();

    public final void a(Class<?> cls, Class<?> cls2, Class<?> cls3, j<?, ?, ?> jVar) {
        synchronized (this.f15761a) {
            t3.b<i, j<?, ?, ?>> bVar = this.f15761a;
            i iVar = new i(cls, cls2, cls3);
            if (jVar == null) {
                jVar = f15760c;
            }
            bVar.put(iVar, jVar);
        }
    }
}
