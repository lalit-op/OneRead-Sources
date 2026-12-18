package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezb {
    public static e4 zza(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzeyd zzeydVar = (zzeyd) it.next();
            if (zzeydVar.zzc) {
                arrayList.add(oa.f.f15043o);
            } else {
                arrayList.add(new oa.f(zzeydVar.zza, zzeydVar.zzb));
            }
        }
        return new e4(context, (oa.f[]) arrayList.toArray(new oa.f[arrayList.size()]));
    }

    public static zzeyd zzb(e4 e4Var) {
        return e4Var.f17666i ? new zzeyd(-3, 0, true) : new zzeyd(e4Var.f17662e, e4Var.f17660b, false);
    }
}
