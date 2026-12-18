package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10483c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f10489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f10490k;

    public e() {
        this(0);
    }

    public e(int i10) {
        this.f10481a = 0L;
        this.f10482b = 0L;
        this.f10483c = 0L;
        this.d = 0L;
        this.f10484e = "";
        this.f10485f = "";
        this.f10486g = 0L;
        this.f10487h = 0L;
        this.f10488i = 0L;
        this.f10489j = "";
        this.f10490k = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f10481a == eVar.f10481a && this.f10482b == eVar.f10482b && this.f10483c == eVar.f10483c && this.d == eVar.d && kotlin.jvm.internal.f.a(this.f10484e, eVar.f10484e) && kotlin.jvm.internal.f.a(this.f10485f, eVar.f10485f) && this.f10486g == eVar.f10486g && this.f10487h == eVar.f10487h && this.f10488i == eVar.f10488i && kotlin.jvm.internal.f.a(this.f10489j, eVar.f10489j) && kotlin.jvm.internal.f.a(this.f10490k, eVar.f10490k);
    }

    public final int hashCode() {
        long j10 = this.f10481a;
        long j11 = this.f10482b;
        int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f10483c;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.d;
        int iG = j.g(this.f10485f, j.g(this.f10484e, (i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31, 31), 31);
        long j14 = this.f10486g;
        int i12 = (iG + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f10487h;
        int i13 = (i12 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f10488i;
        return this.f10490k.hashCode() + j.g(this.f10489j, (i13 + ((int) ((j16 >>> 32) ^ j16))) * 31, 31);
    }

    public final String toString() {
        return "RecentFileModel(id=" + this.f10481a + ", favoriteTimestamp=" + this.f10482b + ", recentOpenTimestamp=" + this.f10483c + ", modifiedTimestamp=" + this.d + ", fileName=" + this.f10484e + ", filePath=" + this.f10485f + ", fileLength=" + this.f10486g + ", backupLong1=" + this.f10487h + ", backupLong2=" + this.f10488i + ", backupString2=" + this.f10489j + ", backupString3=" + this.f10490k + ')';
    }
}
