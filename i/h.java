package i;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12257a;

    public h() {
        this("");
    }

    public h(String str) {
        kotlin.jvm.internal.f.f(str, fd.b.t("BmkabGU=", "651l3eJP"));
        this.f12257a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.f.a(this.f12257a, ((h) obj).f12257a);
    }

    public final int hashCode() {
        return this.f12257a.hashCode();
    }

    public final String toString() {
        return fd.b.t("ImE8VA10IWV5bitvfHQjdAplPQ==", "kC3zRKBm") + this.f12257a + ')';
    }
}
