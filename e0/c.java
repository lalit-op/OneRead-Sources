package e0;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10463c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f10469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f10470k;

    public c() {
        this(0);
    }

    public c(int i10) {
        this.f10461a = 0L;
        this.f10462b = 0L;
        this.f10463c = 0L;
        this.d = 0L;
        this.f10464e = "";
        this.f10465f = "";
        this.f10466g = 0L;
        this.f10467h = 0L;
        this.f10468i = 0L;
        this.f10469j = "";
        this.f10470k = "";
    }

    public final d a() {
        d dVar = new d();
        dVar.f10471a = d.a.c(this.f10464e);
        dVar.f10472b = this.f10462b;
        dVar.f10473c = this.f10463c;
        dVar.f10474e = this.d;
        String str = this.f10464e;
        kotlin.jvm.internal.f.f(str, "<set-?>");
        dVar.f10475f = str;
        String str2 = this.f10465f;
        kotlin.jvm.internal.f.f(str2, "<set-?>");
        dVar.f10476g = str2;
        dVar.f10477h = this.f10466g;
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f10461a == cVar.f10461a && this.f10462b == cVar.f10462b && this.f10463c == cVar.f10463c && this.d == cVar.d && kotlin.jvm.internal.f.a(this.f10464e, cVar.f10464e) && kotlin.jvm.internal.f.a(this.f10465f, cVar.f10465f) && this.f10466g == cVar.f10466g && this.f10467h == cVar.f10467h && this.f10468i == cVar.f10468i && kotlin.jvm.internal.f.a(this.f10469j, cVar.f10469j) && kotlin.jvm.internal.f.a(this.f10470k, cVar.f10470k);
    }

    public final int hashCode() {
        long j10 = this.f10461a;
        long j11 = this.f10462b;
        int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f10463c;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.d;
        int iG = j.g(this.f10465f, j.g(this.f10464e, (i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31, 31), 31);
        long j14 = this.f10466g;
        int i12 = (iG + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f10467h;
        int i13 = (i12 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f10468i;
        return this.f10470k.hashCode() + j.g(this.f10469j, (i13 + ((int) ((j16 >>> 32) ^ j16))) * 31, 31);
    }

    public final String toString() {
        return "FavoriteFileModel(id=" + this.f10461a + ", favoriteTimestamp=" + this.f10462b + ", recentOpenTimestamp=" + this.f10463c + ", modifiedTimestamp=" + this.d + ", fileName=" + this.f10464e + ", filePath=" + this.f10465f + ", fileLength=" + this.f10466g + ", backupLong1=" + this.f10467h + ", backupLong2=" + this.f10468i + ", backupString2=" + this.f10469j + ", backupString3=" + this.f10470k + ')';
    }
}
