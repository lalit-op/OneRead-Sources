package wb;

import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzff;

/* JADX INFO: loaded from: classes2.dex */
public final class e4 extends t3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4 f17952a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(f4 f4Var) {
        super(20);
        this.f17952a = f4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t3.f
    public final Object create(Object obj) throws Throwable {
        String str = (String) obj;
        com.google.android.gms.common.internal.l.e(str);
        f4 f4Var = this.f17952a;
        f4Var.c();
        com.google.android.gms.common.internal.l.e(str);
        if (!f4Var.n(str)) {
            return null;
        }
        t3.b bVar = f4Var.f17978h;
        if (!bVar.containsKey(str) || bVar.getOrDefault(str, null) == 0) {
            f4Var.i(str);
        } else {
            f4Var.j(str, (zzff) bVar.getOrDefault(str, null));
        }
        return (zzc) f4Var.f17980j.snapshot().get(str);
    }
}
