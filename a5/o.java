package a5;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f149c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(int i10, Object obj, Object obj2, Object obj3) {
        this.f147a = i10;
        this.f148b = obj;
        this.f149c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f147a;
        Object obj = this.d;
        Object obj2 = this.f149c;
        Object obj3 = this.f148b;
        switch (i10) {
            case 0:
                ((p) obj3).getClass();
                ((d5.d) obj2).h();
                ((q) obj).getClass();
                throw null;
            case 1:
                com.google.android.exoplayer2.drm.c.a aVar = (com.google.android.exoplayer2.drm.c.a) obj3;
                ((com.google.android.exoplayer2.drm.c) obj2).D(aVar.f6062a, aVar.f6063b, (Exception) obj);
                return;
            case 2:
                rd.g gVar = (rd.g) obj3;
                gVar.getClass();
                gVar.f15875a.execute(new h.o(6, (Runnable) obj2, (rd.h.b) obj));
                return;
            case 3:
                int i11 = ue.h.f16763e;
                ((qb.b) obj3).a((String) obj2, (ue.f) obj);
                return;
            default:
                ((com.google.firebase.storage.q) obj3).f8633e.b(obj2, (com.google.firebase.storage.n.a) obj);
                return;
        }
    }
}
