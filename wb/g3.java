package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18001c;
    public final /* synthetic */ i3 d;

    public g3(i3 i3Var, int i10, boolean z10, boolean z11) {
        this.d = i3Var;
        this.f17999a = i10;
        this.f18000b = z10;
        this.f18001c = z11;
    }

    public final void a(String str) {
        this.d.q(this.f17999a, this.f18000b, this.f18001c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.d.q(this.f17999a, this.f18000b, this.f18001c, str, obj, null, null);
    }

    public final void c(Object obj, String str, Object obj2) {
        this.d.q(this.f17999a, this.f18000b, this.f18001c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.d.q(this.f17999a, this.f18000b, this.f18001c, str, obj, obj2, obj3);
    }
}
