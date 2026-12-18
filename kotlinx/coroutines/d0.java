package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13550a;

    public d0(boolean z10) {
        this.f13550a = z10;
    }

    @Override // kotlinx.coroutines.j0
    public final boolean a() {
        return this.f13550a;
    }

    @Override // kotlinx.coroutines.j0
    public final u0 c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Empty{");
        sb2.append(this.f13550a ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
