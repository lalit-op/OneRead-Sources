package c9;

import y8.j;
import y8.u;
import y8.v;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f5070b;

    public class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f5071a;

        public a(u uVar) {
            this.f5071a = uVar;
        }

        @Override // y8.u
        public final boolean c() {
            return this.f5071a.c();
        }

        @Override // y8.u
        public final u.a h(long j10) {
            u.a aVarH = this.f5071a.h(j10);
            v vVar = aVarH.f19023a;
            long j11 = vVar.f19028a;
            long j12 = vVar.f19029b;
            long j13 = d.this.f5069a;
            v vVar2 = new v(j11, j12 + j13);
            v vVar3 = aVarH.f19024b;
            return new u.a(vVar2, new v(vVar3.f19028a, vVar3.f19029b + j13));
        }

        @Override // y8.u
        public final long i() {
            return this.f5071a.i();
        }
    }

    public d(long j10, j jVar) {
        this.f5069a = j10;
        this.f5070b = jVar;
    }

    @Override // y8.j
    public final void m() {
        this.f5070b.m();
    }

    @Override // y8.j
    public final w r(int i10, int i11) {
        return this.f5070b.r(i10, i11);
    }

    @Override // y8.j
    public final void u(u uVar) {
        this.f5070b.u(new a(uVar));
    }
}
