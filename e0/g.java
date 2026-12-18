package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10508c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10512h;

    public g() {
        this(0);
    }

    public g(int i10) {
        this.f10506a = 0L;
        this.f10507b = "";
        this.f10508c = 0;
        this.d = 0L;
        this.f10509e = 0L;
        this.f10510f = 0L;
        this.f10511g = "";
        this.f10512h = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f10506a == gVar.f10506a && kotlin.jvm.internal.f.a(this.f10507b, gVar.f10507b) && this.f10508c == gVar.f10508c && this.d == gVar.d && this.f10509e == gVar.f10509e && this.f10510f == gVar.f10510f && kotlin.jvm.internal.f.a(this.f10511g, gVar.f10511g) && kotlin.jvm.internal.f.a(this.f10512h, gVar.f10512h);
    }

    public final int hashCode() {
        long j10 = this.f10506a;
        int iG = (j.g(this.f10507b, ((int) (j10 ^ (j10 >>> 32))) * 31, 31) + this.f10508c) * 31;
        long j11 = this.d;
        int i10 = (iG + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f10509e;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f10510f;
        return this.f10512h.hashCode() + j.g(this.f10511g, (i11 + ((int) ((j13 >>> 32) ^ j13))) * 31, 31);
    }

    public final String toString() {
        return "SavePageFileModel(id=" + this.f10506a + ", filePath=" + this.f10507b + ", currentPage=" + this.f10508c + ", updateTimestamp=" + this.d + ", backupLong1=" + this.f10509e + ", backupLong2=" + this.f10510f + ", backupString2=" + this.f10511g + ", backupString3=" + this.f10512h + ')';
    }
}
