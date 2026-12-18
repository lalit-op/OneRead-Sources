package mb;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<?> f14474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lb.d f14475b;

    public /* synthetic */ b0(a aVar, lb.d dVar) {
        this.f14474a = aVar;
        this.f14475b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b0)) {
            b0 b0Var = (b0) obj;
            if (com.google.android.gms.common.internal.k.a(this.f14474a, b0Var.f14474a) && com.google.android.gms.common.internal.k.a(this.f14475b, b0Var.f14475b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14474a, this.f14475b});
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(this.f14474a, "key");
        aVar.a(this.f14475b, "feature");
        return aVar.toString();
    }
}
