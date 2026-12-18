package p8;

import j8.r;
import yd.d0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements r8.a.InterfaceC0188a, me.a.InterfaceC0164a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f15265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15267c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(String str, String str2, long j10, d0 d0Var) {
        this.f15266b = str;
        this.f15267c = str2;
        this.f15265a = j10;
        this.d = d0Var;
    }

    public /* synthetic */ f(i iVar, Iterable iterable, r rVar, long j10) {
        this.f15266b = iVar;
        this.f15267c = iterable;
        this.d = rVar;
        this.f15265a = j10;
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        i iVar = (i) this.f15266b;
        Iterable<q8.i> iterable = (Iterable) this.f15267c;
        r rVar = (r) this.d;
        q8.d dVar = iVar.f15276c;
        dVar.Q(iterable);
        dVar.A(iVar.f15279g.a() + this.f15265a, rVar);
        return null;
    }

    @Override // me.a.InterfaceC0164a
    public final void d(me.b bVar) {
        ((td.a) bVar.get()).a((String) this.f15266b, (String) this.f15267c, this.f15265a, (d0) this.d);
    }
}
