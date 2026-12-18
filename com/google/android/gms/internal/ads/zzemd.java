package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.Callable;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemd implements zzepn {
    private final Context zza;
    private final zzfuu zzb;

    public zzemd(Context context, zzfuu zzfuuVar) {
        this.zza = context;
        this.zzb = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 19;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzemc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strZzj;
                String strZzk;
                String strZze;
                q qVar = q.B;
                h1 h1Var = qVar.f17160c;
                zzaue zzaueVarZzg = qVar.f17163g.zzh().zzg();
                Bundle bundle = null;
                if (zzaueVarZzg != null && (!qVar.f17163g.zzh().zzM() || !qVar.f17163g.zzh().zzN())) {
                    if (zzaueVarZzg.zzh()) {
                        zzaueVarZzg.zzg();
                    }
                    zzatu zzatuVarZza = zzaueVarZzg.zza();
                    if (zzatuVarZza != null) {
                        strZzj = zzatuVarZza.zzd();
                        strZze = zzatuVarZza.zze();
                        strZzk = zzatuVarZza.zzf();
                        if (strZzj != null) {
                            qVar.f17163g.zzh().h(strZzj);
                        }
                        if (strZzk != null) {
                            qVar.f17163g.zzh().m(strZzk);
                        }
                    } else {
                        strZzj = qVar.f17163g.zzh().zzj();
                        strZzk = qVar.f17163g.zzh().zzk();
                        strZze = null;
                    }
                    Bundle bundle2 = new Bundle(1);
                    if (!qVar.f17163g.zzh().zzN()) {
                        if (strZzk == null || TextUtils.isEmpty(strZzk)) {
                            strZzk = "no_hash";
                        }
                        bundle2.putString("v_fp_vertical", strZzk);
                    }
                    if (strZzj != null && !qVar.f17163g.zzh().zzM()) {
                        bundle2.putString("fingerprint", strZzj);
                        if (!strZzj.equals(strZze)) {
                            bundle2.putString("v_fp", strZze);
                        }
                    }
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                }
                return new zzeme(bundle);
            }
        });
    }
}
