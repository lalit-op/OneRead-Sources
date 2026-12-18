package mb;

import com.google.android.gms.common.api.a.c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a<O extends com.google.android.gms.common.api.a.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.a<O> f14453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f14454c;
    public final String d;

    public a(com.google.android.gms.common.api.a<O> aVar, O o6, String str) {
        this.f14453b = aVar;
        this.f14454c = o6;
        this.d = str;
        this.f14452a = Arrays.hashCode(new Object[]{aVar, o6, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return com.google.android.gms.common.internal.k.a(this.f14453b, aVar.f14453b) && com.google.android.gms.common.internal.k.a(this.f14454c, aVar.f14454c) && com.google.android.gms.common.internal.k.a(this.d, aVar.d);
    }

    public final int hashCode() {
        return this.f14452a;
    }
}
