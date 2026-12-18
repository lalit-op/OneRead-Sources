package y5;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WorkInfo$State f18895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18896c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f18897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.b f18898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p5.b f18902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BackoffPolicy f18904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18905m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18906n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f18907o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f18908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18909q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OutOfQuotaPolicy f18910r;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkInfo$State f18912b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f18912b != aVar.f18912b) {
                return false;
            }
            return this.f18911a.equals(aVar.f18911a);
        }

        public final int hashCode() {
            return this.f18912b.hashCode() + (this.f18911a.hashCode() * 31);
        }
    }

    static {
        p5.h.e("WorkSpec");
    }

    public p(String str, String str2) {
        this.f18895b = WorkInfo$State.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f4398c;
        this.f18897e = bVar;
        this.f18898f = bVar;
        this.f18902j = p5.b.f15190i;
        this.f18904l = BackoffPolicy.EXPONENTIAL;
        this.f18905m = 30000L;
        this.f18908p = -1L;
        this.f18910r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18894a = str;
        this.f18896c = str2;
    }

    public p(p pVar) {
        this.f18895b = WorkInfo$State.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f4398c;
        this.f18897e = bVar;
        this.f18898f = bVar;
        this.f18902j = p5.b.f15190i;
        this.f18904l = BackoffPolicy.EXPONENTIAL;
        this.f18905m = 30000L;
        this.f18908p = -1L;
        this.f18910r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18894a = pVar.f18894a;
        this.f18896c = pVar.f18896c;
        this.f18895b = pVar.f18895b;
        this.d = pVar.d;
        this.f18897e = new androidx.work.b(pVar.f18897e);
        this.f18898f = new androidx.work.b(pVar.f18898f);
        this.f18899g = pVar.f18899g;
        this.f18900h = pVar.f18900h;
        this.f18901i = pVar.f18901i;
        this.f18902j = new p5.b(pVar.f18902j);
        this.f18903k = pVar.f18903k;
        this.f18904l = pVar.f18904l;
        this.f18905m = pVar.f18905m;
        this.f18906n = pVar.f18906n;
        this.f18907o = pVar.f18907o;
        this.f18908p = pVar.f18908p;
        this.f18909q = pVar.f18909q;
        this.f18910r = pVar.f18910r;
    }

    public final long a() {
        long jCurrentTimeMillis;
        long j10;
        if (this.f18895b == WorkInfo$State.ENQUEUED && this.f18903k > 0) {
            boolean z10 = this.f18904l == BackoffPolicy.LINEAR;
            long j11 = this.f18905m;
            long jScalb = z10 ? j11 * ((long) this.f18903k) : (long) Math.scalb(j11, this.f18903k - 1);
            j10 = this.f18906n;
            jCurrentTimeMillis = Math.min(18000000L, jScalb);
        } else {
            if (c()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j12 = this.f18906n;
                if (j12 == 0) {
                    j12 = this.f18899g + jCurrentTimeMillis2;
                }
                long j13 = this.f18901i;
                long j14 = this.f18900h;
                if (j13 != j14) {
                    return j12 + j14 + (j12 == 0 ? j13 * (-1) : 0L);
                }
                return j12 + (j12 != 0 ? j14 : 0L);
            }
            jCurrentTimeMillis = this.f18906n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            j10 = this.f18899g;
        }
        return jCurrentTimeMillis + j10;
    }

    public final boolean b() {
        return !p5.b.f15190i.equals(this.f18902j);
    }

    public final boolean c() {
        return this.f18900h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f18899g != pVar.f18899g || this.f18900h != pVar.f18900h || this.f18901i != pVar.f18901i || this.f18903k != pVar.f18903k || this.f18905m != pVar.f18905m || this.f18906n != pVar.f18906n || this.f18907o != pVar.f18907o || this.f18908p != pVar.f18908p || this.f18909q != pVar.f18909q || !this.f18894a.equals(pVar.f18894a) || this.f18895b != pVar.f18895b || !this.f18896c.equals(pVar.f18896c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? pVar.d == null : str.equals(pVar.d)) {
            return this.f18897e.equals(pVar.f18897e) && this.f18898f.equals(pVar.f18898f) && this.f18902j.equals(pVar.f18902j) && this.f18904l == pVar.f18904l && this.f18910r == pVar.f18910r;
        }
        return false;
    }

    public final int hashCode() {
        int iG = a.j.g(this.f18896c, (this.f18895b.hashCode() + (this.f18894a.hashCode() * 31)) * 31, 31);
        String str = this.d;
        int iHashCode = (this.f18898f.hashCode() + ((this.f18897e.hashCode() + ((iG + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j10 = this.f18899g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f18900h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f18901i;
        int iHashCode2 = (this.f18904l.hashCode() + ((((this.f18902j.hashCode() + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31)) * 31) + this.f18903k) * 31)) * 31;
        long j13 = this.f18905m;
        int i12 = (iHashCode2 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f18906n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f18907o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f18908p;
        return this.f18910r.hashCode() + ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f18909q ? 1 : 0)) * 31);
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("{WorkSpec: "), this.f18894a, "}");
    }
}
