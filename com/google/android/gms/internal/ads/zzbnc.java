package com.google.android.gms.internal.ads;

import ab.g;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnc extends zzbne {
    private static final zzbpg zza = new zzbpg();

    @Override // com.google.android.gms.internal.ads.zzbnf
    public final zzbni zzb(String str) throws RemoteException {
        zzbof zzbofVar;
        try {
            try {
                Class<?> cls = Class.forName(str, false, zzbnc.class.getClassLoader());
                if (g.class.isAssignableFrom(cls)) {
                    return new zzbof((g) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
                if (ab.a.class.isAssignableFrom(cls)) {
                    return new zzbof((ab.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
                zzbza.zzj("Could not instantiate mediation adapter: " + str + " (not a valid adapter).");
                throw new RemoteException();
            } catch (Throwable unused) {
                zzbza.zze("Reflection failed, retrying using direct instantiation");
                if (!"com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                    if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                        zzbofVar = new zzbof(new CustomEventAdapter());
                    }
                    throw new RemoteException();
                }
                zzbofVar = new zzbof(new AdMobAdapter());
                return zzbofVar;
            }
        } catch (Throwable th2) {
            zzbza.zzk("Could not instantiate mediation adapter: " + str + ". ", th2);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnf
    public final zzbpc zzc(String str) throws RemoteException {
        try {
            return new zzbpo((RtbAdapter) Class.forName(str, false, zzbpg.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Throwable unused) {
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnf
    public final boolean zzd(String str) {
        try {
            return ab.a.class.isAssignableFrom(Class.forName(str, false, zzbnc.class.getClassLoader()));
        } catch (Throwable unused) {
            zzbza.zzj("Could not load custom event implementation class as Adapter: " + str + ", assuming old custom event implementation.");
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnf
    public final boolean zze(String str) {
        try {
            return bb.a.class.isAssignableFrom(Class.forName(str, false, zzbnc.class.getClassLoader()));
        } catch (Throwable unused) {
            zzbza.zzj("Could not load custom event implementation class: " + str + ", trying Adapter implementation class.");
            return false;
        }
    }
}
