package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import wa.d4;
import wa.e4;
import wa.h;
import wa.k4;
import wa.n0;
import wa.o2;
import wa.q;
import wa.s;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavg {
    private n0 zza;
    private final Context zzb;
    private final String zzc;
    private final o2 zzd;
    private final int zze;
    private final qa.a.AbstractC0181a zzf;
    private final zzbnc zzg = new zzbnc();
    private final d4 zzh = d4.f17655a;

    public zzavg(Context context, String str, o2 o2Var, int i10, qa.a.AbstractC0181a abstractC0181a) {
        this.zzb = context;
        this.zzc = str;
        this.zzd = o2Var;
        this.zze = i10;
        this.zzf = abstractC0181a;
    }

    public final void zza() {
        try {
            e4 e4VarS = e4.s();
            q qVar = s.f17771f.f17773b;
            Context context = this.zzb;
            String str = this.zzc;
            zzbnc zzbncVar = this.zzg;
            qVar.getClass();
            n0 n0Var = (n0) new h(qVar, context, e4VarS, str, zzbncVar).d(context, false);
            this.zza = n0Var;
            if (n0Var != null) {
                int i10 = this.zze;
                if (i10 != 3) {
                    this.zza.zzI(new k4(i10));
                }
                this.zza.zzH(new zzaut(this.zzf, this.zzc));
                n0 n0Var2 = this.zza;
                d4 d4Var = this.zzh;
                Context context2 = this.zzb;
                o2 o2Var = this.zzd;
                d4Var.getClass();
                n0Var2.zzaa(d4.a(context2, o2Var));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
