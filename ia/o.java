package ia;

import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.m1;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1[] f12601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f[] f12602c;
    public final m1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12603e;

    public o(f1[] f1VarArr, f[] fVarArr, m1 m1Var, h.a aVar) {
        this.f12601b = f1VarArr;
        this.f12602c = (f[]) fVarArr.clone();
        this.d = m1Var;
        this.f12603e = aVar;
        this.f12600a = f1VarArr.length;
    }

    public final boolean a(o oVar, int i10) {
        return oVar != null && z.a(this.f12601b[i10], oVar.f12601b[i10]) && z.a(this.f12602c[i10], oVar.f12602c[i10]);
    }

    public final boolean b(int i10) {
        return this.f12601b[i10] != null;
    }
}
