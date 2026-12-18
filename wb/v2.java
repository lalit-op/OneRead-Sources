package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class v2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f18358g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u2 f18360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18361c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f18362e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f18363f = null;

    public /* synthetic */ v2(String str, Object obj, Object obj2, u2 u2Var) {
        this.f18359a = str;
        this.f18361c = obj;
        this.d = obj2;
        this.f18360b = u2Var;
    }

    public final Object a(Object obj) {
        synchronized (this.f18362e) {
        }
        if (obj != null) {
            return obj;
        }
        if (a0.a.H0 == null) {
            return this.f18361c;
        }
        synchronized (f18358g) {
            if (fd.b.X()) {
                return this.f18363f == null ? this.f18361c : this.f18363f;
            }
            try {
                for (v2 v2Var : w2.f18376a) {
                    if (fd.b.X()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    Object objZza = null;
                    try {
                        u2 u2Var = v2Var.f18360b;
                        if (u2Var != null) {
                            objZza = u2Var.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (f18358g) {
                        v2Var.f18363f = objZza;
                    }
                }
            } catch (SecurityException unused2) {
            }
            u2 u2Var2 = this.f18360b;
            if (u2Var2 == null) {
                return this.f18361c;
            }
            try {
                return u2Var2.zza();
            } catch (IllegalStateException unused3) {
                return this.f18361c;
            } catch (SecurityException unused4) {
                return this.f18361c;
            }
        }
    }
}
