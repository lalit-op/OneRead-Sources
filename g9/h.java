package g9;

import com.google.android.exoplayer2.j0;
import ka.q;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import y8.j;
import y8.u;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f11591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f11592c;
    public f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11597i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11601m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11590a = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f11598j = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f11602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g9.b.a f11603b;
    }

    public static final class b implements f {
        @Override // g9.f
        public final long a(y8.i iVar) {
            return -1L;
        }

        @Override // g9.f
        public final u b() {
            return new u.b(-9223372036854775807L);
        }

        @Override // g9.f
        public final void c(long j10) {
        }
    }

    public void a(long j10) {
        this.f11595g = j10;
    }

    public abstract long b(q qVar);

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public abstract boolean c(q qVar, long j10, a aVar);

    public void d(boolean z10) {
        int i10;
        if (z10) {
            this.f11598j = new a();
            this.f11594f = 0L;
            i10 = 0;
        } else {
            i10 = 1;
        }
        this.f11596h = i10;
        this.f11593e = -1L;
        this.f11595g = 0L;
    }
}
