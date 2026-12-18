package wb;

import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzgd;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzgd f17887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f17888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f17889c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d7 f17890e;

    public /* synthetic */ b7(d7 d7Var) {
        this.f17890e = d7Var;
    }

    public final boolean a(zzft zzftVar, long j10) {
        com.google.android.gms.common.internal.l.h(zzftVar);
        if (this.f17889c == null) {
            this.f17889c = new ArrayList();
        }
        if (this.f17888b == null) {
            this.f17888b = new ArrayList();
        }
        if (!this.f17889c.isEmpty() && ((((zzft) this.f17889c.get(0)).zzd() / 1000) / 60) / 60 != ((zzftVar.zzd() / 1000) / 60) / 60) {
            return false;
        }
        long jZzbz = this.d + ((long) zzftVar.zzbz());
        d7 d7Var = this.f17890e;
        d7Var.F();
        if (jZzbz >= Math.max(0, ((Integer) w2.f18392j.a(null)).intValue())) {
            return false;
        }
        this.d = jZzbz;
        this.f17889c.add(zzftVar);
        this.f17888b.add(Long.valueOf(j10));
        int size = this.f17889c.size();
        d7Var.F();
        return size < Math.max(1, ((Integer) w2.f18394k.a(null)).intValue());
    }
}
