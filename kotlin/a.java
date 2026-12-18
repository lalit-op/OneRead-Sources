package kotlin;

import eh.c;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final c a(lh.a initializer) {
        f.f(initializer, "initializer");
        return new SynchronizedLazyImpl(initializer, null, 2, null);
    }
}
