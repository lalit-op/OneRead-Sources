package oa;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbyp;
import com.google.android.gms.internal.ads.zzbza;
import wa.d4;
import wa.g0;
import wa.j0;
import wa.o2;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d4 f15029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f15030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f15031c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j0 f15033b;

        public a(Context context, String str) {
            if (context == null) {
                throw new NullPointerException("context cannot be null");
            }
            wa.q qVar = wa.s.f17771f.f17773b;
            zzbnc zzbncVar = new zzbnc();
            qVar.getClass();
            j0 j0Var = (j0) new wa.l(qVar, context, str, zzbncVar).d(context, false);
            this.f15032a = context;
            this.f15033b = j0Var;
        }
    }

    public d(Context context, g0 g0Var) {
        d4 d4Var = d4.f17655a;
        this.f15030b = context;
        this.f15031c = g0Var;
        this.f15029a = d4Var;
    }

    public final void a(e eVar) {
        o2 o2Var = eVar.f15034a;
        Context context = this.f15030b;
        zzbar.zzc(context);
        if (((Boolean) zzbci.zzc.zze()).booleanValue()) {
            if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                zzbyp.zzb.execute(new com.google.android.gms.ads.nonagon.signalgeneration.o(1, this, o2Var));
                return;
            }
        }
        try {
            g0 g0Var = this.f15031c;
            this.f15029a.getClass();
            g0Var.zzg(d4.a(context, o2Var));
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to load ad.", e4);
        }
    }
}
