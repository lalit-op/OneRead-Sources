package h9;

import com.google.android.exoplayer2.j0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j0> f12175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y8.w[] f12176b;

    public z(List<j0> list) {
        this.f12175a = list;
        this.f12176b = new y8.w[list.size()];
    }

    public final void a(y8.j jVar, d0.d dVar) {
        int i10 = 0;
        while (true) {
            y8.w[] wVarArr = this.f12176b;
            if (i10 >= wVarArr.length) {
                return;
            }
            dVar.a();
            dVar.b();
            y8.w wVarR = jVar.r(dVar.d, 3);
            j0 j0Var = this.f12175a.get(i10);
            String str = j0Var.f6183l;
            boolean z10 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            ka.a.b(strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "), z10);
            String str2 = j0Var.f6173a;
            if (str2 == null) {
                dVar.b();
                str2 = dVar.f11927e;
            }
            j0.a aVar = new j0.a();
            aVar.f6196a = str2;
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
