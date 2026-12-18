package wa;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements oa.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1 f17736b;

    public o1(n1 n1Var) {
        String strZze;
        this.f17736b = n1Var;
        try {
            strZze = n1Var.zze();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            strZze = null;
        }
        this.f17735a = strZze;
    }

    public final String toString() {
        return this.f17735a;
    }
}
