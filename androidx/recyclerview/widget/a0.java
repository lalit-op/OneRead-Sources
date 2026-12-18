package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3.h<RecyclerView.d0, a> f4043a = new t3.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3.e<RecyclerView.d0> f4044b = new t3.e<>();

    public static class a {
        public static final m4.e d = new m4.e(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.l.c f4046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.l.c f4047c;

        public static a a() {
            a aVar = (a) d.b();
            return aVar == null ? new a() : aVar;
        }
    }

    public interface b {
    }

    public final void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        t3.h<RecyclerView.d0, a> hVar = this.f4043a;
        a orDefault = hVar.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            hVar.put(d0Var, orDefault);
        }
        orDefault.f4047c = cVar;
        orDefault.f4045a |= 8;
    }

    public final RecyclerView.l.c b(RecyclerView.d0 d0Var, int i10) {
        a aVarL;
        RecyclerView.l.c cVar;
        t3.h<RecyclerView.d0, a> hVar = this.f4043a;
        int iE = hVar.e(d0Var);
        if (iE >= 0 && (aVarL = hVar.l(iE)) != null) {
            int i11 = aVarL.f4045a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                aVarL.f4045a = i12;
                if (i10 == 4) {
                    cVar = aVarL.f4046b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarL.f4047c;
                }
                if ((i12 & 12) == 0) {
                    hVar.j(iE);
                    aVarL.f4045a = 0;
                    aVarL.f4046b = null;
                    aVarL.f4047c = null;
                    a.d.a(aVarL);
                }
                return cVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.d0 d0Var) {
        a orDefault = this.f4043a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f4045a &= -2;
    }

    public final void d(RecyclerView.d0 d0Var) {
        t3.e<RecyclerView.d0> eVar = this.f4044b;
        for (int iG = eVar.g() - 1; iG >= 0; iG--) {
            if (d0Var == eVar.h(iG)) {
                Object[] objArr = eVar.f16193c;
                Object obj = objArr[iG];
                Object obj2 = t3.e.f16190e;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                eVar.f16191a = true;
                break;
            }
        }
        a aVarRemove = this.f4043a.remove(d0Var);
        if (aVarRemove != null) {
            aVarRemove.f4045a = 0;
            aVarRemove.f4046b = null;
            aVarRemove.f4047c = null;
            a.d.a(aVarRemove);
        }
    }
}
