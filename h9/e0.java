package h9;

import com.google.android.exoplayer2.j0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j0> f11939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y8.w[] f11940b;

    public e0(List<j0> list) {
        this.f11939a = list;
        this.f11940b = new y8.w[list.size()];
    }

    public final void a(long j10, ka.q qVar) {
        if (qVar.f13438c - qVar.f13437b < 9) {
            return;
        }
        int iC = qVar.c();
        int iC2 = qVar.c();
        int iR = qVar.r();
        if (iC == 434 && iC2 == 1195456820 && iR == 3) {
            y8.b.b(j10, qVar, this.f11940b);
        }
    }

    public final void b(y8.j jVar, d0.d dVar) {
        int i10 = 0;
        while (true) {
            y8.w[] wVarArr = this.f11940b;
            if (i10 >= wVarArr.length) {
                return;
            }
            dVar.a();
            dVar.b();
            y8.w wVarR = jVar.r(dVar.d, 3);
            j0 j0Var = this.f11939a.get(i10);
            String str = j0Var.f6183l;
            boolean z10 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            ka.a.b(strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "), z10);
            j0.a aVar = new j0.a();
            dVar.b();
            aVar.f6196a = dVar.f11927e;
            aVar.f6205k = str;
            aVar.d = j0Var.d;
            aVar.f6198c = j0Var.f6175c;
            aVar.C = j0Var.D;
            aVar.f6207m = j0Var.f6185n;
            wVarR.d(new j0(aVar));
            wVarArr[i10] = wVarR;
            i10++;
        }
    }
}
