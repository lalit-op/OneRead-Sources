package la;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13822c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13823e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f13820a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f13821b = new a();
    public long d = -9223372036854775807L;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f13826c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f13827e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f13828f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean[] f13829g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13830h;

        public final boolean a() {
            return this.d > 15 && this.f13830h == 0;
        }

        public final void b(long j10) {
            int i10;
            long j11 = this.d;
            if (j11 == 0) {
                this.f13824a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f13824a;
                this.f13825b = j12;
                this.f13828f = j12;
                this.f13827e = 1L;
            } else {
                long j13 = j10 - this.f13826c;
                int i11 = (int) (j11 % 15);
                long jAbs = Math.abs(j13 - this.f13825b);
                boolean[] zArr = this.f13829g;
                if (jAbs <= 1000000) {
                    this.f13827e++;
                    this.f13828f += j13;
                    if (zArr[i11]) {
                        zArr[i11] = false;
                        i10 = this.f13830h - 1;
                        this.f13830h = i10;
                    }
                } else if (!zArr[i11]) {
                    zArr[i11] = true;
                    i10 = this.f13830h + 1;
                    this.f13830h = i10;
                }
            }
            this.d++;
            this.f13826c = j10;
        }

        public final void c() {
            this.d = 0L;
            this.f13827e = 0L;
            this.f13828f = 0L;
            this.f13830h = 0;
            Arrays.fill(this.f13829g, false);
        }
    }

    public final boolean a() {
        return this.f13820a.a();
    }
}
