package c6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f5002b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(e eVar) {
        this.f5001a = eVar;
        this.f5002b = null;
    }

    public q(Throwable th2) {
        this.f5002b = th2;
        this.f5001a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        V v10 = this.f5001a;
        if (v10 != null && v10.equals(qVar.f5001a)) {
            return true;
        }
        Throwable th2 = this.f5002b;
        if (th2 == null || qVar.f5002b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5001a, this.f5002b});
    }
}
