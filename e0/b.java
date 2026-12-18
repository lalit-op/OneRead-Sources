package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10457c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10460g;

    public b() {
        this(0);
    }

    public b(int i10) {
        this.f10455a = 0L;
        this.f10456b = "";
        this.f10457c = 0;
        this.d = 0L;
        this.f10458e = 0L;
        this.f10459f = "";
        this.f10460g = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10455a == bVar.f10455a && kotlin.jvm.internal.f.a(this.f10456b, bVar.f10456b) && this.f10457c == bVar.f10457c && this.d == bVar.d && this.f10458e == bVar.f10458e && kotlin.jvm.internal.f.a(this.f10459f, bVar.f10459f) && kotlin.jvm.internal.f.a(this.f10460g, bVar.f10460g);
    }

    public final int hashCode() {
        long j10 = this.f10455a;
        int iG = (j.g(this.f10456b, ((int) (j10 ^ (j10 >>> 32))) * 31, 31) + this.f10457c) * 31;
        long j11 = this.d;
        int i10 = (iG + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f10458e;
        return this.f10460g.hashCode() + j.g(this.f10459f, (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31, 31);
    }

    public final String toString() {
        return "CacheFolderModel(id=" + this.f10455a + ", filePath=" + this.f10456b + ", fileCount=" + this.f10457c + ", backupLong1=" + this.d + ", backupLong2=" + this.f10458e + ", backupString2=" + this.f10459f + ", backupString3=" + this.f10460g + ')';
    }
}
