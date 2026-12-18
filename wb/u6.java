package wb;

import android.os.Looper;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: loaded from: classes2.dex */
public final class u6 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzby f18350c;
    public final t6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s6 f18351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5.l f18352f;

    public u6(l4 l4Var) {
        super(l4Var);
        this.d = new t6(this);
        this.f18351e = new s6(this);
        this.f18352f = new a5.l(this);
    }

    @Override // wb.n3
    public final boolean f() {
        return false;
    }

    public final void g() {
        b();
        if (this.f18350c == null) {
            this.f18350c = new zzby(Looper.getMainLooper());
        }
    }
}
