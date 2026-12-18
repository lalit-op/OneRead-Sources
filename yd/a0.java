package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends d0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19409c;

    public a0(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f19407a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f19408b = str2;
        this.f19409c = z10;
    }

    @Override // yd.d0.c
    public final boolean a() {
        return this.f19409c;
    }

    @Override // yd.d0.c
    public final String b() {
        return this.f19408b;
    }

    @Override // yd.d0.c
    public final String c() {
        return this.f19407a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0.c)) {
            return false;
        }
        d0.c cVar = (d0.c) obj;
        return this.f19407a.equals(cVar.c()) && this.f19408b.equals(cVar.b()) && this.f19409c == cVar.a();
    }

    public final int hashCode() {
        return ((((this.f19407a.hashCode() ^ 1000003) * 1000003) ^ this.f19408b.hashCode()) * 1000003) ^ (this.f19409c ? 1231 : 1237);
    }

    public final String toString() {
        return "OsData{osRelease=" + this.f19407a + ", osCodeName=" + this.f19408b + ", isRooted=" + this.f19409c + "}";
    }
}
