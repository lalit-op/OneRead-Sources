package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10515c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10517f;

    public h() {
        this(0);
    }

    public h(int i10) {
        this.f10513a = 0L;
        this.f10514b = "";
        this.f10515c = 0L;
        this.d = 0L;
        this.f10516e = "";
        this.f10517f = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f10513a == hVar.f10513a && kotlin.jvm.internal.f.a(this.f10514b, hVar.f10514b) && this.f10515c == hVar.f10515c && this.d == hVar.d && kotlin.jvm.internal.f.a(this.f10516e, hVar.f10516e) && kotlin.jvm.internal.f.a(this.f10517f, hVar.f10517f);
    }

    public final int hashCode() {
        long j10 = this.f10513a;
        int iG = j.g(this.f10514b, ((int) (j10 ^ (j10 >>> 32))) * 31, 31);
        long j11 = this.f10515c;
        int i10 = (iG + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.d;
        return this.f10517f.hashCode() + j.g(this.f10516e, (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31, 31);
    }

    public final String toString() {
        return "UpLoadFilePathModel(id=" + this.f10513a + ", filePath=" + this.f10514b + ", backupLong1=" + this.f10515c + ", backupLong2=" + this.d + ", backupString2=" + this.f10516e + ", backupString3=" + this.f10517f + ')';
    }
}
