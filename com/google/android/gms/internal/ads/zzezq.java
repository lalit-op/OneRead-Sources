package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import va.q;
import wa.d1;
import wa.e1;
import wa.z2;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezq {
    private static zzezq zza;
    private final Context zzb;
    private final e1 zzc;
    private final AtomicReference zzd = new AtomicReference();

    public zzezq(Context context, e1 e1Var) {
        this.zzb = context;
        this.zzc = e1Var;
    }

    public static e1 zza(Context context) {
        try {
            return d1.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(context));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e4) {
            zzbza.zzh("Failed to retrieve lite SDK info.", e4);
            return null;
        }
    }

    public static zzezq zzd(Context context) {
        synchronized (zzezq.class) {
            zzezq zzezqVar = zza;
            if (zzezqVar != null) {
                return zzezqVar;
            }
            Context applicationContext = context.getApplicationContext();
            long jLongValue = ((Long) zzbcn.zzb.zze()).longValue();
            e1 e1VarZza = null;
            if (jLongValue > 0 && jLongValue <= 230500000) {
                e1VarZza = zza(applicationContext);
            }
            zzezq zzezqVar2 = new zzezq(applicationContext, e1VarZza);
            zza = zzezqVar2;
            return zzezqVar2;
        }
    }

    public final zzbnf zzb() {
        return (zzbnf) this.zzd.get();
    }

    public final zzbzg zzc(int i10, boolean z10, int i11) {
        h1 h1Var = q.B.f17160c;
        boolean zA = h1.a(this.zzb);
        zzbzg zzbzgVar = new zzbzg(ModuleDescriptor.MODULE_VERSION, i11, true, zA);
        if (!((Boolean) zzbcn.zzc.zze()).booleanValue()) {
            return zzbzgVar;
        }
        e1 e1Var = this.zzc;
        z2 liteSdkVersion = null;
        if (e1Var != null) {
            try {
                liteSdkVersion = e1Var.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return liteSdkVersion == null ? zzbzgVar : new zzbzg(ModuleDescriptor.MODULE_VERSION, liteSdkVersion.f17822b, true, zA);
    }

    public final void zze(zzbnf zzbnfVar) {
        zzbnf adapterCreator;
        if (!((Boolean) zzbcn.zza.zze()).booleanValue()) {
            zzezp.zza(this.zzd, null, zzbnfVar);
            return;
        }
        e1 e1Var = this.zzc;
        if (e1Var == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = e1Var.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        AtomicReference atomicReference = this.zzd;
        if (adapterCreator != null) {
            zzbnfVar = adapterCreator;
        }
        zzezp.zza(atomicReference, null, zzbnfVar);
    }
}
