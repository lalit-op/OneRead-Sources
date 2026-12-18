package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends d0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19567c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19572i;

    public z(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f19565a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f19566b = str;
        this.f19567c = i11;
        this.d = j10;
        this.f19568e = j11;
        this.f19569f = z10;
        this.f19570g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f19571h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f19572i = str3;
    }

    @Override // yd.d0.b
    public final int a() {
        return this.f19565a;
    }

    @Override // yd.d0.b
    public final int b() {
        return this.f19567c;
    }

    @Override // yd.d0.b
    public final long c() {
        return this.f19568e;
    }

    @Override // yd.d0.b
    public final boolean d() {
        return this.f19569f;
    }

    @Override // yd.d0.b
    public final String e() {
        return this.f19571h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0.b)) {
            return false;
        }
        d0.b bVar = (d0.b) obj;
        return this.f19565a == bVar.a() && this.f19566b.equals(bVar.f()) && this.f19567c == bVar.b() && this.d == bVar.i() && this.f19568e == bVar.c() && this.f19569f == bVar.d() && this.f19570g == bVar.h() && this.f19571h.equals(bVar.e()) && this.f19572i.equals(bVar.g());
    }

    @Override // yd.d0.b
    public final String f() {
        return this.f19566b;
    }

    @Override // yd.d0.b
    public final String g() {
        return this.f19572i;
    }

    @Override // yd.d0.b
    public final int h() {
        return this.f19570g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f19565a ^ 1000003) * 1000003) ^ this.f19566b.hashCode()) * 1000003) ^ this.f19567c) * 1000003;
        long j10 = this.d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f19568e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f19569f ? 1231 : 1237)) * 1000003) ^ this.f19570g) * 1000003) ^ this.f19571h.hashCode()) * 1000003) ^ this.f19572i.hashCode();
    }

    @Override // yd.d0.b
    public final long i() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f19565a);
        sb2.append(", model=");
        sb2.append(this.f19566b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f19567c);
        sb2.append(", totalRam=");
        sb2.append(this.d);
        sb2.append(", diskSpace=");
        sb2.append(this.f19568e);
        sb2.append(", isEmulator=");
        sb2.append(this.f19569f);
        sb2.append(", state=");
        sb2.append(this.f19570g);
        sb2.append(", manufacturer=");
        sb2.append(this.f19571h);
        sb2.append(", modelClass=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19572i, "}");
    }
}
