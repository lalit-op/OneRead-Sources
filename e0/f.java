package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10493c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f10499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f10501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f10502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f10504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f10505p;

    public f() {
        this(0);
    }

    public f(int i10) {
        this.f10491a = 0L;
        this.f10492b = 0L;
        this.f10493c = "";
        this.d = "";
        this.f10494e = 0L;
        this.f10495f = 0L;
        this.f10496g = 0L;
        this.f10497h = 0;
        this.f10498i = 0L;
        this.f10499j = "";
        this.f10500k = 0L;
        this.f10501l = 0L;
        this.f10502m = 0L;
        this.f10503n = 0L;
        this.f10504o = "";
        this.f10505p = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f10491a == fVar.f10491a && this.f10492b == fVar.f10492b && kotlin.jvm.internal.f.a(this.f10493c, fVar.f10493c) && kotlin.jvm.internal.f.a(this.d, fVar.d) && this.f10494e == fVar.f10494e && this.f10495f == fVar.f10495f && this.f10496g == fVar.f10496g && this.f10497h == fVar.f10497h && this.f10498i == fVar.f10498i && kotlin.jvm.internal.f.a(this.f10499j, fVar.f10499j) && this.f10500k == fVar.f10500k && this.f10501l == fVar.f10501l && this.f10502m == fVar.f10502m && this.f10503n == fVar.f10503n && kotlin.jvm.internal.f.a(this.f10504o, fVar.f10504o) && kotlin.jvm.internal.f.a(this.f10505p, fVar.f10505p);
    }

    public final int hashCode() {
        long j10 = this.f10491a;
        long j11 = this.f10492b;
        int iG = j.g(this.d, j.g(this.f10493c, ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31, 31), 31);
        long j12 = this.f10494e;
        int i10 = (iG + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f10495f;
        int i11 = (i10 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f10496g;
        int i12 = (((i11 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f10497h) * 31;
        long j15 = this.f10498i;
        int iG2 = j.g(this.f10499j, (i12 + ((int) (j15 ^ (j15 >>> 32)))) * 31, 31);
        long j16 = this.f10500k;
        int i13 = (iG2 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f10501l;
        int i14 = (i13 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f10502m;
        int i15 = (i14 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f10503n;
        return this.f10505p.hashCode() + j.g(this.f10504o, (i15 + ((int) ((j19 >>> 32) ^ j19))) * 31, 31);
    }

    public final String toString() {
        return "RecycleFileModel(id=" + this.f10491a + ", modifiedTimestamp=" + this.f10492b + ", fileName=" + this.f10493c + ", filePath=" + this.d + ", fileLength=" + this.f10494e + ", recentOpenTimestamp=" + this.f10495f + ", favoriteTimestamp=" + this.f10496g + ", pwdState=" + this.f10497h + ", recycleTimestamp=" + this.f10498i + ", recyclePath=" + this.f10499j + ", backupInt1=" + this.f10500k + ", backupInt2=" + this.f10501l + ", backupLong1=" + this.f10502m + ", backupLong2=" + this.f10503n + ", backupString1=" + this.f10504o + ", backupString2=" + this.f10505p + ')';
    }
}
