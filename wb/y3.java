package wb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzbq;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: loaded from: classes2.dex */
public final class y3 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z3 f18468b;

    public y3(z3 z3Var, String str) {
        this.f18468b = z3Var;
        this.f18467a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        z3 z3Var = this.f18468b;
        if (iBinder == null) {
            i3 i3Var = z3Var.f18499a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbr zzbrVarZzb = zzbq.zzb(iBinder);
            if (zzbrVarZzb == null) {
                i3 i3Var2 = z3Var.f18499a.f18131i;
                l4.g(i3Var2);
                i3Var2.f18038i.a("Install Referrer Service implementation was not found");
            } else {
                i3 i3Var3 = z3Var.f18499a.f18131i;
                l4.g(i3Var3);
                i3Var3.f18043n.a("Install Referrer Service connected");
                k4 k4Var = z3Var.f18499a.f18132j;
                l4.g(k4Var);
                k4Var.k(new x3(this, zzbrVarZzb, this));
            }
        } catch (RuntimeException e4) {
            i3 i3Var4 = z3Var.f18499a.f18131i;
            l4.g(i3Var4);
            i3Var4.f18038i.b(e4, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        i3 i3Var = this.f18468b.f18499a.f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Install Referrer Service disconnected");
    }
}
