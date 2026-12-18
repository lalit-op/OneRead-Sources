package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.exoplayer2.PlaybackException;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjn {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfjo zzc;
    private final zzfhp zzd;
    private final zzfhk zze;
    private zzfjc zzf;
    private final Object zzg = new Object();

    public zzfjn(Context context, zzfjo zzfjoVar, zzfhp zzfhpVar, zzfhk zzfhkVar) {
        this.zzb = context;
        this.zzc = zzfjoVar;
        this.zzd = zzfhpVar;
        this.zze = zzfhkVar;
    }

    private final synchronized Class zzd(zzfjd zzfjdVar) {
        String strZzk = zzfjdVar.zza().zzk();
        HashMap map = zza;
        Class cls = (Class) map.get(strZzk);
        if (cls != null) {
            return cls;
        }
        try {
            if (!this.zze.zza(zzfjdVar.zzc())) {
                throw new zzfjm(2026, "VM did not pass signature verification");
            }
            try {
                File fileZzb = zzfjdVar.zzb();
                if (!fileZzb.exists()) {
                    fileZzb.mkdirs();
                }
                Class<?> clsLoadClass = new DexClassLoader(zzfjdVar.zzc().getAbsolutePath(), fileZzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                map.put(strZzk, clsLoadClass);
                return clsLoadClass;
            } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e4) {
                throw new zzfjm(2008, e4);
            }
        } catch (GeneralSecurityException e10) {
            throw new zzfjm(2026, e10);
        }
    }

    public final zzfhs zza() {
        zzfjc zzfjcVar;
        synchronized (this.zzg) {
            zzfjcVar = this.zzf;
        }
        return zzfjcVar;
    }

    public final zzfjd zzb() {
        synchronized (this.zzg) {
            zzfjc zzfjcVar = this.zzf;
            if (zzfjcVar == null) {
                return null;
            }
            return zzfjcVar.zzf();
        }
    }

    public final boolean zzc(zzfjd zzfjdVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfjc zzfjcVar = new zzfjc(zzd(zzfjdVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfjdVar.zze(), null, new Bundle(), 2), zzfjdVar, this.zzc, this.zzd);
                if (!zzfjcVar.zzh()) {
                    throw new zzfjm(4000, "init failed");
                }
                int iZze = zzfjcVar.zze();
                if (iZze != 0) {
                    throw new zzfjm(PlaybackException.ERROR_CODE_DECODER_INIT_FAILED, "ci: " + iZze);
                }
                synchronized (this.zzg) {
                    zzfjc zzfjcVar2 = this.zzf;
                    if (zzfjcVar2 != null) {
                        try {
                            zzfjcVar2.zzg();
                        } catch (zzfjm e4) {
                            this.zzd.zzc(e4.zza(), -1L, e4);
                        }
                        this.zzf = zzfjcVar;
                    } else {
                        this.zzf = zzfjcVar;
                    }
                    throw th;
                }
                this.zzd.zzd(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e10) {
                throw new zzfjm(2004, e10);
            }
        } catch (zzfjm e11) {
            this.zzd.zzc(e11.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e11);
            return false;
        } catch (Exception e12) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e12);
            return false;
        }
    }
}
