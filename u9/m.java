package u9;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16605c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16606e;

    public m(Object obj, int i10, int i11, long j10, int i12) {
        this.f16603a = obj;
        this.f16604b = i10;
        this.f16605c = i11;
        this.d = j10;
        this.f16606e = i12;
    }

    public m(m mVar) {
        this.f16603a = mVar.f16603a;
        this.f16604b = mVar.f16604b;
        this.f16605c = mVar.f16605c;
        this.d = mVar.d;
        this.f16606e = mVar.f16606e;
    }

    public final boolean a() {
        return this.f16604b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f16603a.equals(mVar.f16603a) && this.f16604b == mVar.f16604b && this.f16605c == mVar.f16605c && this.d == mVar.d && this.f16606e == mVar.f16606e;
    }

    public final int hashCode() {
        return ((((((((this.f16603a.hashCode() + 527) * 31) + this.f16604b) * 31) + this.f16605c) * 31) + ((int) this.d)) * 31) + this.f16606e;
    }
}
