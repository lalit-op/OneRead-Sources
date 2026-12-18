package n2;

import java.util.Hashtable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f14666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14668c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14670f = 18.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f14671g = new c(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Hashtable<Integer, a> f14672h;

    public b(int i10) {
        this.f14668c = i10;
        this.f14672h = new Hashtable<>(i10);
    }

    public final void a(a aVar) {
        int i10 = aVar.d;
        this.f14672h.put(Integer.valueOf(i10), aVar);
        this.f14667b = Math.min(this.f14667b, i10);
        this.f14668c = Math.max(this.f14668c, i10 + 1);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r0.d() <= 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final n2.a b(int r4, int r5) {
        /*
            r3 = this;
            n2.d r0 = r3.f14666a
            n2.e r0 = r0.f14675a
            r2.e r0 = r0.f(r4)
            if (r0 == 0) goto L51
            byte r1 = r0.h()
            if (r1 != 0) goto L1d
            r0.c()
            p1.b r1 = r0.f15696e
            int r1 = r1.d
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r2
            if (r1 != r2) goto L35
        L1d:
            short r1 = r0.e()
            if (r1 > 0) goto L35
            short r1 = r0.g()
            if (r1 > 0) goto L35
            short r1 = r0.f()
            if (r1 > 0) goto L35
            short r0 = r0.d()
            if (r0 <= 0) goto L51
        L35:
            n2.a r0 = new n2.a
            r1 = 0
            r0.<init>(r1)
            r0.d = r5
            int r1 = r3.d
            r0.f14662c = r1
            r0.f14663e = r4
            n2.d r4 = r3.f14666a
            r0.f14660a = r4
            java.util.Hashtable<java.lang.Integer, n2.a> r4 = r3.f14672h
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r5, r0)
            goto L52
        L51:
            r0 = 0
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.b.b(int, int):n2.a");
    }

    public final t2.b c(int i10) {
        List list = (List) this.f14671g.f14674b.get((short) 3);
        if (list == null) {
            return null;
        }
        return (t2.b) list.get(i10);
    }

    public final boolean d() {
        Object obj = this.f14671g.f14674b.get((short) 0);
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public final a e(int i10, boolean z10) {
        if (i10 < 0) {
            return null;
        }
        try {
            a aVar = this.f14672h.get(Integer.valueOf(i10));
            if (aVar != null || !z10) {
                return aVar;
            }
            a aVarB = b(this.f14669e, i10);
            return aVarB == null ? b(this.f14666a.f(i10), i10) : aVarB;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void f(boolean z10) {
        this.f14671g.c((short) 2, Boolean.valueOf(z10));
    }
}
