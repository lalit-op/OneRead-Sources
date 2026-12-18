package p5;

import android.os.Build;
import androidx.work.NetworkType;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f15190i = new b(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NetworkType f15191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15193c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f15195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f15197h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NetworkType f15198a = NetworkType.NOT_REQUIRED;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15199b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15200c = -1;
        public final c d = new c();
    }

    public b() {
        this.f15191a = NetworkType.NOT_REQUIRED;
        this.f15195f = -1L;
        this.f15196g = -1L;
        this.f15197h = new c();
    }

    public b(a aVar) {
        this.f15191a = NetworkType.NOT_REQUIRED;
        this.f15195f = -1L;
        this.f15196g = -1L;
        this.f15197h = new c();
        this.f15192b = false;
        int i10 = Build.VERSION.SDK_INT;
        this.f15193c = false;
        this.f15191a = aVar.f15198a;
        this.d = false;
        this.f15194e = false;
        if (i10 >= 24) {
            this.f15197h = aVar.d;
            this.f15195f = aVar.f15199b;
            this.f15196g = aVar.f15200c;
        }
    }

    public b(b bVar) {
        this.f15191a = NetworkType.NOT_REQUIRED;
        this.f15195f = -1L;
        this.f15196g = -1L;
        this.f15197h = new c();
        this.f15192b = bVar.f15192b;
        this.f15193c = bVar.f15193c;
        this.f15191a = bVar.f15191a;
        this.d = bVar.d;
        this.f15194e = bVar.f15194e;
        this.f15197h = bVar.f15197h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f15192b == bVar.f15192b && this.f15193c == bVar.f15193c && this.d == bVar.d && this.f15194e == bVar.f15194e && this.f15195f == bVar.f15195f && this.f15196g == bVar.f15196g && this.f15191a == bVar.f15191a) {
            return this.f15197h.equals(bVar.f15197h);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.f15191a.hashCode() * 31) + (this.f15192b ? 1 : 0)) * 31) + (this.f15193c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f15194e ? 1 : 0)) * 31;
        long j10 = this.f15195f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f15196g;
        return this.f15197h.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
    }
}
