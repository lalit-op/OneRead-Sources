package mb;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.base.zaq;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class x0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f14556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<v0> f14557c;
    public final zaq d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lb.e f14558e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(f fVar) {
        super(fVar);
        lb.e eVar = lb.e.d;
        this.f14557c = new AtomicReference<>(null);
        this.d = new zaq(Looper.getMainLooper());
        this.f14558e = eVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void c(int i10, int i11, Intent intent) {
        AtomicReference<v0> atomicReference = this.f14557c;
        v0 v0Var = atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iD = this.f14558e.d(a());
                if (iD == 0) {
                    atomicReference.set(null);
                    zaq zaqVar = ((s) this).f14543g.f14496n;
                    zaqVar.sendMessage(zaqVar.obtainMessage(3));
                    return;
                } else {
                    if (v0Var == null) {
                        return;
                    }
                    if (v0Var.f14550b.f13907b == 18 && iD == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            zaq zaqVar2 = ((s) this).f14543g.f14496n;
            zaqVar2.sendMessage(zaqVar2.obtainMessage(3));
            return;
        } else if (i11 == 0) {
            if (v0Var == null) {
                return;
            }
            i(new lb.b(1, intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, v0Var.f14550b.toString()), v0Var.f14549a);
            return;
        }
        if (v0Var != null) {
            i(v0Var.f14550b, v0Var.f14549a);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.f14557c.set(bundle.getBoolean("resolving_error", false) ? new v0(new lb.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        v0 v0Var = this.f14557c.get();
        if (v0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", v0Var.f14549a);
        lb.b bVar = v0Var.f14550b;
        bundle.putInt("failed_status", bVar.f13907b);
        bundle.putParcelable("failed_resolution", bVar.f13908c);
    }

    public final void i(lb.b bVar, int i10) {
        this.f14557c.set(null);
        ((s) this).f14543g.h(bVar, i10);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        lb.b bVar = new lb.b(13, null);
        v0 v0Var = this.f14557c.get();
        i(bVar, v0Var == null ? -1 : v0Var.f14549a);
    }
}
