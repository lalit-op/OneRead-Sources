package qd;

/* JADX INFO: loaded from: classes2.dex */
public final class q<T> implements me.b<T>, me.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n4.m f15633c = new n4.m(20);
    public static final i d = new i(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public me.a.InterfaceC0164a<T> f15634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile me.b<T> f15635b;

    public q(n4.m mVar, me.b bVar) {
        this.f15634a = mVar;
        this.f15635b = bVar;
    }

    public final void a(me.a.InterfaceC0164a<T> interfaceC0164a) {
        me.b<T> bVar;
        me.b<T> bVar2;
        me.b<T> bVar3 = this.f15635b;
        i iVar = d;
        if (bVar3 != iVar) {
            interfaceC0164a.d(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f15635b;
            if (bVar != iVar) {
                bVar2 = bVar;
            } else {
                this.f15634a = new u8.c(6, this.f15634a, interfaceC0164a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0164a.d(bVar);
        }
    }

    @Override // me.b
    public final T get() {
        return this.f15635b.get();
    }
}
