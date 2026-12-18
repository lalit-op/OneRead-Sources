package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10449c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10454i;

    public a() {
        this(0);
    }

    public a(int i10) {
        this.f10447a = 0L;
        this.f10448b = 0L;
        this.f10449c = "";
        this.d = "";
        this.f10450e = 0L;
        this.f10451f = 0L;
        this.f10452g = 0L;
        this.f10453h = "";
        this.f10454i = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f10447a == aVar.f10447a && this.f10448b == aVar.f10448b && kotlin.jvm.internal.f.a(this.f10449c, aVar.f10449c) && kotlin.jvm.internal.f.a(this.d, aVar.d) && this.f10450e == aVar.f10450e && this.f10451f == aVar.f10451f && this.f10452g == aVar.f10452g && kotlin.jvm.internal.f.a(this.f10453h, aVar.f10453h) && kotlin.jvm.internal.f.a(this.f10454i, aVar.f10454i);
    }

    public final int hashCode() {
        long j10 = this.f10447a;
        long j11 = this.f10448b;
        int iG = j.g(this.d, j.g(this.f10449c, ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31, 31), 31);
        long j12 = this.f10450e;
        int i10 = (iG + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f10451f;
        int i11 = (i10 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f10452g;
        return this.f10454i.hashCode() + j.g(this.f10453h, (i11 + ((int) ((j14 >>> 32) ^ j14))) * 31, 31);
    }

    public final String toString() {
        return "CacheFileModel(id=" + this.f10447a + ", modifiedTimestamp=" + this.f10448b + ", fileName=" + this.f10449c + ", filePath=" + this.d + ", fileLength=" + this.f10450e + ", backupLong1=" + this.f10451f + ", backupLong2=" + this.f10452g + ", extraInfo=" + this.f10453h + ", backupString3=" + this.f10454i + ')';
    }
}
