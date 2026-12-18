package e3;

import a.j;
import f3.j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends g3.c implements j0 {
    public e(int i10) {
        super(i10);
    }

    @Override // f3.j0
    public void a(d dVar) {
    }

    @Override // g3.c
    public final g3.c b(int i10, g3.e eVar, int i11) {
        return c((c) eVar, i11);
    }

    public abstract e c(c cVar, int i10);

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EMFTag ");
        if (this.f11438b == null) {
            String name = getClass().getName();
            this.f11438b = name;
            int iLastIndexOf = name.lastIndexOf(".");
            this.f11438b = iLastIndexOf >= 0 ? this.f11438b.substring(iLastIndexOf + 1) : this.f11438b;
        }
        sb2.append(this.f11438b);
        sb2.append(" (");
        return j.j(sb2, this.f11437a, ")");
    }
}
