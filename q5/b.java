package q5;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p5.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.k<p5.j.a> f15397c = new androidx.lifecycle.k<>();
    public final androidx.work.impl.utils.futures.a<p5.j.a.c> d = new androidx.work.impl.utils.futures.a<>();

    public b() {
        a(p5.j.f15211b);
    }

    public final void a(p5.j.a aVar) {
        boolean z10;
        androidx.lifecycle.k<p5.j.a> kVar = this.f15397c;
        synchronized (kVar.f3853a) {
            z10 = kVar.d == LiveData.f3852i;
            kVar.d = aVar;
        }
        if (z10) {
            n3.a.H().J(kVar.f3859h);
        }
        if (aVar instanceof p5.j.a.c) {
            this.d.i((p5.j.a.c) aVar);
        } else if (aVar instanceof p5.j.a.C0177a) {
            this.d.j(((p5.j.a.C0177a) aVar).f15212a);
        }
    }
}
