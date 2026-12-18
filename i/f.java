package i;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12251a;

    public f() {
        this("");
    }

    public f(String str) {
        kotlin.jvm.internal.f.f(str, fd.b.t("EGk5bGU=", "CpiDW38T"));
        this.f12251a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.f.a(this.f12251a, ((f) obj).f12251a);
    }

    public final int hashCode() {
        return this.f12251a.hashCode();
    }

    public final String toString() {
        return fd.b.t("NGEfSABhPmUiSRZmPCgcaUdsVz0=", "YP5eNZzn") + this.f12251a + ')';
    }
}
