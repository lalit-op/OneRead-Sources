package se;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f16078b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f16079a = new HashSet();

    public final Set<d> a() {
        Set<d> setUnmodifiableSet;
        synchronized (this.f16079a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f16079a);
        }
        return setUnmodifiableSet;
    }
}
