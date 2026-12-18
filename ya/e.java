package ya;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbza;
import wa.g3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19146b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f19145a = i10;
        this.f19146b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f19145a;
        Object obj = this.f19146b;
        switch (i10) {
            case 0:
                o oVar = (o) obj;
                oVar.c(oVar.f19192a);
                break;
            case 1:
                o oVar2 = (o) obj;
                oVar2.f19197g = 4;
                oVar2.b();
                break;
            default:
                wa.a0 a0Var = ((g3) obj).f17680a;
                if (a0Var != null) {
                    try {
                        a0Var.zze(1);
                    } catch (RemoteException e4) {
                        zzbza.zzk("Could not notify onAdFailedToLoad event.", e4);
                        return;
                    }
                }
                break;
        }
    }
}
